package io.github.yaforster.trails.adapter.mysql.tag;

import io.github.yaforster.trails.app.services.TagDatabaseService;
import io.github.yaforster.trails.core.PagedResult;
import io.github.yaforster.trails.core.TagLabelConflictException;
import io.github.yaforster.trails.core.data.Tag;
import io.github.yaforster.trails.core.data.TagReference;
import io.github.yaforster.trails.core.definition.TagDefinition;
import io.github.yaforster.trails.core.deletion.DatabaseDeletionResult;
import io.github.yaforster.trails.core.deletion.DeletionNotFound;
import io.github.yaforster.trails.core.deletion.DeletionSuccess;
import io.github.yaforster.trails.core.persisted.TagAffectedTestPlan;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TagDatabaseServiceImpl implements TagDatabaseService {

    private final TagRepository tags;
    private final TagEntityMapper mapper;

    public TagDatabaseServiceImpl(TagRepository tags, TagEntityMapper mapper) {
        this.tags = tags;
        this.mapper = mapper;
    }

    @Override
    @Transactional(readOnly = true)
    public PagedResult<Tag> getTags(TagPage page) {
        Page<TagEntity> result = tags.findAll(tagScope(page), pageRequest(page.page(), page.size()));
        return toPagedResult(result.map(mapper::toDomain));
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Tag> getTag(Long tagId) {
        return tags.findById(tagId)
                   .map(mapper::toDomain);
    }

    @Override
    @Transactional
    public Tag createTag(TagDefinition definition) {
        ensureLabelAvailable(definition, null);
        return saveUniqueLabel(mapper.toEntity(definition));
    }

    @Override
    @Transactional
    public Optional<Tag> updateTag(Long tagId, TagDefinition definition) {
        Optional<TagEntity> existing = tags.findByIdForUpdate(tagId);
        if (existing.isEmpty()) {
            return Optional.empty();
        }
        ensureLabelAvailable(definition, tagId);
        TagEntity entity = existing.get();
        mapper.update(entity, definition);
        return Optional.of(saveUniqueLabel(entity));
    }

    @Override
    @Transactional
    public DatabaseDeletionResult retireTag(Long tagId) {
        Optional<TagEntity> existing = tags.findByIdForUpdate(tagId);
        if (existing.isEmpty()) {
            return new DeletionNotFound(tagId);
        }
        TagEntity tag = existing.get();
        if (!tag.isRetired()) {
            tag.setRetired(true);
            tags.save(tag);
            // Retirement prevents future plan use; completed run snapshots remain discoverable by tag ID.
            tags.removePlanAssignments(tagId);
        }
        return new DeletionSuccess(tagId);
    }

    @Override
    @Transactional
    public DatabaseDeletionResult restoreTag(Long tagId) {
        Optional<TagEntity> existing = tags.findByIdForUpdate(tagId);
        if (existing.isEmpty()) {
            return new DeletionNotFound(tagId);
        }
        TagEntity tag = existing.get();
        if (tag.isRetired()) {
            tag.setRetired(false);
            tags.save(tag);
        }
        return new DeletionSuccess(tagId);
    }

    @Override
    @Transactional(readOnly = true)
    public PagedResult<TagAffectedTestPlan> getAssignedTestPlans(TagAffectedPlanPage page) {
        Page<TagAffectedTestPlan> result = tags.findAssignedPlans(page.tagId(), pageRequest(page.page(), page.size()));
        return toPagedResult(result);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TagReference> findTagReferences(Collection<Long> tagIds) {
        if (tagIds.isEmpty()) {
            return List.of();
        }
        return tags.findAllById(tagIds)
                   .stream()
                   .map(mapper::toReference)
                   .sorted((left, right) -> left.id()
                                                .compareTo(right.id()))
                   .toList();
    }

    private Tag saveUniqueLabel(TagEntity entity) {
        try {
            return mapper.toDomain(tags.saveAndFlush(entity));
        } catch (DataIntegrityViolationException exception) {
            throw new TagLabelConflictException();
        }
    }

    private void ensureLabelAvailable(TagDefinition definition, Long unchangedTagId) {
        tags.findByNormalizedLabel(definition.normalizedLabel())
            .ifPresent(existing -> {
                if (!existing.getId()
                             .equals(unchangedTagId)) {
                    throw new TagLabelConflictException();
                }
            });
    }

    private Specification<TagEntity> tagScope(TagPage page) {
        Specification<TagEntity> scope = page.includeRetired()
                ? (root, query, builder) -> builder.conjunction()
                : (root, query, builder) -> builder.isFalse(root.get("retired"));
        String query = Optional.ofNullable(page.search())
                               .map(String::strip)
                               .orElse("");
        if (query.isEmpty()) {
            return scope;
        }
        String pattern = "%" + query.toLowerCase(Locale.ROOT) + "%";
        return scope.and((root, criteria, builder) -> builder.or(
                builder.like(builder.lower(root.get("label")), pattern),
                builder.like(builder.lower(root.get("description")), pattern), builder.like(root.get("id")
                                                                                                .as(String.class),
                        "%" + query + "%")));
    }

    private PageRequest pageRequest(int page, int size) {
        return PageRequest.of(page, size, Sort.by("normalizedLabel")
                                              .ascending()
                                              .and(Sort.by("id")));
    }

    private <T> PagedResult<T> toPagedResult(Page<T> page) {
        return new PagedResult<>(page.getContent(), page.getNumber(), page.getSize(), page.getTotalElements());
    }
}

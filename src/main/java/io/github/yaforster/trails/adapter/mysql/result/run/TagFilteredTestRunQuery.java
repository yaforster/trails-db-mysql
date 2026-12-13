package io.github.yaforster.trails.adapter.mysql.result.run;

import io.github.yaforster.trails.app.services.TestRunResultDatabaseService.TestRunPage;
import io.github.yaforster.trails.core.data.TagFilter;
import io.github.yaforster.trails.core.data.TagMatchMode;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Component;

@Component
public class TagFilteredTestRunQuery {

    private static final String MATCHED_RUNS = "select matched.id from TestRunResultEntity matched "
            + "join matched.tags tag where matched.id = run.id and tag.id in :tagIds";
    private final EntityManager entityManager;

    public TagFilteredTestRunQuery(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    public Page<TestRunResultEntity> find(TestRunPage filter, PageRequest pageable) {
        String condition = filter.tagFilter()
                                 .matchMode() == TagMatchMode.ALL
                                         ? "(select count(distinct tag.id) from TestRunResultEntity matched join matched.tags tag "
                                                 + "where matched.id = run.id and tag.id in :tagIds) = :tagCount"
                                         : "run.id in (" + MATCHED_RUNS + ")";
        String scope = "run.applicationId = :applicationId and run.stageId = :stageId and " + condition;
        List<TestRunResultEntity> runs = selectRuns(scope, filter, pageable);
        long total = countRuns(scope, filter);
        return new PageImpl<>(runs, pageable, total);
    }

    private List<TestRunResultEntity> selectRuns(String scope, TestRunPage filter, PageRequest pageable) {
        TypedQuery<TestRunResultEntity> query = entityManager.createQuery(
                "select run from TestRunResultEntity run where " + scope + " order by run.id desc",
                TestRunResultEntity.class);
        applyParameters(query, filter);
        return query.setFirstResult(Math.toIntExact(pageable.getOffset()))
                    .setMaxResults(pageable.getPageSize())
                    .getResultList();
    }

    private long countRuns(String scope, TestRunPage filter) {
        TypedQuery<Long> query = entityManager.createQuery(
                "select count(run) from TestRunResultEntity run where " + scope, Long.class);
        applyParameters(query, filter);
        return query.getSingleResult();
    }

    private void applyParameters(TypedQuery<?> query, TestRunPage filter) {
        TagFilter tagFilter = filter.tagFilter();
        query.setParameter("applicationId", filter.applicationId())
             .setParameter("stageId", filter.stageId())
             .setParameter("tagIds", tagFilter.tagIds());
        if (tagFilter.matchMode() == TagMatchMode.ALL) {
            query.setParameter("tagCount", tagFilter.tagIds()
                                                    .size());
        }
    }
}

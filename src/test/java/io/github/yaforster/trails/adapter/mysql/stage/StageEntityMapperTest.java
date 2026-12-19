package io.github.yaforster.trails.adapter.mysql.stage;

import io.github.yaforster.trails.core.definition.StageDefinition;
import io.github.yaforster.trails.core.persisted.PersistedStage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class StageEntityMapperTest {

    private final StageEntityMapper mapper = new StageEntityMapper();

    @Test
    @DisplayName("To Entity Should Map Stage Definition (id)")
    void toEntity_ShouldMapStageDefinition_IdAbsent() {
        StageDefinition definition = new StageDefinition("stage-label", "https://example.org", List.of());

        var entity = mapper.toEntity(99L, definition);
        assertNull(entity.getId());
    }

    @Test
    @DisplayName("To Entity Should Map Stage Definition (application id)")
    void toEntity_ShouldMapStageDefinition_ApplicationId() {
        StageDefinition definition = new StageDefinition("stage-label", "https://example.org", List.of());

        var entity = mapper.toEntity(99L, definition);
        assertEquals(99L, entity.getApplicationId());
    }

    @Test
    @DisplayName("To Entity Should Map Stage Definition (label)")
    void toEntity_ShouldMapStageDefinition_Label() {
        StageDefinition definition = new StageDefinition("stage-label", "https://example.org", List.of());

        var entity = mapper.toEntity(99L, definition);
        assertEquals("stage-label", entity.getLabel());
    }

    @Test
    @DisplayName("To Entity Should Map Stage Definition (url)")
    void toEntity_ShouldMapStageDefinition_Url() {
        StageDefinition definition = new StageDefinition("stage-label", "https://example.org", List.of());

        var entity = mapper.toEntity(99L, definition);
        assertEquals("https://example.org", entity.getUrl());
    }

    @Test
    @DisplayName("To Persisted Should Map Stage Entity (id)")
    void toPersisted_ShouldMapStageEntity_Id() {
        var entity = mapper.toEntity(99L, new StageDefinition("stage-label", "https://example.org", List.of()));
        entity.setId(66L);

        PersistedStage persisted = mapper.toPersisted(entity);
        assertEquals(66L, persisted.id());
    }

    @Test
    @DisplayName("To Persisted Should Map Stage Entity (application id)")
    void toPersisted_ShouldMapStageEntity_ApplicationId() {
        var entity = mapper.toEntity(99L, new StageDefinition("stage-label", "https://example.org", List.of()));
        entity.setId(66L);

        PersistedStage persisted = mapper.toPersisted(entity);
        assertEquals(99L, persisted.applicationId());
    }

    @Test
    @DisplayName("To Persisted Should Map Stage Entity (label)")
    void toPersisted_ShouldMapStageEntity_Label() {
        var entity = mapper.toEntity(99L, new StageDefinition("stage-label", "https://example.org", List.of()));
        entity.setId(66L);

        PersistedStage persisted = mapper.toPersisted(entity);
        assertEquals("stage-label", persisted.label());
    }

    @Test
    @DisplayName("To Persisted Should Map Stage Entity (url)")
    void toPersisted_ShouldMapStageEntity_Url() {
        var entity = mapper.toEntity(99L, new StageDefinition("stage-label", "https://example.org", List.of()));
        entity.setId(66L);

        PersistedStage persisted = mapper.toPersisted(entity);
        assertEquals("https://example.org", persisted.url());
    }

}

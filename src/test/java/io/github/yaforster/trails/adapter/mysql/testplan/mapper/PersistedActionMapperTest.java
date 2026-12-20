package io.github.yaforster.trails.adapter.mysql.testplan.mapper;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import io.github.yaforster.trails.adapter.mysql.testplan.entity.ActionEntity;
import io.github.yaforster.trails.adapter.mysql.testplan.mapper.detail.ActionEntityMapper;
import io.github.yaforster.trails.core.test.Action;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

class PersistedActionMapperTest {

    private final ActionEntityMapper actionEntityMapper = Mockito.mock(ActionEntityMapper.class);
    private final PersistedActionMapper mapper = new PersistedActionMapper(actionEntityMapper);

    @Test
    @DisplayName("To Persisted Should Map Action Entity (id)")
    void toPersisted_ShouldMapActionEntity_Id() {
        ActionEntity entity = new ActionEntity();
        entity.setId(1L);
        entity.setTestPlanId(2L);
        entity.setActionId(3L);
        Action action = Mockito.mock(Action.class);
        when(actionEntityMapper.fromEntity(entity)).thenReturn(action);

        var result = mapper.toPersisted(entity);
        assertEquals(1L, result.id());
    }

    @Test
    @DisplayName("To Persisted Should Map Action Entity (test plan id)")
    void toPersisted_ShouldMapActionEntity_TestPlanId() {
        ActionEntity entity = new ActionEntity();
        entity.setId(1L);
        entity.setTestPlanId(2L);
        entity.setActionId(3L);
        Action action = Mockito.mock(Action.class);
        when(actionEntityMapper.fromEntity(entity)).thenReturn(action);

        var result = mapper.toPersisted(entity);
        assertEquals(2L, result.testPlanId());
    }

    @Test
    @DisplayName("To Persisted Should Map Action Entity (reference id)")
    void toPersisted_ShouldMapActionEntity_ReferenceId() {
        ActionEntity entity = new ActionEntity();
        entity.setId(1L);
        entity.setTestPlanId(2L);
        entity.setActionId(3L);
        Action action = Mockito.mock(Action.class);
        when(actionEntityMapper.fromEntity(entity)).thenReturn(action);

        var result = mapper.toPersisted(entity);
        assertEquals(3L, result.referenceId());
    }

    @Test
    @DisplayName("To Persisted Should Map Action Entity (action)")
    void toPersisted_ShouldMapActionEntity_Action() {
        ActionEntity entity = new ActionEntity();
        entity.setId(1L);
        entity.setTestPlanId(2L);
        entity.setActionId(3L);
        Action action = Mockito.mock(Action.class);
        when(actionEntityMapper.fromEntity(entity)).thenReturn(action);

        var result = mapper.toPersisted(entity);
        assertEquals(action, result.action());
    }

}

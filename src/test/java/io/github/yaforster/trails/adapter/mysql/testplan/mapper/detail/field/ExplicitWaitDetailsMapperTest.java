package io.github.yaforster.trails.adapter.mysql.testplan.mapper.detail.field;

import io.github.yaforster.trails.adapter.mysql.testplan.entity.ActionEntity;
import io.github.yaforster.trails.adapter.mysql.testplan.entity.PositionEntity;
import io.github.yaforster.trails.adapter.mysql.testplan.entity.details.ExplicitWaitDetailsEntity;
import io.github.yaforster.trails.adapter.mysql.testplan.mapper.PositionEntityMapper;
import io.github.yaforster.trails.core.test.Position;
import io.github.yaforster.trails.core.test.action.browser.ExplicitWaitAction;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class ExplicitWaitDetailsMapperTest {

    private final PositionEntityMapper positionMapper = mock(PositionEntityMapper.class);
    private final ExplicitWaitDetailsMapper mapper = new ExplicitWaitDetailsMapper(positionMapper);

    @Test
    @DisplayName("To Entity Should Map Delay")
    void toEntity_ShouldMapDelay() {
        ExplicitWaitAction action = ExplicitWaitAction.builder()
                                                      .delayMillis(125L)
                                                      .build();

        ExplicitWaitDetailsEntity entity = mapper.toEntity(action);

        assertEquals(125L, entity.getDelayMillis());
    }

    @Test
    @DisplayName("From Entity Should Map Action (action id)")
    void fromEntity_ShouldMapAction_ActionID() {
        PositionEntity positionEntity = new PositionEntity();
        Position position = new Position(BigDecimal.ONE, BigDecimal.TEN);
        ActionEntity entity = new ActionEntity().setId(1L)
                                                .setLabel("wait")
                                                .setNextActions(List.of(2L))
                                                .setPosition(positionEntity);
        ExplicitWaitDetailsEntity details = new ExplicitWaitDetailsEntity(125L);
        when(positionMapper.fromEntity(positionEntity)).thenReturn(position);

        ExplicitWaitAction action = mapper.fromEntity(entity, details);
        assertEquals(1L, action.getActionID());
    }

    @Test
    @DisplayName("From Entity Should Map Action (label)")
    void fromEntity_ShouldMapAction_Label() {
        PositionEntity positionEntity = new PositionEntity();
        Position position = new Position(BigDecimal.ONE, BigDecimal.TEN);
        ActionEntity entity = new ActionEntity().setId(1L)
                                                .setLabel("wait")
                                                .setNextActions(List.of(2L))
                                                .setPosition(positionEntity);
        ExplicitWaitDetailsEntity details = new ExplicitWaitDetailsEntity(125L);
        when(positionMapper.fromEntity(positionEntity)).thenReturn(position);

        ExplicitWaitAction action = mapper.fromEntity(entity, details);
        assertEquals("wait", action.getLabel());
    }

    @Test
    @DisplayName("From Entity Should Map Action (next actions)")
    void fromEntity_ShouldMapAction_NextActions() {
        PositionEntity positionEntity = new PositionEntity();
        Position position = new Position(BigDecimal.ONE, BigDecimal.TEN);
        ActionEntity entity = new ActionEntity().setId(1L)
                                                .setLabel("wait")
                                                .setNextActions(List.of(2L))
                                                .setPosition(positionEntity);
        ExplicitWaitDetailsEntity details = new ExplicitWaitDetailsEntity(125L);
        when(positionMapper.fromEntity(positionEntity)).thenReturn(position);

        ExplicitWaitAction action = mapper.fromEntity(entity, details);
        assertEquals(List.of(2L), action.getNextActions());
    }

    @Test
    @DisplayName("From Entity Should Map Action (delay millis)")
    void fromEntity_ShouldMapAction_DelayMillis() {
        PositionEntity positionEntity = new PositionEntity();
        Position position = new Position(BigDecimal.ONE, BigDecimal.TEN);
        ActionEntity entity = new ActionEntity().setId(1L)
                                                .setLabel("wait")
                                                .setNextActions(List.of(2L))
                                                .setPosition(positionEntity);
        ExplicitWaitDetailsEntity details = new ExplicitWaitDetailsEntity(125L);
        when(positionMapper.fromEntity(positionEntity)).thenReturn(position);

        ExplicitWaitAction action = mapper.fromEntity(entity, details);
        assertEquals(125L, action.getDelayMillis());
    }

    @Test
    @DisplayName("From Entity Should Map Action (position)")
    void fromEntity_ShouldMapAction_Position() {
        PositionEntity positionEntity = new PositionEntity();
        Position position = new Position(BigDecimal.ONE, BigDecimal.TEN);
        ActionEntity entity = new ActionEntity().setId(1L)
                                                .setLabel("wait")
                                                .setNextActions(List.of(2L))
                                                .setPosition(positionEntity);
        ExplicitWaitDetailsEntity details = new ExplicitWaitDetailsEntity(125L);
        when(positionMapper.fromEntity(positionEntity)).thenReturn(position);

        ExplicitWaitAction action = mapper.fromEntity(entity, details);
        assertEquals(position, action.getPosition());
    }

}

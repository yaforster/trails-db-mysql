package io.github.yaforster.trails.adapter.mysql.testplan.mapper.detail.field;

import io.github.yaforster.trails.adapter.mysql.testplan.entity.ActionEntity;
import io.github.yaforster.trails.adapter.mysql.testplan.entity.PositionEntity;
import io.github.yaforster.trails.adapter.mysql.testplan.entity.details.ViewportMoveDetailsEntity;
import io.github.yaforster.trails.adapter.mysql.testplan.mapper.PositionEntityMapper;
import io.github.yaforster.trails.core.test.Position;
import io.github.yaforster.trails.core.test.action.browser.viewport.MoveViewportAction;
import io.github.yaforster.trails.core.test.action.browser.viewport.ViewportMove;
import io.github.yaforster.trails.core.test.action.browser.viewport.ViewportMoveDirection;
import io.github.yaforster.trails.core.test.action.browser.viewport.ViewportMoveUnit;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class ViewportMoveDetailsMapperTest {

    private final PositionEntityMapper positionMapper = mock(PositionEntityMapper.class);
    private final ViewportMoveDetailsMapper mapper = new ViewportMoveDetailsMapper(positionMapper);

    @Test
    @DisplayName("To Entity Should Map Fields (movement)")
    void toEntity_ShouldMapFields_Movement() {
        MoveViewportAction action = MoveViewportAction.builder()
                                                      .movement(ViewportMove.SCROLL_BY)
                                                      .direction(ViewportMoveDirection.DOWN)
                                                      .amount(0.5D)
                                                      .unit(ViewportMoveUnit.VIEWPORTS)
                                                      .delayAfterMoveMillis(250L)
                                                      .build();

        ViewportMoveDetailsEntity entity = mapper.toEntity(action);
        assertEquals(ViewportMove.SCROLL_BY, entity.getMovement());
    }

    @Test
    @DisplayName("To Entity Should Map Fields (direction)")
    void toEntity_ShouldMapFields_Direction() {
        MoveViewportAction action = MoveViewportAction.builder()
                                                      .movement(ViewportMove.SCROLL_BY)
                                                      .direction(ViewportMoveDirection.DOWN)
                                                      .amount(0.5D)
                                                      .unit(ViewportMoveUnit.VIEWPORTS)
                                                      .delayAfterMoveMillis(250L)
                                                      .build();

        ViewportMoveDetailsEntity entity = mapper.toEntity(action);
        assertEquals(ViewportMoveDirection.DOWN, entity.getDirection());
    }

    @Test
    @DisplayName("To Entity Should Map Fields (amount)")
    void toEntity_ShouldMapFields_Amount() {
        MoveViewportAction action = MoveViewportAction.builder()
                                                      .movement(ViewportMove.SCROLL_BY)
                                                      .direction(ViewportMoveDirection.DOWN)
                                                      .amount(0.5D)
                                                      .unit(ViewportMoveUnit.VIEWPORTS)
                                                      .delayAfterMoveMillis(250L)
                                                      .build();

        ViewportMoveDetailsEntity entity = mapper.toEntity(action);
        assertEquals(0.5D, entity.getAmount());
    }

    @Test
    @DisplayName("To Entity Should Map Fields (unit)")
    void toEntity_ShouldMapFields_Unit() {
        MoveViewportAction action = MoveViewportAction.builder()
                                                      .movement(ViewportMove.SCROLL_BY)
                                                      .direction(ViewportMoveDirection.DOWN)
                                                      .amount(0.5D)
                                                      .unit(ViewportMoveUnit.VIEWPORTS)
                                                      .delayAfterMoveMillis(250L)
                                                      .build();

        ViewportMoveDetailsEntity entity = mapper.toEntity(action);
        assertEquals(ViewportMoveUnit.VIEWPORTS, entity.getUnit());
    }

    @Test
    @DisplayName("To Entity Should Map Fields (delay after move millis)")
    void toEntity_ShouldMapFields_DelayAfterMoveMillis() {
        MoveViewportAction action = MoveViewportAction.builder()
                                                      .movement(ViewportMove.SCROLL_BY)
                                                      .direction(ViewportMoveDirection.DOWN)
                                                      .amount(0.5D)
                                                      .unit(ViewportMoveUnit.VIEWPORTS)
                                                      .delayAfterMoveMillis(250L)
                                                      .build();

        ViewportMoveDetailsEntity entity = mapper.toEntity(action);
        assertEquals(250L, entity.getDelayAfterMoveMillis());
    }

    @Test
    @DisplayName("From Entity Should Map Action (action id)")
    void fromEntity_ShouldMapAction_ActionID() {
        PositionEntity positionEntity = new PositionEntity();
        Position position = new Position(BigDecimal.ONE, BigDecimal.TEN);
        ActionEntity entity = new ActionEntity().setId(1L)
                                                .setLabel("move viewport")
                                                .setNextActions(List.of(2L))
                                                .setPosition(positionEntity);
        ViewportMoveDetailsEntity details = new ViewportMoveDetailsEntity(ViewportMove.PAGE_FLIP,
                ViewportMoveDirection.UP, 2D, ViewportMoveUnit.VIEWPORTS, 300L);
        when(positionMapper.fromEntity(positionEntity)).thenReturn(position);

        MoveViewportAction action = mapper.fromEntity(entity, details);
        assertEquals(1L, action.getActionID());
    }

    @Test
    @DisplayName("From Entity Should Map Action (label)")
    void fromEntity_ShouldMapAction_Label() {
        PositionEntity positionEntity = new PositionEntity();
        Position position = new Position(BigDecimal.ONE, BigDecimal.TEN);
        ActionEntity entity = new ActionEntity().setId(1L)
                                                .setLabel("move viewport")
                                                .setNextActions(List.of(2L))
                                                .setPosition(positionEntity);
        ViewportMoveDetailsEntity details = new ViewportMoveDetailsEntity(ViewportMove.PAGE_FLIP,
                ViewportMoveDirection.UP, 2D, ViewportMoveUnit.VIEWPORTS, 300L);
        when(positionMapper.fromEntity(positionEntity)).thenReturn(position);

        MoveViewportAction action = mapper.fromEntity(entity, details);
        assertEquals("move viewport", action.getLabel());
    }

    @Test
    @DisplayName("From Entity Should Map Action (next actions)")
    void fromEntity_ShouldMapAction_NextActions() {
        PositionEntity positionEntity = new PositionEntity();
        Position position = new Position(BigDecimal.ONE, BigDecimal.TEN);
        ActionEntity entity = new ActionEntity().setId(1L)
                                                .setLabel("move viewport")
                                                .setNextActions(List.of(2L))
                                                .setPosition(positionEntity);
        ViewportMoveDetailsEntity details = new ViewportMoveDetailsEntity(ViewportMove.PAGE_FLIP,
                ViewportMoveDirection.UP, 2D, ViewportMoveUnit.VIEWPORTS, 300L);
        when(positionMapper.fromEntity(positionEntity)).thenReturn(position);

        MoveViewportAction action = mapper.fromEntity(entity, details);
        assertEquals(List.of(2L), action.getNextActions());
    }

    @Test
    @DisplayName("From Entity Should Map Action (movement)")
    void fromEntity_ShouldMapAction_Movement() {
        PositionEntity positionEntity = new PositionEntity();
        Position position = new Position(BigDecimal.ONE, BigDecimal.TEN);
        ActionEntity entity = new ActionEntity().setId(1L)
                                                .setLabel("move viewport")
                                                .setNextActions(List.of(2L))
                                                .setPosition(positionEntity);
        ViewportMoveDetailsEntity details = new ViewportMoveDetailsEntity(ViewportMove.PAGE_FLIP,
                ViewportMoveDirection.UP, 2D, ViewportMoveUnit.VIEWPORTS, 300L);
        when(positionMapper.fromEntity(positionEntity)).thenReturn(position);

        MoveViewportAction action = mapper.fromEntity(entity, details);
        assertEquals(ViewportMove.PAGE_FLIP, action.getMovement());
    }

    @Test
    @DisplayName("From Entity Should Map Action (direction)")
    void fromEntity_ShouldMapAction_Direction() {
        PositionEntity positionEntity = new PositionEntity();
        Position position = new Position(BigDecimal.ONE, BigDecimal.TEN);
        ActionEntity entity = new ActionEntity().setId(1L)
                                                .setLabel("move viewport")
                                                .setNextActions(List.of(2L))
                                                .setPosition(positionEntity);
        ViewportMoveDetailsEntity details = new ViewportMoveDetailsEntity(ViewportMove.PAGE_FLIP,
                ViewportMoveDirection.UP, 2D, ViewportMoveUnit.VIEWPORTS, 300L);
        when(positionMapper.fromEntity(positionEntity)).thenReturn(position);

        MoveViewportAction action = mapper.fromEntity(entity, details);
        assertEquals(ViewportMoveDirection.UP, action.getDirection());
    }

    @Test
    @DisplayName("From Entity Should Map Action (amount)")
    void fromEntity_ShouldMapAction_Amount() {
        PositionEntity positionEntity = new PositionEntity();
        Position position = new Position(BigDecimal.ONE, BigDecimal.TEN);
        ActionEntity entity = new ActionEntity().setId(1L)
                                                .setLabel("move viewport")
                                                .setNextActions(List.of(2L))
                                                .setPosition(positionEntity);
        ViewportMoveDetailsEntity details = new ViewportMoveDetailsEntity(ViewportMove.PAGE_FLIP,
                ViewportMoveDirection.UP, 2D, ViewportMoveUnit.VIEWPORTS, 300L);
        when(positionMapper.fromEntity(positionEntity)).thenReturn(position);

        MoveViewportAction action = mapper.fromEntity(entity, details);
        assertEquals(2D, action.getAmount());
    }

    @Test
    @DisplayName("From Entity Should Map Action (unit)")
    void fromEntity_ShouldMapAction_Unit() {
        PositionEntity positionEntity = new PositionEntity();
        Position position = new Position(BigDecimal.ONE, BigDecimal.TEN);
        ActionEntity entity = new ActionEntity().setId(1L)
                                                .setLabel("move viewport")
                                                .setNextActions(List.of(2L))
                                                .setPosition(positionEntity);
        ViewportMoveDetailsEntity details = new ViewportMoveDetailsEntity(ViewportMove.PAGE_FLIP,
                ViewportMoveDirection.UP, 2D, ViewportMoveUnit.VIEWPORTS, 300L);
        when(positionMapper.fromEntity(positionEntity)).thenReturn(position);

        MoveViewportAction action = mapper.fromEntity(entity, details);
        assertEquals(ViewportMoveUnit.VIEWPORTS, action.getUnit());
    }

    @Test
    @DisplayName("From Entity Should Map Action (delay after move millis)")
    void fromEntity_ShouldMapAction_DelayAfterMoveMillis() {
        PositionEntity positionEntity = new PositionEntity();
        Position position = new Position(BigDecimal.ONE, BigDecimal.TEN);
        ActionEntity entity = new ActionEntity().setId(1L)
                                                .setLabel("move viewport")
                                                .setNextActions(List.of(2L))
                                                .setPosition(positionEntity);
        ViewportMoveDetailsEntity details = new ViewportMoveDetailsEntity(ViewportMove.PAGE_FLIP,
                ViewportMoveDirection.UP, 2D, ViewportMoveUnit.VIEWPORTS, 300L);
        when(positionMapper.fromEntity(positionEntity)).thenReturn(position);

        MoveViewportAction action = mapper.fromEntity(entity, details);
        assertEquals(300L, action.getDelayAfterMoveMillis());
    }

    @Test
    @DisplayName("From Entity Should Map Action (position)")
    void fromEntity_ShouldMapAction_Position() {
        PositionEntity positionEntity = new PositionEntity();
        Position position = new Position(BigDecimal.ONE, BigDecimal.TEN);
        ActionEntity entity = new ActionEntity().setId(1L)
                                                .setLabel("move viewport")
                                                .setNextActions(List.of(2L))
                                                .setPosition(positionEntity);
        ViewportMoveDetailsEntity details = new ViewportMoveDetailsEntity(ViewportMove.PAGE_FLIP,
                ViewportMoveDirection.UP, 2D, ViewportMoveUnit.VIEWPORTS, 300L);
        when(positionMapper.fromEntity(positionEntity)).thenReturn(position);

        MoveViewportAction action = mapper.fromEntity(entity, details);
        assertEquals(position, action.getPosition());
    }

}

package io.github.yaforster.trails.adapter.mysql.testplan.mapper.detail.field;

import io.github.yaforster.trails.adapter.mysql.testplan.entity.ActionEntity;
import io.github.yaforster.trails.adapter.mysql.testplan.entity.PositionEntity;
import io.github.yaforster.trails.adapter.mysql.testplan.entity.details.ResizeViewportDetailsEntity;
import io.github.yaforster.trails.adapter.mysql.testplan.mapper.PositionEntityMapper;
import io.github.yaforster.trails.core.test.Position;
import io.github.yaforster.trails.core.test.action.browser.ResizeViewportAction;
import io.github.yaforster.trails.core.test.action.browser.viewport.ViewportDimensions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

class ResizeViewportDetailsMapperTest {

    private final PositionEntityMapper positionMapper = Mockito.mock(PositionEntityMapper.class);
    private final ResizeViewportDetailsMapper mapper = new ResizeViewportDetailsMapper(positionMapper);

    @Test
    @DisplayName("To Entity maps Dimensions")
    void toEntity_mapsDimensions() {
        ResizeViewportAction action = ResizeViewportAction.builder()
                                                          .viewportDimensions(new ViewportDimensions(800, 600))
                                                          .build();

        ResizeViewportDetailsEntity entity = mapper.toEntity(action);

        assertEquals(800, entity.getViewportWidth());
        assertEquals(600, entity.getViewportHeight());
    }

    @Test
    @DisplayName("From Entity maps Dimensions And Common Action Fields (viewport dimensions)")
    void fromEntity_mapsDimensionsAndCommonActionFields_ViewportDimensions() {
        ActionEntity entity = new ActionEntity().setId(7L)
                                                .setLabel("resize")
                                                .setNextActions(List.of(8L))
                                                .setPosition(new PositionEntity());
        Position position = new Position(BigDecimal.ONE, BigDecimal.TEN);
        when(positionMapper.fromEntity(entity.getPosition())).thenReturn(position);

        ResizeViewportAction action = mapper.fromEntity(entity, new ResizeViewportDetailsEntity(800, 600));
        assertEquals(new ViewportDimensions(800, 600), action.getViewportDimensions());
    }

    @Test
    @DisplayName("From Entity maps Dimensions And Common Action Fields (action id)")
    void fromEntity_mapsDimensionsAndCommonActionFields_ActionID() {
        ActionEntity entity = new ActionEntity().setId(7L)
                                                .setLabel("resize")
                                                .setNextActions(List.of(8L))
                                                .setPosition(new PositionEntity());
        Position position = new Position(BigDecimal.ONE, BigDecimal.TEN);
        when(positionMapper.fromEntity(entity.getPosition())).thenReturn(position);

        ResizeViewportAction action = mapper.fromEntity(entity, new ResizeViewportDetailsEntity(800, 600));
        assertEquals(7L, action.getActionID());
    }

    @Test
    @DisplayName("From Entity maps Dimensions And Common Action Fields (label)")
    void fromEntity_mapsDimensionsAndCommonActionFields_Label() {
        ActionEntity entity = new ActionEntity().setId(7L)
                                                .setLabel("resize")
                                                .setNextActions(List.of(8L))
                                                .setPosition(new PositionEntity());
        Position position = new Position(BigDecimal.ONE, BigDecimal.TEN);
        when(positionMapper.fromEntity(entity.getPosition())).thenReturn(position);

        ResizeViewportAction action = mapper.fromEntity(entity, new ResizeViewportDetailsEntity(800, 600));
        assertEquals("resize", action.getLabel());
    }

    @Test
    @DisplayName("From Entity maps Dimensions And Common Action Fields (next actions)")
    void fromEntity_mapsDimensionsAndCommonActionFields_NextActions() {
        ActionEntity entity = new ActionEntity().setId(7L)
                                                .setLabel("resize")
                                                .setNextActions(List.of(8L))
                                                .setPosition(new PositionEntity());
        Position position = new Position(BigDecimal.ONE, BigDecimal.TEN);
        when(positionMapper.fromEntity(entity.getPosition())).thenReturn(position);

        ResizeViewportAction action = mapper.fromEntity(entity, new ResizeViewportDetailsEntity(800, 600));
        assertEquals(List.of(8L), action.getNextActions());
    }

    @Test
    @DisplayName("From Entity maps Dimensions And Common Action Fields (position)")
    void fromEntity_mapsDimensionsAndCommonActionFields_Position() {
        ActionEntity entity = new ActionEntity().setId(7L)
                                                .setLabel("resize")
                                                .setNextActions(List.of(8L))
                                                .setPosition(new PositionEntity());
        Position position = new Position(BigDecimal.ONE, BigDecimal.TEN);
        when(positionMapper.fromEntity(entity.getPosition())).thenReturn(position);

        ResizeViewportAction action = mapper.fromEntity(entity, new ResizeViewportDetailsEntity(800, 600));
        assertEquals(position, action.getPosition());
    }

}

package io.github.yaforster.trails.adapter.mysql.testplan.mapper.detail.field;

import io.github.yaforster.trails.adapter.mysql.testplan.entity.ActionEntity;
import io.github.yaforster.trails.adapter.mysql.testplan.entity.PositionEntity;
import io.github.yaforster.trails.adapter.mysql.testplan.entity.instruction.ValueComputationInstructionEntity;
import io.github.yaforster.trails.adapter.mysql.testplan.entity.details.CookieSearchDetailsEntity;
import io.github.yaforster.trails.adapter.mysql.testplan.mapper.PositionEntityMapper;
import io.github.yaforster.trails.adapter.mysql.testplan.mapper.ValueComputationInstructionEntityMapper;
import io.github.yaforster.trails.core.test.Position;
import io.github.yaforster.trails.core.test.action.browser.storage.CheckCookieAction;
import io.github.yaforster.trails.core.test.action.value.FixedValueInstruction;
import io.github.yaforster.trails.core.test.action.value.ValueComputationInstruction;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

class CheckCookieDetailsMapperTest {

    @Test
    @DisplayName("Check Cookie stored details preserves cookie name")
    void toEntity_mapsCookieName() {
        ValueComputationInstructionEntityMapper instructionMapper = Mockito.mock(
                ValueComputationInstructionEntityMapper.class);
        PositionEntityMapper positionMapper = Mockito.mock(PositionEntityMapper.class);
        CheckCookieDetailsMapper mapper = new CheckCookieDetailsMapper(instructionMapper, positionMapper);

        CheckCookieAction action = Mockito.mock(CheckCookieAction.class);
        ValueComputationInstruction instruction = new FixedValueInstruction("value");
        ValueComputationInstructionEntity instructionEntity = Mockito.mock(ValueComputationInstructionEntity.class);
        when(action.getCookieName()).thenReturn("cookie");
        when(action.getComputationInstruction()).thenReturn(instruction);
        when(instructionMapper.toEntity(instruction)).thenReturn(instructionEntity);

        CookieSearchDetailsEntity detailsEntity = mapper.toEntity(action);
        assertEquals("cookie", detailsEntity.getCookieName());
    }

    @Test
    @DisplayName("Check Cookie stored details preserves value computation")
    void toEntity_mapsValueComputation() {
        ValueComputationInstructionEntityMapper instructionMapper = Mockito.mock(
                ValueComputationInstructionEntityMapper.class);
        PositionEntityMapper positionMapper = Mockito.mock(PositionEntityMapper.class);
        CheckCookieDetailsMapper mapper = new CheckCookieDetailsMapper(instructionMapper, positionMapper);

        CheckCookieAction action = Mockito.mock(CheckCookieAction.class);
        ValueComputationInstruction instruction = new FixedValueInstruction("value");
        ValueComputationInstructionEntity instructionEntity = Mockito.mock(ValueComputationInstructionEntity.class);
        when(action.getCookieName()).thenReturn("cookie");
        when(action.getComputationInstruction()).thenReturn(instruction);
        when(instructionMapper.toEntity(instruction)).thenReturn(instructionEntity);

        CookieSearchDetailsEntity detailsEntity = mapper.toEntity(action);
        assertEquals(instructionEntity, detailsEntity.getValueComputation());
    }

    @Test
    @DisplayName("Check Cookie domain action preserves action id")
    void fromEntity_mapsActionID() {
        ValueComputationInstructionEntityMapper instructionMapper = Mockito.mock(
                ValueComputationInstructionEntityMapper.class);
        PositionEntityMapper positionMapper = Mockito.mock(PositionEntityMapper.class);
        CheckCookieDetailsMapper mapper = new CheckCookieDetailsMapper(instructionMapper, positionMapper);

        CheckCookieAction action = Mockito.mock(CheckCookieAction.class);
        ValueComputationInstruction instruction = new FixedValueInstruction("value");
        ValueComputationInstructionEntity instructionEntity = Mockito.mock(ValueComputationInstructionEntity.class);
        when(action.getCookieName()).thenReturn("cookie");
        when(action.getComputationInstruction()).thenReturn(instruction);
        when(instructionMapper.toEntity(instruction)).thenReturn(instructionEntity);

        CookieSearchDetailsEntity detailsEntity = mapper.toEntity(action);

        ActionEntity actionEntity = new ActionEntity().setId(10L)
                                                      .setLabel("action")
                                                      .setNextActions(List.of(2L, 3L))
                                                      .setId(1L)
                                                      .setLabel("cookie");
        PositionEntity positionEntity = new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                                                            .setYCoordinatePixels(BigDecimal.TEN);
        actionEntity.setPosition(positionEntity);
        Position mappedPosition = new Position(BigDecimal.ONE, BigDecimal.TEN);
        ValueComputationInstruction mappedInstruction = new FixedValueInstruction("mapped");
        when(instructionMapper.fromEntity(instructionEntity)).thenReturn(mappedInstruction);
        when(positionMapper.fromEntity(positionEntity)).thenReturn(mappedPosition);

        CheckCookieAction mappedAction = mapper.fromEntity(actionEntity, detailsEntity);
        assertEquals(actionEntity.getId(), mappedAction.getActionID());
    }

    @Test
    @DisplayName("Check Cookie domain action preserves label")
    void fromEntity_mapsLabel() {
        ValueComputationInstructionEntityMapper instructionMapper = Mockito.mock(
                ValueComputationInstructionEntityMapper.class);
        PositionEntityMapper positionMapper = Mockito.mock(PositionEntityMapper.class);
        CheckCookieDetailsMapper mapper = new CheckCookieDetailsMapper(instructionMapper, positionMapper);

        CheckCookieAction action = Mockito.mock(CheckCookieAction.class);
        ValueComputationInstruction instruction = new FixedValueInstruction("value");
        ValueComputationInstructionEntity instructionEntity = Mockito.mock(ValueComputationInstructionEntity.class);
        when(action.getCookieName()).thenReturn("cookie");
        when(action.getComputationInstruction()).thenReturn(instruction);
        when(instructionMapper.toEntity(instruction)).thenReturn(instructionEntity);

        CookieSearchDetailsEntity detailsEntity = mapper.toEntity(action);

        ActionEntity actionEntity = new ActionEntity().setId(10L)
                                                      .setLabel("action")
                                                      .setNextActions(List.of(2L, 3L))
                                                      .setId(1L)
                                                      .setLabel("cookie");
        PositionEntity positionEntity = new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                                                            .setYCoordinatePixels(BigDecimal.TEN);
        actionEntity.setPosition(positionEntity);
        Position mappedPosition = new Position(BigDecimal.ONE, BigDecimal.TEN);
        ValueComputationInstruction mappedInstruction = new FixedValueInstruction("mapped");
        when(instructionMapper.fromEntity(instructionEntity)).thenReturn(mappedInstruction);
        when(positionMapper.fromEntity(positionEntity)).thenReturn(mappedPosition);

        CheckCookieAction mappedAction = mapper.fromEntity(actionEntity, detailsEntity);
        assertEquals(actionEntity.getLabel(), mappedAction.getLabel());
    }

    @Test
    @DisplayName("Check Cookie domain action preserves next actions")
    void fromEntity_mapsNextActions() {
        ValueComputationInstructionEntityMapper instructionMapper = Mockito.mock(
                ValueComputationInstructionEntityMapper.class);
        PositionEntityMapper positionMapper = Mockito.mock(PositionEntityMapper.class);
        CheckCookieDetailsMapper mapper = new CheckCookieDetailsMapper(instructionMapper, positionMapper);

        CheckCookieAction action = Mockito.mock(CheckCookieAction.class);
        ValueComputationInstruction instruction = new FixedValueInstruction("value");
        ValueComputationInstructionEntity instructionEntity = Mockito.mock(ValueComputationInstructionEntity.class);
        when(action.getCookieName()).thenReturn("cookie");
        when(action.getComputationInstruction()).thenReturn(instruction);
        when(instructionMapper.toEntity(instruction)).thenReturn(instructionEntity);

        CookieSearchDetailsEntity detailsEntity = mapper.toEntity(action);

        ActionEntity actionEntity = new ActionEntity().setId(10L)
                                                      .setLabel("action")
                                                      .setNextActions(List.of(2L, 3L))
                                                      .setId(1L)
                                                      .setLabel("cookie");
        PositionEntity positionEntity = new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                                                            .setYCoordinatePixels(BigDecimal.TEN);
        actionEntity.setPosition(positionEntity);
        Position mappedPosition = new Position(BigDecimal.ONE, BigDecimal.TEN);
        ValueComputationInstruction mappedInstruction = new FixedValueInstruction("mapped");
        when(instructionMapper.fromEntity(instructionEntity)).thenReturn(mappedInstruction);
        when(positionMapper.fromEntity(positionEntity)).thenReturn(mappedPosition);

        CheckCookieAction mappedAction = mapper.fromEntity(actionEntity, detailsEntity);
        assertEquals(actionEntity.getNextActions(), mappedAction.getNextActions());
    }

    @Test
    @DisplayName("Check Cookie domain action preserves cookie name")
    void fromEntity_mapsCookieName() {
        ValueComputationInstructionEntityMapper instructionMapper = Mockito.mock(
                ValueComputationInstructionEntityMapper.class);
        PositionEntityMapper positionMapper = Mockito.mock(PositionEntityMapper.class);
        CheckCookieDetailsMapper mapper = new CheckCookieDetailsMapper(instructionMapper, positionMapper);

        CheckCookieAction action = Mockito.mock(CheckCookieAction.class);
        ValueComputationInstruction instruction = new FixedValueInstruction("value");
        ValueComputationInstructionEntity instructionEntity = Mockito.mock(ValueComputationInstructionEntity.class);
        when(action.getCookieName()).thenReturn("cookie");
        when(action.getComputationInstruction()).thenReturn(instruction);
        when(instructionMapper.toEntity(instruction)).thenReturn(instructionEntity);

        CookieSearchDetailsEntity detailsEntity = mapper.toEntity(action);

        ActionEntity actionEntity = new ActionEntity().setId(10L)
                                                      .setLabel("action")
                                                      .setNextActions(List.of(2L, 3L))
                                                      .setId(1L)
                                                      .setLabel("cookie");
        PositionEntity positionEntity = new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                                                            .setYCoordinatePixels(BigDecimal.TEN);
        actionEntity.setPosition(positionEntity);
        Position mappedPosition = new Position(BigDecimal.ONE, BigDecimal.TEN);
        ValueComputationInstruction mappedInstruction = new FixedValueInstruction("mapped");
        when(instructionMapper.fromEntity(instructionEntity)).thenReturn(mappedInstruction);
        when(positionMapper.fromEntity(positionEntity)).thenReturn(mappedPosition);

        CheckCookieAction mappedAction = mapper.fromEntity(actionEntity, detailsEntity);
        assertEquals(detailsEntity.getCookieName(), mappedAction.getCookieName());
    }

    @Test
    @DisplayName("Check Cookie domain action preserves computation instruction")
    void fromEntity_mapsComputationInstruction() {
        ValueComputationInstructionEntityMapper instructionMapper = Mockito.mock(
                ValueComputationInstructionEntityMapper.class);
        PositionEntityMapper positionMapper = Mockito.mock(PositionEntityMapper.class);
        CheckCookieDetailsMapper mapper = new CheckCookieDetailsMapper(instructionMapper, positionMapper);

        CheckCookieAction action = Mockito.mock(CheckCookieAction.class);
        ValueComputationInstruction instruction = new FixedValueInstruction("value");
        ValueComputationInstructionEntity instructionEntity = Mockito.mock(ValueComputationInstructionEntity.class);
        when(action.getCookieName()).thenReturn("cookie");
        when(action.getComputationInstruction()).thenReturn(instruction);
        when(instructionMapper.toEntity(instruction)).thenReturn(instructionEntity);

        CookieSearchDetailsEntity detailsEntity = mapper.toEntity(action);

        ActionEntity actionEntity = new ActionEntity().setId(10L)
                                                      .setLabel("action")
                                                      .setNextActions(List.of(2L, 3L))
                                                      .setId(1L)
                                                      .setLabel("cookie");
        PositionEntity positionEntity = new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                                                            .setYCoordinatePixels(BigDecimal.TEN);
        actionEntity.setPosition(positionEntity);
        Position mappedPosition = new Position(BigDecimal.ONE, BigDecimal.TEN);
        ValueComputationInstruction mappedInstruction = new FixedValueInstruction("mapped");
        when(instructionMapper.fromEntity(instructionEntity)).thenReturn(mappedInstruction);
        when(positionMapper.fromEntity(positionEntity)).thenReturn(mappedPosition);

        CheckCookieAction mappedAction = mapper.fromEntity(actionEntity, detailsEntity);
        assertEquals(mappedInstruction, mappedAction.getComputationInstruction());
    }

    @Test
    @DisplayName("Check Cookie domain action preserves position")
    void fromEntity_mapsPosition() {
        ValueComputationInstructionEntityMapper instructionMapper = Mockito.mock(
                ValueComputationInstructionEntityMapper.class);
        PositionEntityMapper positionMapper = Mockito.mock(PositionEntityMapper.class);
        CheckCookieDetailsMapper mapper = new CheckCookieDetailsMapper(instructionMapper, positionMapper);

        CheckCookieAction action = Mockito.mock(CheckCookieAction.class);
        ValueComputationInstruction instruction = new FixedValueInstruction("value");
        ValueComputationInstructionEntity instructionEntity = Mockito.mock(ValueComputationInstructionEntity.class);
        when(action.getCookieName()).thenReturn("cookie");
        when(action.getComputationInstruction()).thenReturn(instruction);
        when(instructionMapper.toEntity(instruction)).thenReturn(instructionEntity);

        CookieSearchDetailsEntity detailsEntity = mapper.toEntity(action);

        ActionEntity actionEntity = new ActionEntity().setId(10L)
                                                      .setLabel("action")
                                                      .setNextActions(List.of(2L, 3L))
                                                      .setId(1L)
                                                      .setLabel("cookie");
        PositionEntity positionEntity = new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                                                            .setYCoordinatePixels(BigDecimal.TEN);
        actionEntity.setPosition(positionEntity);
        Position mappedPosition = new Position(BigDecimal.ONE, BigDecimal.TEN);
        ValueComputationInstruction mappedInstruction = new FixedValueInstruction("mapped");
        when(instructionMapper.fromEntity(instructionEntity)).thenReturn(mappedInstruction);
        when(positionMapper.fromEntity(positionEntity)).thenReturn(mappedPosition);

        CheckCookieAction mappedAction = mapper.fromEntity(actionEntity, detailsEntity);
        assertEquals(mappedPosition, mappedAction.getPosition());
    }

}

package io.github.yaforster.trails.adapter.mysql.testplan.mapper.detail.field;

import io.github.yaforster.trails.adapter.mysql.testplan.entity.ActionEntity;
import io.github.yaforster.trails.adapter.mysql.testplan.entity.PositionEntity;
import io.github.yaforster.trails.adapter.mysql.testplan.entity.instruction.ValueComputationInstructionEntity;
import io.github.yaforster.trails.adapter.mysql.testplan.entity.details.SwitchWebsiteDetailsEntity;
import io.github.yaforster.trails.adapter.mysql.testplan.mapper.PositionEntityMapper;
import io.github.yaforster.trails.adapter.mysql.testplan.mapper.ValueComputationInstructionEntityMapper;
import io.github.yaforster.trails.core.test.Position;
import io.github.yaforster.trails.core.test.action.value.FixedValueInstruction;
import io.github.yaforster.trails.core.test.action.browser.SwitchWebsiteAction;
import io.github.yaforster.trails.core.test.action.value.ValueComputationInstruction;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

class SwitchWebsiteDetailsMapperTest {

    @Test
    @DisplayName("Switch Website stored details preserves value computation")
    void toEntity_mapsValueComputation() {
        ValueComputationInstructionEntityMapper instructionMapper = Mockito.mock(
                ValueComputationInstructionEntityMapper.class);
        PositionEntityMapper positionMapper = Mockito.mock(PositionEntityMapper.class);
        SwitchWebsiteDetailsMapper mapper = new SwitchWebsiteDetailsMapper(instructionMapper, positionMapper);

        SwitchWebsiteAction action = Mockito.mock(SwitchWebsiteAction.class);
        ValueComputationInstruction instruction = new FixedValueInstruction("https://example.com");
        ValueComputationInstructionEntity instructionEntity = Mockito.mock(ValueComputationInstructionEntity.class);
        when(action.getComputationInstruction()).thenReturn(instruction);
        when(instructionMapper.toEntity(instruction)).thenReturn(instructionEntity);

        SwitchWebsiteDetailsEntity detailsEntity = mapper.toEntity(action);
        assertEquals(instructionEntity, detailsEntity.getValueComputation());
    }

    @Test
    @DisplayName("Switch Website domain action preserves action id")
    void fromEntity_mapsActionID() {
        ValueComputationInstructionEntityMapper instructionMapper = Mockito.mock(
                ValueComputationInstructionEntityMapper.class);
        PositionEntityMapper positionMapper = Mockito.mock(PositionEntityMapper.class);
        SwitchWebsiteDetailsMapper mapper = new SwitchWebsiteDetailsMapper(instructionMapper, positionMapper);

        SwitchWebsiteAction action = Mockito.mock(SwitchWebsiteAction.class);
        ValueComputationInstruction instruction = new FixedValueInstruction("https://example.com");
        ValueComputationInstructionEntity instructionEntity = Mockito.mock(ValueComputationInstructionEntity.class);
        when(action.getComputationInstruction()).thenReturn(instruction);
        when(instructionMapper.toEntity(instruction)).thenReturn(instructionEntity);

        SwitchWebsiteDetailsEntity detailsEntity = mapper.toEntity(action);

        ActionEntity actionEntity = new ActionEntity().setId(10L)
                                                      .setLabel("action")
                                                      .setNextActions(List.of(2L, 3L))
                                                      .setId(4L)
                                                      .setLabel("switch");
        PositionEntity positionEntity = new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                                                            .setYCoordinatePixels(BigDecimal.TEN);
        actionEntity.setPosition(positionEntity);
        Position mappedPosition = new Position(BigDecimal.ONE, BigDecimal.TEN);
        ValueComputationInstruction mappedInstruction = new FixedValueInstruction("mapped");
        when(instructionMapper.fromEntity(instructionEntity)).thenReturn(mappedInstruction);
        when(positionMapper.fromEntity(positionEntity)).thenReturn(mappedPosition);

        SwitchWebsiteAction mappedAction = mapper.fromEntity(actionEntity, detailsEntity);
        assertEquals(actionEntity.getId(), mappedAction.getActionID());
    }

    @Test
    @DisplayName("Switch Website domain action preserves label")
    void fromEntity_mapsLabel() {
        ValueComputationInstructionEntityMapper instructionMapper = Mockito.mock(
                ValueComputationInstructionEntityMapper.class);
        PositionEntityMapper positionMapper = Mockito.mock(PositionEntityMapper.class);
        SwitchWebsiteDetailsMapper mapper = new SwitchWebsiteDetailsMapper(instructionMapper, positionMapper);

        SwitchWebsiteAction action = Mockito.mock(SwitchWebsiteAction.class);
        ValueComputationInstruction instruction = new FixedValueInstruction("https://example.com");
        ValueComputationInstructionEntity instructionEntity = Mockito.mock(ValueComputationInstructionEntity.class);
        when(action.getComputationInstruction()).thenReturn(instruction);
        when(instructionMapper.toEntity(instruction)).thenReturn(instructionEntity);

        SwitchWebsiteDetailsEntity detailsEntity = mapper.toEntity(action);

        ActionEntity actionEntity = new ActionEntity().setId(10L)
                                                      .setLabel("action")
                                                      .setNextActions(List.of(2L, 3L))
                                                      .setId(4L)
                                                      .setLabel("switch");
        PositionEntity positionEntity = new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                                                            .setYCoordinatePixels(BigDecimal.TEN);
        actionEntity.setPosition(positionEntity);
        Position mappedPosition = new Position(BigDecimal.ONE, BigDecimal.TEN);
        ValueComputationInstruction mappedInstruction = new FixedValueInstruction("mapped");
        when(instructionMapper.fromEntity(instructionEntity)).thenReturn(mappedInstruction);
        when(positionMapper.fromEntity(positionEntity)).thenReturn(mappedPosition);

        SwitchWebsiteAction mappedAction = mapper.fromEntity(actionEntity, detailsEntity);
        assertEquals(actionEntity.getLabel(), mappedAction.getLabel());
    }

    @Test
    @DisplayName("Switch Website domain action preserves next actions")
    void fromEntity_mapsNextActions() {
        ValueComputationInstructionEntityMapper instructionMapper = Mockito.mock(
                ValueComputationInstructionEntityMapper.class);
        PositionEntityMapper positionMapper = Mockito.mock(PositionEntityMapper.class);
        SwitchWebsiteDetailsMapper mapper = new SwitchWebsiteDetailsMapper(instructionMapper, positionMapper);

        SwitchWebsiteAction action = Mockito.mock(SwitchWebsiteAction.class);
        ValueComputationInstruction instruction = new FixedValueInstruction("https://example.com");
        ValueComputationInstructionEntity instructionEntity = Mockito.mock(ValueComputationInstructionEntity.class);
        when(action.getComputationInstruction()).thenReturn(instruction);
        when(instructionMapper.toEntity(instruction)).thenReturn(instructionEntity);

        SwitchWebsiteDetailsEntity detailsEntity = mapper.toEntity(action);

        ActionEntity actionEntity = new ActionEntity().setId(10L)
                                                      .setLabel("action")
                                                      .setNextActions(List.of(2L, 3L))
                                                      .setId(4L)
                                                      .setLabel("switch");
        PositionEntity positionEntity = new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                                                            .setYCoordinatePixels(BigDecimal.TEN);
        actionEntity.setPosition(positionEntity);
        Position mappedPosition = new Position(BigDecimal.ONE, BigDecimal.TEN);
        ValueComputationInstruction mappedInstruction = new FixedValueInstruction("mapped");
        when(instructionMapper.fromEntity(instructionEntity)).thenReturn(mappedInstruction);
        when(positionMapper.fromEntity(positionEntity)).thenReturn(mappedPosition);

        SwitchWebsiteAction mappedAction = mapper.fromEntity(actionEntity, detailsEntity);
        assertEquals(actionEntity.getNextActions(), mappedAction.getNextActions());
    }

    @Test
    @DisplayName("Switch Website domain action preserves computation instruction")
    void fromEntity_mapsComputationInstruction() {
        ValueComputationInstructionEntityMapper instructionMapper = Mockito.mock(
                ValueComputationInstructionEntityMapper.class);
        PositionEntityMapper positionMapper = Mockito.mock(PositionEntityMapper.class);
        SwitchWebsiteDetailsMapper mapper = new SwitchWebsiteDetailsMapper(instructionMapper, positionMapper);

        SwitchWebsiteAction action = Mockito.mock(SwitchWebsiteAction.class);
        ValueComputationInstruction instruction = new FixedValueInstruction("https://example.com");
        ValueComputationInstructionEntity instructionEntity = Mockito.mock(ValueComputationInstructionEntity.class);
        when(action.getComputationInstruction()).thenReturn(instruction);
        when(instructionMapper.toEntity(instruction)).thenReturn(instructionEntity);

        SwitchWebsiteDetailsEntity detailsEntity = mapper.toEntity(action);

        ActionEntity actionEntity = new ActionEntity().setId(10L)
                                                      .setLabel("action")
                                                      .setNextActions(List.of(2L, 3L))
                                                      .setId(4L)
                                                      .setLabel("switch");
        PositionEntity positionEntity = new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                                                            .setYCoordinatePixels(BigDecimal.TEN);
        actionEntity.setPosition(positionEntity);
        Position mappedPosition = new Position(BigDecimal.ONE, BigDecimal.TEN);
        ValueComputationInstruction mappedInstruction = new FixedValueInstruction("mapped");
        when(instructionMapper.fromEntity(instructionEntity)).thenReturn(mappedInstruction);
        when(positionMapper.fromEntity(positionEntity)).thenReturn(mappedPosition);

        SwitchWebsiteAction mappedAction = mapper.fromEntity(actionEntity, detailsEntity);
        assertEquals(mappedInstruction, mappedAction.getComputationInstruction());
    }

    @Test
    @DisplayName("Switch Website domain action preserves position")
    void fromEntity_mapsPosition() {
        ValueComputationInstructionEntityMapper instructionMapper = Mockito.mock(
                ValueComputationInstructionEntityMapper.class);
        PositionEntityMapper positionMapper = Mockito.mock(PositionEntityMapper.class);
        SwitchWebsiteDetailsMapper mapper = new SwitchWebsiteDetailsMapper(instructionMapper, positionMapper);

        SwitchWebsiteAction action = Mockito.mock(SwitchWebsiteAction.class);
        ValueComputationInstruction instruction = new FixedValueInstruction("https://example.com");
        ValueComputationInstructionEntity instructionEntity = Mockito.mock(ValueComputationInstructionEntity.class);
        when(action.getComputationInstruction()).thenReturn(instruction);
        when(instructionMapper.toEntity(instruction)).thenReturn(instructionEntity);

        SwitchWebsiteDetailsEntity detailsEntity = mapper.toEntity(action);

        ActionEntity actionEntity = new ActionEntity().setId(10L)
                                                      .setLabel("action")
                                                      .setNextActions(List.of(2L, 3L))
                                                      .setId(4L)
                                                      .setLabel("switch");
        PositionEntity positionEntity = new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                                                            .setYCoordinatePixels(BigDecimal.TEN);
        actionEntity.setPosition(positionEntity);
        Position mappedPosition = new Position(BigDecimal.ONE, BigDecimal.TEN);
        ValueComputationInstruction mappedInstruction = new FixedValueInstruction("mapped");
        when(instructionMapper.fromEntity(instructionEntity)).thenReturn(mappedInstruction);
        when(positionMapper.fromEntity(positionEntity)).thenReturn(mappedPosition);

        SwitchWebsiteAction mappedAction = mapper.fromEntity(actionEntity, detailsEntity);
        assertEquals(mappedPosition, mappedAction.getPosition());
    }

}

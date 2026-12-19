package io.github.yaforster.trails.adapter.mysql.testplan.mapper.detail.field;

import io.github.yaforster.trails.adapter.mysql.testplan.entity.ActionEntity;
import io.github.yaforster.trails.adapter.mysql.testplan.entity.PositionEntity;
import io.github.yaforster.trails.adapter.mysql.testplan.entity.instruction.ValueComputationInstructionEntity;
import io.github.yaforster.trails.adapter.mysql.testplan.entity.details.SessionStorageSearchDetailsEntity;
import io.github.yaforster.trails.adapter.mysql.testplan.mapper.PositionEntityMapper;
import io.github.yaforster.trails.adapter.mysql.testplan.mapper.ValueComputationInstructionEntityMapper;
import io.github.yaforster.trails.core.test.Position;
import io.github.yaforster.trails.core.test.action.browser.storage.CheckSessionStorageAction;
import io.github.yaforster.trails.core.test.action.value.FixedValueInstruction;
import io.github.yaforster.trails.core.test.action.value.ValueComputationInstruction;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

class CheckSessionStorageDetailsMapperTest {

    @Test
    @DisplayName("Check Session Storage stored details preserves storage key")
    void toEntity_mapsStorageKey() {
        ValueComputationInstructionEntityMapper instructionMapper = Mockito.mock(
                ValueComputationInstructionEntityMapper.class);
        PositionEntityMapper positionMapper = Mockito.mock(PositionEntityMapper.class);
        CheckSessionStorageDetailsMapper mapper = new CheckSessionStorageDetailsMapper(instructionMapper,
                positionMapper);

        CheckSessionStorageAction action = Mockito.mock(CheckSessionStorageAction.class);
        ValueComputationInstruction instruction = new FixedValueInstruction("value");
        ValueComputationInstructionEntity instructionEntity = Mockito.mock(ValueComputationInstructionEntity.class);
        when(action.getSessionStorageItemKey()).thenReturn("ss-key");
        when(action.getComputationInstruction()).thenReturn(instruction);
        when(instructionMapper.toEntity(instruction)).thenReturn(instructionEntity);

        SessionStorageSearchDetailsEntity detailsEntity = mapper.toEntity(action);
        assertEquals("ss-key", detailsEntity.getStorageKey());
    }

    @Test
    @DisplayName("Check Session Storage stored details preserves value computation")
    void toEntity_mapsValueComputation() {
        ValueComputationInstructionEntityMapper instructionMapper = Mockito.mock(
                ValueComputationInstructionEntityMapper.class);
        PositionEntityMapper positionMapper = Mockito.mock(PositionEntityMapper.class);
        CheckSessionStorageDetailsMapper mapper = new CheckSessionStorageDetailsMapper(instructionMapper,
                positionMapper);

        CheckSessionStorageAction action = Mockito.mock(CheckSessionStorageAction.class);
        ValueComputationInstruction instruction = new FixedValueInstruction("value");
        ValueComputationInstructionEntity instructionEntity = Mockito.mock(ValueComputationInstructionEntity.class);
        when(action.getSessionStorageItemKey()).thenReturn("ss-key");
        when(action.getComputationInstruction()).thenReturn(instruction);
        when(instructionMapper.toEntity(instruction)).thenReturn(instructionEntity);

        SessionStorageSearchDetailsEntity detailsEntity = mapper.toEntity(action);
        assertEquals(instructionEntity, detailsEntity.getValueComputation());
    }

    @Test
    @DisplayName("Check Session Storage domain action preserves action id")
    void fromEntity_mapsActionID() {
        ValueComputationInstructionEntityMapper instructionMapper = Mockito.mock(
                ValueComputationInstructionEntityMapper.class);
        PositionEntityMapper positionMapper = Mockito.mock(PositionEntityMapper.class);
        CheckSessionStorageDetailsMapper mapper = new CheckSessionStorageDetailsMapper(instructionMapper,
                positionMapper);

        CheckSessionStorageAction action = Mockito.mock(CheckSessionStorageAction.class);
        ValueComputationInstruction instruction = new FixedValueInstruction("value");
        ValueComputationInstructionEntity instructionEntity = Mockito.mock(ValueComputationInstructionEntity.class);
        when(action.getSessionStorageItemKey()).thenReturn("ss-key");
        when(action.getComputationInstruction()).thenReturn(instruction);
        when(instructionMapper.toEntity(instruction)).thenReturn(instructionEntity);

        SessionStorageSearchDetailsEntity detailsEntity = mapper.toEntity(action);

        ActionEntity actionEntity = new ActionEntity().setId(10L)
                                                      .setLabel("action")
                                                      .setNextActions(List.of(2L, 3L))
                                                      .setId(3L)
                                                      .setLabel("ss");
        PositionEntity positionEntity = new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                                                            .setYCoordinatePixels(BigDecimal.TEN);
        actionEntity.setPosition(positionEntity);
        Position mappedPosition = new Position(BigDecimal.ONE, BigDecimal.TEN);
        ValueComputationInstruction mappedInstruction = new FixedValueInstruction("mapped");
        when(instructionMapper.fromEntity(instructionEntity)).thenReturn(mappedInstruction);
        when(positionMapper.fromEntity(positionEntity)).thenReturn(mappedPosition);

        CheckSessionStorageAction mappedAction = mapper.fromEntity(actionEntity, detailsEntity);
        assertEquals(actionEntity.getId(), mappedAction.getActionID());
    }

    @Test
    @DisplayName("Check Session Storage domain action preserves label")
    void fromEntity_mapsLabel() {
        ValueComputationInstructionEntityMapper instructionMapper = Mockito.mock(
                ValueComputationInstructionEntityMapper.class);
        PositionEntityMapper positionMapper = Mockito.mock(PositionEntityMapper.class);
        CheckSessionStorageDetailsMapper mapper = new CheckSessionStorageDetailsMapper(instructionMapper,
                positionMapper);

        CheckSessionStorageAction action = Mockito.mock(CheckSessionStorageAction.class);
        ValueComputationInstruction instruction = new FixedValueInstruction("value");
        ValueComputationInstructionEntity instructionEntity = Mockito.mock(ValueComputationInstructionEntity.class);
        when(action.getSessionStorageItemKey()).thenReturn("ss-key");
        when(action.getComputationInstruction()).thenReturn(instruction);
        when(instructionMapper.toEntity(instruction)).thenReturn(instructionEntity);

        SessionStorageSearchDetailsEntity detailsEntity = mapper.toEntity(action);

        ActionEntity actionEntity = new ActionEntity().setId(10L)
                                                      .setLabel("action")
                                                      .setNextActions(List.of(2L, 3L))
                                                      .setId(3L)
                                                      .setLabel("ss");
        PositionEntity positionEntity = new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                                                            .setYCoordinatePixels(BigDecimal.TEN);
        actionEntity.setPosition(positionEntity);
        Position mappedPosition = new Position(BigDecimal.ONE, BigDecimal.TEN);
        ValueComputationInstruction mappedInstruction = new FixedValueInstruction("mapped");
        when(instructionMapper.fromEntity(instructionEntity)).thenReturn(mappedInstruction);
        when(positionMapper.fromEntity(positionEntity)).thenReturn(mappedPosition);

        CheckSessionStorageAction mappedAction = mapper.fromEntity(actionEntity, detailsEntity);
        assertEquals(actionEntity.getLabel(), mappedAction.getLabel());
    }

    @Test
    @DisplayName("Check Session Storage domain action preserves next actions")
    void fromEntity_mapsNextActions() {
        ValueComputationInstructionEntityMapper instructionMapper = Mockito.mock(
                ValueComputationInstructionEntityMapper.class);
        PositionEntityMapper positionMapper = Mockito.mock(PositionEntityMapper.class);
        CheckSessionStorageDetailsMapper mapper = new CheckSessionStorageDetailsMapper(instructionMapper,
                positionMapper);

        CheckSessionStorageAction action = Mockito.mock(CheckSessionStorageAction.class);
        ValueComputationInstruction instruction = new FixedValueInstruction("value");
        ValueComputationInstructionEntity instructionEntity = Mockito.mock(ValueComputationInstructionEntity.class);
        when(action.getSessionStorageItemKey()).thenReturn("ss-key");
        when(action.getComputationInstruction()).thenReturn(instruction);
        when(instructionMapper.toEntity(instruction)).thenReturn(instructionEntity);

        SessionStorageSearchDetailsEntity detailsEntity = mapper.toEntity(action);

        ActionEntity actionEntity = new ActionEntity().setId(10L)
                                                      .setLabel("action")
                                                      .setNextActions(List.of(2L, 3L))
                                                      .setId(3L)
                                                      .setLabel("ss");
        PositionEntity positionEntity = new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                                                            .setYCoordinatePixels(BigDecimal.TEN);
        actionEntity.setPosition(positionEntity);
        Position mappedPosition = new Position(BigDecimal.ONE, BigDecimal.TEN);
        ValueComputationInstruction mappedInstruction = new FixedValueInstruction("mapped");
        when(instructionMapper.fromEntity(instructionEntity)).thenReturn(mappedInstruction);
        when(positionMapper.fromEntity(positionEntity)).thenReturn(mappedPosition);

        CheckSessionStorageAction mappedAction = mapper.fromEntity(actionEntity, detailsEntity);
        assertEquals(actionEntity.getNextActions(), mappedAction.getNextActions());
    }

    @Test
    @DisplayName("Check Session Storage domain action preserves session storage item key")
    void fromEntity_mapsSessionStorageItemKey() {
        ValueComputationInstructionEntityMapper instructionMapper = Mockito.mock(
                ValueComputationInstructionEntityMapper.class);
        PositionEntityMapper positionMapper = Mockito.mock(PositionEntityMapper.class);
        CheckSessionStorageDetailsMapper mapper = new CheckSessionStorageDetailsMapper(instructionMapper,
                positionMapper);

        CheckSessionStorageAction action = Mockito.mock(CheckSessionStorageAction.class);
        ValueComputationInstruction instruction = new FixedValueInstruction("value");
        ValueComputationInstructionEntity instructionEntity = Mockito.mock(ValueComputationInstructionEntity.class);
        when(action.getSessionStorageItemKey()).thenReturn("ss-key");
        when(action.getComputationInstruction()).thenReturn(instruction);
        when(instructionMapper.toEntity(instruction)).thenReturn(instructionEntity);

        SessionStorageSearchDetailsEntity detailsEntity = mapper.toEntity(action);

        ActionEntity actionEntity = new ActionEntity().setId(10L)
                                                      .setLabel("action")
                                                      .setNextActions(List.of(2L, 3L))
                                                      .setId(3L)
                                                      .setLabel("ss");
        PositionEntity positionEntity = new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                                                            .setYCoordinatePixels(BigDecimal.TEN);
        actionEntity.setPosition(positionEntity);
        Position mappedPosition = new Position(BigDecimal.ONE, BigDecimal.TEN);
        ValueComputationInstruction mappedInstruction = new FixedValueInstruction("mapped");
        when(instructionMapper.fromEntity(instructionEntity)).thenReturn(mappedInstruction);
        when(positionMapper.fromEntity(positionEntity)).thenReturn(mappedPosition);

        CheckSessionStorageAction mappedAction = mapper.fromEntity(actionEntity, detailsEntity);
        assertEquals(detailsEntity.getStorageKey(), mappedAction.getSessionStorageItemKey());
    }

    @Test
    @DisplayName("Check Session Storage domain action preserves computation instruction")
    void fromEntity_mapsComputationInstruction() {
        ValueComputationInstructionEntityMapper instructionMapper = Mockito.mock(
                ValueComputationInstructionEntityMapper.class);
        PositionEntityMapper positionMapper = Mockito.mock(PositionEntityMapper.class);
        CheckSessionStorageDetailsMapper mapper = new CheckSessionStorageDetailsMapper(instructionMapper,
                positionMapper);

        CheckSessionStorageAction action = Mockito.mock(CheckSessionStorageAction.class);
        ValueComputationInstruction instruction = new FixedValueInstruction("value");
        ValueComputationInstructionEntity instructionEntity = Mockito.mock(ValueComputationInstructionEntity.class);
        when(action.getSessionStorageItemKey()).thenReturn("ss-key");
        when(action.getComputationInstruction()).thenReturn(instruction);
        when(instructionMapper.toEntity(instruction)).thenReturn(instructionEntity);

        SessionStorageSearchDetailsEntity detailsEntity = mapper.toEntity(action);

        ActionEntity actionEntity = new ActionEntity().setId(10L)
                                                      .setLabel("action")
                                                      .setNextActions(List.of(2L, 3L))
                                                      .setId(3L)
                                                      .setLabel("ss");
        PositionEntity positionEntity = new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                                                            .setYCoordinatePixels(BigDecimal.TEN);
        actionEntity.setPosition(positionEntity);
        Position mappedPosition = new Position(BigDecimal.ONE, BigDecimal.TEN);
        ValueComputationInstruction mappedInstruction = new FixedValueInstruction("mapped");
        when(instructionMapper.fromEntity(instructionEntity)).thenReturn(mappedInstruction);
        when(positionMapper.fromEntity(positionEntity)).thenReturn(mappedPosition);

        CheckSessionStorageAction mappedAction = mapper.fromEntity(actionEntity, detailsEntity);
        assertEquals(mappedInstruction, mappedAction.getComputationInstruction());
    }

    @Test
    @DisplayName("Check Session Storage domain action preserves position")
    void fromEntity_mapsPosition() {
        ValueComputationInstructionEntityMapper instructionMapper = Mockito.mock(
                ValueComputationInstructionEntityMapper.class);
        PositionEntityMapper positionMapper = Mockito.mock(PositionEntityMapper.class);
        CheckSessionStorageDetailsMapper mapper = new CheckSessionStorageDetailsMapper(instructionMapper,
                positionMapper);

        CheckSessionStorageAction action = Mockito.mock(CheckSessionStorageAction.class);
        ValueComputationInstruction instruction = new FixedValueInstruction("value");
        ValueComputationInstructionEntity instructionEntity = Mockito.mock(ValueComputationInstructionEntity.class);
        when(action.getSessionStorageItemKey()).thenReturn("ss-key");
        when(action.getComputationInstruction()).thenReturn(instruction);
        when(instructionMapper.toEntity(instruction)).thenReturn(instructionEntity);

        SessionStorageSearchDetailsEntity detailsEntity = mapper.toEntity(action);

        ActionEntity actionEntity = new ActionEntity().setId(10L)
                                                      .setLabel("action")
                                                      .setNextActions(List.of(2L, 3L))
                                                      .setId(3L)
                                                      .setLabel("ss");
        PositionEntity positionEntity = new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                                                            .setYCoordinatePixels(BigDecimal.TEN);
        actionEntity.setPosition(positionEntity);
        Position mappedPosition = new Position(BigDecimal.ONE, BigDecimal.TEN);
        ValueComputationInstruction mappedInstruction = new FixedValueInstruction("mapped");
        when(instructionMapper.fromEntity(instructionEntity)).thenReturn(mappedInstruction);
        when(positionMapper.fromEntity(positionEntity)).thenReturn(mappedPosition);

        CheckSessionStorageAction mappedAction = mapper.fromEntity(actionEntity, detailsEntity);
        assertEquals(mappedPosition, mappedAction.getPosition());
    }

}

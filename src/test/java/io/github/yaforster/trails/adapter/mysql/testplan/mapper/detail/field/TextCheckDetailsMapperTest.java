package io.github.yaforster.trails.adapter.mysql.testplan.mapper.detail.field;

import io.github.yaforster.trails.adapter.mysql.testplan.entity.ActionEntity;
import io.github.yaforster.trails.adapter.mysql.testplan.entity.PositionEntity;
import io.github.yaforster.trails.adapter.mysql.testplan.entity.instruction.ValueComputationInstructionEntity;
import io.github.yaforster.trails.adapter.mysql.testplan.entity.details.TextCheckDetailsEntity;
import io.github.yaforster.trails.adapter.mysql.testplan.mapper.PositionEntityMapper;
import io.github.yaforster.trails.adapter.mysql.testplan.mapper.ValueComputationInstructionEntityMapper;
import io.github.yaforster.trails.app.services.ElementDatabaseService;
import io.github.yaforster.trails.core.test.Position;
import io.github.yaforster.trails.core.test.action.browser.*;
import io.github.yaforster.trails.core.test.action.download.*;
import io.github.yaforster.trails.core.test.action.element.*;
import io.github.yaforster.trails.core.test.action.browser.storage.*;
import io.github.yaforster.trails.core.test.action.value.*;
import io.github.yaforster.trails.core.test.action.browser.viewport.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

class TextCheckDetailsMapperTest {

    @Test
    @DisplayName("Text Check stored details preserves element id")
    void toEntity_mapsElementID() {
        ElementDatabaseService elementDatabaseService = Mockito.mock(ElementDatabaseService.class);
        ValueComputationInstructionEntityMapper instructionMapper = Mockito.mock(
                ValueComputationInstructionEntityMapper.class);
        PositionEntityMapper positionMapper = Mockito.mock(PositionEntityMapper.class);
        TextCheckDetailsMapper mapper = new TextCheckDetailsMapper(elementDatabaseService, instructionMapper,
                positionMapper);

        TextCheckAction action = Mockito.mock(TextCheckAction.class);
        Locator locatorForEntity = new Locator(LocatorType.CSS, ".txt");
        ValueComputationInstruction instruction = new FixedValueInstruction("needle");
        ValueComputationInstructionEntity instructionEntity = Mockito.mock(ValueComputationInstructionEntity.class);
        when(action.getLocatorForElementToActOn()).thenReturn(locatorForEntity);
        when(action.getComputationInstruction()).thenReturn(instruction);
        when(elementDatabaseService.getElementIDByLocator(
                new ElementDatabaseService.ElementLocator(1L, 2L, ".txt"))).thenReturn(33L);
        when(instructionMapper.toEntity(instruction)).thenReturn(instructionEntity);

        TextCheckDetailsEntity detailsEntity = mapper.toEntity(action, 1L, 2L);
        assertEquals(33L, detailsEntity.getElementID());
    }

    @Test
    @DisplayName("Text Check stored details preserves value computation")
    void toEntity_mapsValueComputation() {
        ElementDatabaseService elementDatabaseService = Mockito.mock(ElementDatabaseService.class);
        ValueComputationInstructionEntityMapper instructionMapper = Mockito.mock(
                ValueComputationInstructionEntityMapper.class);
        PositionEntityMapper positionMapper = Mockito.mock(PositionEntityMapper.class);
        TextCheckDetailsMapper mapper = new TextCheckDetailsMapper(elementDatabaseService, instructionMapper,
                positionMapper);

        TextCheckAction action = Mockito.mock(TextCheckAction.class);
        Locator locatorForEntity = new Locator(LocatorType.CSS, ".txt");
        ValueComputationInstruction instruction = new FixedValueInstruction("needle");
        ValueComputationInstructionEntity instructionEntity = Mockito.mock(ValueComputationInstructionEntity.class);
        when(action.getLocatorForElementToActOn()).thenReturn(locatorForEntity);
        when(action.getComputationInstruction()).thenReturn(instruction);
        when(elementDatabaseService.getElementIDByLocator(
                new ElementDatabaseService.ElementLocator(1L, 2L, ".txt"))).thenReturn(33L);
        when(instructionMapper.toEntity(instruction)).thenReturn(instructionEntity);

        TextCheckDetailsEntity detailsEntity = mapper.toEntity(action, 1L, 2L);
        assertEquals(instructionEntity, detailsEntity.getValueComputation());
    }

    @Test
    @DisplayName("Text Check domain action preserves action id")
    void fromEntity_mapsActionID() {
        ElementDatabaseService elementDatabaseService = Mockito.mock(ElementDatabaseService.class);
        ValueComputationInstructionEntityMapper instructionMapper = Mockito.mock(
                ValueComputationInstructionEntityMapper.class);
        PositionEntityMapper positionMapper = Mockito.mock(PositionEntityMapper.class);
        TextCheckDetailsMapper mapper = new TextCheckDetailsMapper(elementDatabaseService, instructionMapper,
                positionMapper);

        TextCheckAction action = Mockito.mock(TextCheckAction.class);
        Locator locatorForEntity = new Locator(LocatorType.CSS, ".txt");
        ValueComputationInstruction instruction = new FixedValueInstruction("needle");
        ValueComputationInstructionEntity instructionEntity = Mockito.mock(ValueComputationInstructionEntity.class);
        when(action.getLocatorForElementToActOn()).thenReturn(locatorForEntity);
        when(action.getComputationInstruction()).thenReturn(instruction);
        when(elementDatabaseService.getElementIDByLocator(
                new ElementDatabaseService.ElementLocator(1L, 2L, ".txt"))).thenReturn(33L);
        when(instructionMapper.toEntity(instruction)).thenReturn(instructionEntity);

        TextCheckDetailsEntity detailsEntity = mapper.toEntity(action, 1L, 2L);

        ActionEntity actionEntity = new ActionEntity().setId(10L)
                                                      .setLabel("action")
                                                      .setNextActions(List.of(2L, 3L))
                                                      .setId(13L)
                                                      .setLabel("text");
        PositionEntity positionEntity = new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                                                            .setYCoordinatePixels(BigDecimal.TEN);
        actionEntity.setPosition(positionEntity);
        Locator locatorFromEntity = new Locator(LocatorType.XPATH, "//p");
        Position mappedPosition = new Position(BigDecimal.ONE, BigDecimal.TEN);
        ValueComputationInstruction mappedInstruction = new FixedValueInstruction("mapped");
        when(elementDatabaseService.getElementLocator(detailsEntity.getElementID())).thenReturn(locatorFromEntity);
        when(instructionMapper.fromEntity(instructionEntity)).thenReturn(mappedInstruction);
        when(positionMapper.fromEntity(positionEntity)).thenReturn(mappedPosition);

        TextCheckAction mappedAction = mapper.fromEntity(actionEntity, detailsEntity);
        assertEquals(actionEntity.getId(), mappedAction.getActionID());
    }

    @Test
    @DisplayName("Text Check domain action preserves label")
    void fromEntity_mapsLabel() {
        ElementDatabaseService elementDatabaseService = Mockito.mock(ElementDatabaseService.class);
        ValueComputationInstructionEntityMapper instructionMapper = Mockito.mock(
                ValueComputationInstructionEntityMapper.class);
        PositionEntityMapper positionMapper = Mockito.mock(PositionEntityMapper.class);
        TextCheckDetailsMapper mapper = new TextCheckDetailsMapper(elementDatabaseService, instructionMapper,
                positionMapper);

        TextCheckAction action = Mockito.mock(TextCheckAction.class);
        Locator locatorForEntity = new Locator(LocatorType.CSS, ".txt");
        ValueComputationInstruction instruction = new FixedValueInstruction("needle");
        ValueComputationInstructionEntity instructionEntity = Mockito.mock(ValueComputationInstructionEntity.class);
        when(action.getLocatorForElementToActOn()).thenReturn(locatorForEntity);
        when(action.getComputationInstruction()).thenReturn(instruction);
        when(elementDatabaseService.getElementIDByLocator(
                new ElementDatabaseService.ElementLocator(1L, 2L, ".txt"))).thenReturn(33L);
        when(instructionMapper.toEntity(instruction)).thenReturn(instructionEntity);

        TextCheckDetailsEntity detailsEntity = mapper.toEntity(action, 1L, 2L);

        ActionEntity actionEntity = new ActionEntity().setId(10L)
                                                      .setLabel("action")
                                                      .setNextActions(List.of(2L, 3L))
                                                      .setId(13L)
                                                      .setLabel("text");
        PositionEntity positionEntity = new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                                                            .setYCoordinatePixels(BigDecimal.TEN);
        actionEntity.setPosition(positionEntity);
        Locator locatorFromEntity = new Locator(LocatorType.XPATH, "//p");
        Position mappedPosition = new Position(BigDecimal.ONE, BigDecimal.TEN);
        ValueComputationInstruction mappedInstruction = new FixedValueInstruction("mapped");
        when(elementDatabaseService.getElementLocator(detailsEntity.getElementID())).thenReturn(locatorFromEntity);
        when(instructionMapper.fromEntity(instructionEntity)).thenReturn(mappedInstruction);
        when(positionMapper.fromEntity(positionEntity)).thenReturn(mappedPosition);

        TextCheckAction mappedAction = mapper.fromEntity(actionEntity, detailsEntity);
        assertEquals(actionEntity.getLabel(), mappedAction.getLabel());
    }

    @Test
    @DisplayName("Text Check domain action preserves next actions")
    void fromEntity_mapsNextActions() {
        ElementDatabaseService elementDatabaseService = Mockito.mock(ElementDatabaseService.class);
        ValueComputationInstructionEntityMapper instructionMapper = Mockito.mock(
                ValueComputationInstructionEntityMapper.class);
        PositionEntityMapper positionMapper = Mockito.mock(PositionEntityMapper.class);
        TextCheckDetailsMapper mapper = new TextCheckDetailsMapper(elementDatabaseService, instructionMapper,
                positionMapper);

        TextCheckAction action = Mockito.mock(TextCheckAction.class);
        Locator locatorForEntity = new Locator(LocatorType.CSS, ".txt");
        ValueComputationInstruction instruction = new FixedValueInstruction("needle");
        ValueComputationInstructionEntity instructionEntity = Mockito.mock(ValueComputationInstructionEntity.class);
        when(action.getLocatorForElementToActOn()).thenReturn(locatorForEntity);
        when(action.getComputationInstruction()).thenReturn(instruction);
        when(elementDatabaseService.getElementIDByLocator(
                new ElementDatabaseService.ElementLocator(1L, 2L, ".txt"))).thenReturn(33L);
        when(instructionMapper.toEntity(instruction)).thenReturn(instructionEntity);

        TextCheckDetailsEntity detailsEntity = mapper.toEntity(action, 1L, 2L);

        ActionEntity actionEntity = new ActionEntity().setId(10L)
                                                      .setLabel("action")
                                                      .setNextActions(List.of(2L, 3L))
                                                      .setId(13L)
                                                      .setLabel("text");
        PositionEntity positionEntity = new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                                                            .setYCoordinatePixels(BigDecimal.TEN);
        actionEntity.setPosition(positionEntity);
        Locator locatorFromEntity = new Locator(LocatorType.XPATH, "//p");
        Position mappedPosition = new Position(BigDecimal.ONE, BigDecimal.TEN);
        ValueComputationInstruction mappedInstruction = new FixedValueInstruction("mapped");
        when(elementDatabaseService.getElementLocator(detailsEntity.getElementID())).thenReturn(locatorFromEntity);
        when(instructionMapper.fromEntity(instructionEntity)).thenReturn(mappedInstruction);
        when(positionMapper.fromEntity(positionEntity)).thenReturn(mappedPosition);

        TextCheckAction mappedAction = mapper.fromEntity(actionEntity, detailsEntity);
        assertEquals(actionEntity.getNextActions(), mappedAction.getNextActions());
    }

    @Test
    @DisplayName("Text Check domain action preserves locator for element to act on")
    void fromEntity_mapsLocatorForElementToActOn() {
        ElementDatabaseService elementDatabaseService = Mockito.mock(ElementDatabaseService.class);
        ValueComputationInstructionEntityMapper instructionMapper = Mockito.mock(
                ValueComputationInstructionEntityMapper.class);
        PositionEntityMapper positionMapper = Mockito.mock(PositionEntityMapper.class);
        TextCheckDetailsMapper mapper = new TextCheckDetailsMapper(elementDatabaseService, instructionMapper,
                positionMapper);

        TextCheckAction action = Mockito.mock(TextCheckAction.class);
        Locator locatorForEntity = new Locator(LocatorType.CSS, ".txt");
        ValueComputationInstruction instruction = new FixedValueInstruction("needle");
        ValueComputationInstructionEntity instructionEntity = Mockito.mock(ValueComputationInstructionEntity.class);
        when(action.getLocatorForElementToActOn()).thenReturn(locatorForEntity);
        when(action.getComputationInstruction()).thenReturn(instruction);
        when(elementDatabaseService.getElementIDByLocator(
                new ElementDatabaseService.ElementLocator(1L, 2L, ".txt"))).thenReturn(33L);
        when(instructionMapper.toEntity(instruction)).thenReturn(instructionEntity);

        TextCheckDetailsEntity detailsEntity = mapper.toEntity(action, 1L, 2L);

        ActionEntity actionEntity = new ActionEntity().setId(10L)
                                                      .setLabel("action")
                                                      .setNextActions(List.of(2L, 3L))
                                                      .setId(13L)
                                                      .setLabel("text");
        PositionEntity positionEntity = new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                                                            .setYCoordinatePixels(BigDecimal.TEN);
        actionEntity.setPosition(positionEntity);
        Locator locatorFromEntity = new Locator(LocatorType.XPATH, "//p");
        Position mappedPosition = new Position(BigDecimal.ONE, BigDecimal.TEN);
        ValueComputationInstruction mappedInstruction = new FixedValueInstruction("mapped");
        when(elementDatabaseService.getElementLocator(detailsEntity.getElementID())).thenReturn(locatorFromEntity);
        when(instructionMapper.fromEntity(instructionEntity)).thenReturn(mappedInstruction);
        when(positionMapper.fromEntity(positionEntity)).thenReturn(mappedPosition);

        TextCheckAction mappedAction = mapper.fromEntity(actionEntity, detailsEntity);
        assertEquals(locatorFromEntity, mappedAction.getLocatorForElementToActOn());
    }

    @Test
    @DisplayName("Text Check domain action preserves computation instruction")
    void fromEntity_mapsComputationInstruction() {
        ElementDatabaseService elementDatabaseService = Mockito.mock(ElementDatabaseService.class);
        ValueComputationInstructionEntityMapper instructionMapper = Mockito.mock(
                ValueComputationInstructionEntityMapper.class);
        PositionEntityMapper positionMapper = Mockito.mock(PositionEntityMapper.class);
        TextCheckDetailsMapper mapper = new TextCheckDetailsMapper(elementDatabaseService, instructionMapper,
                positionMapper);

        TextCheckAction action = Mockito.mock(TextCheckAction.class);
        Locator locatorForEntity = new Locator(LocatorType.CSS, ".txt");
        ValueComputationInstruction instruction = new FixedValueInstruction("needle");
        ValueComputationInstructionEntity instructionEntity = Mockito.mock(ValueComputationInstructionEntity.class);
        when(action.getLocatorForElementToActOn()).thenReturn(locatorForEntity);
        when(action.getComputationInstruction()).thenReturn(instruction);
        when(elementDatabaseService.getElementIDByLocator(
                new ElementDatabaseService.ElementLocator(1L, 2L, ".txt"))).thenReturn(33L);
        when(instructionMapper.toEntity(instruction)).thenReturn(instructionEntity);

        TextCheckDetailsEntity detailsEntity = mapper.toEntity(action, 1L, 2L);

        ActionEntity actionEntity = new ActionEntity().setId(10L)
                                                      .setLabel("action")
                                                      .setNextActions(List.of(2L, 3L))
                                                      .setId(13L)
                                                      .setLabel("text");
        PositionEntity positionEntity = new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                                                            .setYCoordinatePixels(BigDecimal.TEN);
        actionEntity.setPosition(positionEntity);
        Locator locatorFromEntity = new Locator(LocatorType.XPATH, "//p");
        Position mappedPosition = new Position(BigDecimal.ONE, BigDecimal.TEN);
        ValueComputationInstruction mappedInstruction = new FixedValueInstruction("mapped");
        when(elementDatabaseService.getElementLocator(detailsEntity.getElementID())).thenReturn(locatorFromEntity);
        when(instructionMapper.fromEntity(instructionEntity)).thenReturn(mappedInstruction);
        when(positionMapper.fromEntity(positionEntity)).thenReturn(mappedPosition);

        TextCheckAction mappedAction = mapper.fromEntity(actionEntity, detailsEntity);
        assertEquals(mappedInstruction, mappedAction.getComputationInstruction());
    }

    @Test
    @DisplayName("Text Check domain action preserves position")
    void fromEntity_mapsPosition() {
        ElementDatabaseService elementDatabaseService = Mockito.mock(ElementDatabaseService.class);
        ValueComputationInstructionEntityMapper instructionMapper = Mockito.mock(
                ValueComputationInstructionEntityMapper.class);
        PositionEntityMapper positionMapper = Mockito.mock(PositionEntityMapper.class);
        TextCheckDetailsMapper mapper = new TextCheckDetailsMapper(elementDatabaseService, instructionMapper,
                positionMapper);

        TextCheckAction action = Mockito.mock(TextCheckAction.class);
        Locator locatorForEntity = new Locator(LocatorType.CSS, ".txt");
        ValueComputationInstruction instruction = new FixedValueInstruction("needle");
        ValueComputationInstructionEntity instructionEntity = Mockito.mock(ValueComputationInstructionEntity.class);
        when(action.getLocatorForElementToActOn()).thenReturn(locatorForEntity);
        when(action.getComputationInstruction()).thenReturn(instruction);
        when(elementDatabaseService.getElementIDByLocator(
                new ElementDatabaseService.ElementLocator(1L, 2L, ".txt"))).thenReturn(33L);
        when(instructionMapper.toEntity(instruction)).thenReturn(instructionEntity);

        TextCheckDetailsEntity detailsEntity = mapper.toEntity(action, 1L, 2L);

        ActionEntity actionEntity = new ActionEntity().setId(10L)
                                                      .setLabel("action")
                                                      .setNextActions(List.of(2L, 3L))
                                                      .setId(13L)
                                                      .setLabel("text");
        PositionEntity positionEntity = new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                                                            .setYCoordinatePixels(BigDecimal.TEN);
        actionEntity.setPosition(positionEntity);
        Locator locatorFromEntity = new Locator(LocatorType.XPATH, "//p");
        Position mappedPosition = new Position(BigDecimal.ONE, BigDecimal.TEN);
        ValueComputationInstruction mappedInstruction = new FixedValueInstruction("mapped");
        when(elementDatabaseService.getElementLocator(detailsEntity.getElementID())).thenReturn(locatorFromEntity);
        when(instructionMapper.fromEntity(instructionEntity)).thenReturn(mappedInstruction);
        when(positionMapper.fromEntity(positionEntity)).thenReturn(mappedPosition);

        TextCheckAction mappedAction = mapper.fromEntity(actionEntity, detailsEntity);
        assertEquals(mappedPosition, mappedAction.getPosition());
    }

}

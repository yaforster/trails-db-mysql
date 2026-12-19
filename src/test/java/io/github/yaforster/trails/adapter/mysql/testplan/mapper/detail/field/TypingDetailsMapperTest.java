package io.github.yaforster.trails.adapter.mysql.testplan.mapper.detail.field;

import io.github.yaforster.trails.adapter.mysql.testplan.entity.ActionEntity;
import io.github.yaforster.trails.adapter.mysql.testplan.entity.PositionEntity;
import io.github.yaforster.trails.adapter.mysql.testplan.entity.instruction.ValueComputationInstructionEntity;
import io.github.yaforster.trails.adapter.mysql.testplan.entity.details.TypingDetailsEntity;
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

class TypingDetailsMapperTest {

    @Test
    @DisplayName("Typing stored details preserves element id")
    void toEntity_mapsElementID() {
        ElementDatabaseService elementDatabaseService = Mockito.mock(ElementDatabaseService.class);
        ValueComputationInstructionEntityMapper instructionMapper = Mockito.mock(
                ValueComputationInstructionEntityMapper.class);
        PositionEntityMapper positionMapper = Mockito.mock(PositionEntityMapper.class);
        TypingDetailsMapper mapper = new TypingDetailsMapper(elementDatabaseService, instructionMapper, positionMapper);

        TypingAction action = Mockito.mock(TypingAction.class);
        Locator locatorForEntity = new Locator(LocatorType.CSS, "#input");
        ValueComputationInstruction instruction = new FixedValueInstruction("value");
        ValueComputationInstructionEntity instructionEntity = Mockito.mock(ValueComputationInstructionEntity.class);
        when(action.getLocatorForElementToActOn()).thenReturn(locatorForEntity);
        when(action.getComputationInstruction()).thenReturn(instruction);
        when(action.isClearBeforeTyping()).thenReturn(true);
        when(action.getDelayAfterClearMillis()).thenReturn(125L);
        when(elementDatabaseService.getElementIDByLocator(
                new ElementDatabaseService.ElementLocator(1L, 2L, "#input"))).thenReturn(22L);
        when(instructionMapper.toEntity(instruction)).thenReturn(instructionEntity);

        TypingDetailsEntity detailsEntity = mapper.toEntity(action, 1L, 2L);
        assertEquals(22L, detailsEntity.getElementID());
    }

    @Test
    @DisplayName("Typing stored details preserves clear before typing")
    void toEntity_mapsClearBeforeTyping() {
        ElementDatabaseService elementDatabaseService = Mockito.mock(ElementDatabaseService.class);
        ValueComputationInstructionEntityMapper instructionMapper = Mockito.mock(
                ValueComputationInstructionEntityMapper.class);
        PositionEntityMapper positionMapper = Mockito.mock(PositionEntityMapper.class);
        TypingDetailsMapper mapper = new TypingDetailsMapper(elementDatabaseService, instructionMapper, positionMapper);

        TypingAction action = Mockito.mock(TypingAction.class);
        Locator locatorForEntity = new Locator(LocatorType.CSS, "#input");
        ValueComputationInstruction instruction = new FixedValueInstruction("value");
        ValueComputationInstructionEntity instructionEntity = Mockito.mock(ValueComputationInstructionEntity.class);
        when(action.getLocatorForElementToActOn()).thenReturn(locatorForEntity);
        when(action.getComputationInstruction()).thenReturn(instruction);
        when(action.isClearBeforeTyping()).thenReturn(true);
        when(action.getDelayAfterClearMillis()).thenReturn(125L);
        when(elementDatabaseService.getElementIDByLocator(
                new ElementDatabaseService.ElementLocator(1L, 2L, "#input"))).thenReturn(22L);
        when(instructionMapper.toEntity(instruction)).thenReturn(instructionEntity);

        TypingDetailsEntity detailsEntity = mapper.toEntity(action, 1L, 2L);
        assertEquals(true, detailsEntity.isClearBeforeTyping());
    }

    @Test
    @DisplayName("Typing stored details preserves delay after clear millis")
    void toEntity_mapsDelayAfterClearMillis() {
        ElementDatabaseService elementDatabaseService = Mockito.mock(ElementDatabaseService.class);
        ValueComputationInstructionEntityMapper instructionMapper = Mockito.mock(
                ValueComputationInstructionEntityMapper.class);
        PositionEntityMapper positionMapper = Mockito.mock(PositionEntityMapper.class);
        TypingDetailsMapper mapper = new TypingDetailsMapper(elementDatabaseService, instructionMapper, positionMapper);

        TypingAction action = Mockito.mock(TypingAction.class);
        Locator locatorForEntity = new Locator(LocatorType.CSS, "#input");
        ValueComputationInstruction instruction = new FixedValueInstruction("value");
        ValueComputationInstructionEntity instructionEntity = Mockito.mock(ValueComputationInstructionEntity.class);
        when(action.getLocatorForElementToActOn()).thenReturn(locatorForEntity);
        when(action.getComputationInstruction()).thenReturn(instruction);
        when(action.isClearBeforeTyping()).thenReturn(true);
        when(action.getDelayAfterClearMillis()).thenReturn(125L);
        when(elementDatabaseService.getElementIDByLocator(
                new ElementDatabaseService.ElementLocator(1L, 2L, "#input"))).thenReturn(22L);
        when(instructionMapper.toEntity(instruction)).thenReturn(instructionEntity);

        TypingDetailsEntity detailsEntity = mapper.toEntity(action, 1L, 2L);
        assertEquals(125L, detailsEntity.getDelayAfterClearMillis());
    }

    @Test
    @DisplayName("Typing stored details preserves value computation")
    void toEntity_mapsValueComputation() {
        ElementDatabaseService elementDatabaseService = Mockito.mock(ElementDatabaseService.class);
        ValueComputationInstructionEntityMapper instructionMapper = Mockito.mock(
                ValueComputationInstructionEntityMapper.class);
        PositionEntityMapper positionMapper = Mockito.mock(PositionEntityMapper.class);
        TypingDetailsMapper mapper = new TypingDetailsMapper(elementDatabaseService, instructionMapper, positionMapper);

        TypingAction action = Mockito.mock(TypingAction.class);
        Locator locatorForEntity = new Locator(LocatorType.CSS, "#input");
        ValueComputationInstruction instruction = new FixedValueInstruction("value");
        ValueComputationInstructionEntity instructionEntity = Mockito.mock(ValueComputationInstructionEntity.class);
        when(action.getLocatorForElementToActOn()).thenReturn(locatorForEntity);
        when(action.getComputationInstruction()).thenReturn(instruction);
        when(action.isClearBeforeTyping()).thenReturn(true);
        when(action.getDelayAfterClearMillis()).thenReturn(125L);
        when(elementDatabaseService.getElementIDByLocator(
                new ElementDatabaseService.ElementLocator(1L, 2L, "#input"))).thenReturn(22L);
        when(instructionMapper.toEntity(instruction)).thenReturn(instructionEntity);

        TypingDetailsEntity detailsEntity = mapper.toEntity(action, 1L, 2L);
        assertEquals(instructionEntity, detailsEntity.getValueComputation());
    }

    @Test
    @DisplayName("Typing domain action preserves action id")
    void fromEntity_mapsActionID() {
        ElementDatabaseService elementDatabaseService = Mockito.mock(ElementDatabaseService.class);
        ValueComputationInstructionEntityMapper instructionMapper = Mockito.mock(
                ValueComputationInstructionEntityMapper.class);
        PositionEntityMapper positionMapper = Mockito.mock(PositionEntityMapper.class);
        TypingDetailsMapper mapper = new TypingDetailsMapper(elementDatabaseService, instructionMapper, positionMapper);

        TypingAction action = Mockito.mock(TypingAction.class);
        Locator locatorForEntity = new Locator(LocatorType.CSS, "#input");
        ValueComputationInstruction instruction = new FixedValueInstruction("value");
        ValueComputationInstructionEntity instructionEntity = Mockito.mock(ValueComputationInstructionEntity.class);
        when(action.getLocatorForElementToActOn()).thenReturn(locatorForEntity);
        when(action.getComputationInstruction()).thenReturn(instruction);
        when(action.isClearBeforeTyping()).thenReturn(true);
        when(action.getDelayAfterClearMillis()).thenReturn(125L);
        when(elementDatabaseService.getElementIDByLocator(
                new ElementDatabaseService.ElementLocator(1L, 2L, "#input"))).thenReturn(22L);
        when(instructionMapper.toEntity(instruction)).thenReturn(instructionEntity);

        TypingDetailsEntity detailsEntity = mapper.toEntity(action, 1L, 2L);

        ActionEntity actionEntity = new ActionEntity().setId(10L)
                                                      .setLabel("action")
                                                      .setNextActions(List.of(2L, 3L))
                                                      .setId(14L)
                                                      .setLabel("type");
        PositionEntity positionEntity = new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                                                            .setYCoordinatePixels(BigDecimal.TEN);
        actionEntity.setPosition(positionEntity);
        Locator locatorFromEntity = new Locator(LocatorType.XPATH, "//input");
        Position mappedPosition = new Position(BigDecimal.ONE, BigDecimal.TEN);
        ValueComputationInstruction mappedInstruction = new FixedValueInstruction("mapped");
        when(elementDatabaseService.getElementLocator(detailsEntity.getElementID())).thenReturn(locatorFromEntity);
        when(instructionMapper.fromEntity(instructionEntity)).thenReturn(mappedInstruction);
        when(positionMapper.fromEntity(positionEntity)).thenReturn(mappedPosition);

        TypingAction mappedAction = mapper.fromEntity(actionEntity, detailsEntity);
        assertEquals(actionEntity.getId(), mappedAction.getActionID());
    }

    @Test
    @DisplayName("Typing domain action preserves label")
    void fromEntity_mapsLabel() {
        ElementDatabaseService elementDatabaseService = Mockito.mock(ElementDatabaseService.class);
        ValueComputationInstructionEntityMapper instructionMapper = Mockito.mock(
                ValueComputationInstructionEntityMapper.class);
        PositionEntityMapper positionMapper = Mockito.mock(PositionEntityMapper.class);
        TypingDetailsMapper mapper = new TypingDetailsMapper(elementDatabaseService, instructionMapper, positionMapper);

        TypingAction action = Mockito.mock(TypingAction.class);
        Locator locatorForEntity = new Locator(LocatorType.CSS, "#input");
        ValueComputationInstruction instruction = new FixedValueInstruction("value");
        ValueComputationInstructionEntity instructionEntity = Mockito.mock(ValueComputationInstructionEntity.class);
        when(action.getLocatorForElementToActOn()).thenReturn(locatorForEntity);
        when(action.getComputationInstruction()).thenReturn(instruction);
        when(action.isClearBeforeTyping()).thenReturn(true);
        when(action.getDelayAfterClearMillis()).thenReturn(125L);
        when(elementDatabaseService.getElementIDByLocator(
                new ElementDatabaseService.ElementLocator(1L, 2L, "#input"))).thenReturn(22L);
        when(instructionMapper.toEntity(instruction)).thenReturn(instructionEntity);

        TypingDetailsEntity detailsEntity = mapper.toEntity(action, 1L, 2L);

        ActionEntity actionEntity = new ActionEntity().setId(10L)
                                                      .setLabel("action")
                                                      .setNextActions(List.of(2L, 3L))
                                                      .setId(14L)
                                                      .setLabel("type");
        PositionEntity positionEntity = new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                                                            .setYCoordinatePixels(BigDecimal.TEN);
        actionEntity.setPosition(positionEntity);
        Locator locatorFromEntity = new Locator(LocatorType.XPATH, "//input");
        Position mappedPosition = new Position(BigDecimal.ONE, BigDecimal.TEN);
        ValueComputationInstruction mappedInstruction = new FixedValueInstruction("mapped");
        when(elementDatabaseService.getElementLocator(detailsEntity.getElementID())).thenReturn(locatorFromEntity);
        when(instructionMapper.fromEntity(instructionEntity)).thenReturn(mappedInstruction);
        when(positionMapper.fromEntity(positionEntity)).thenReturn(mappedPosition);

        TypingAction mappedAction = mapper.fromEntity(actionEntity, detailsEntity);
        assertEquals(actionEntity.getLabel(), mappedAction.getLabel());
    }

    @Test
    @DisplayName("Typing domain action preserves next actions")
    void fromEntity_mapsNextActions() {
        ElementDatabaseService elementDatabaseService = Mockito.mock(ElementDatabaseService.class);
        ValueComputationInstructionEntityMapper instructionMapper = Mockito.mock(
                ValueComputationInstructionEntityMapper.class);
        PositionEntityMapper positionMapper = Mockito.mock(PositionEntityMapper.class);
        TypingDetailsMapper mapper = new TypingDetailsMapper(elementDatabaseService, instructionMapper, positionMapper);

        TypingAction action = Mockito.mock(TypingAction.class);
        Locator locatorForEntity = new Locator(LocatorType.CSS, "#input");
        ValueComputationInstruction instruction = new FixedValueInstruction("value");
        ValueComputationInstructionEntity instructionEntity = Mockito.mock(ValueComputationInstructionEntity.class);
        when(action.getLocatorForElementToActOn()).thenReturn(locatorForEntity);
        when(action.getComputationInstruction()).thenReturn(instruction);
        when(action.isClearBeforeTyping()).thenReturn(true);
        when(action.getDelayAfterClearMillis()).thenReturn(125L);
        when(elementDatabaseService.getElementIDByLocator(
                new ElementDatabaseService.ElementLocator(1L, 2L, "#input"))).thenReturn(22L);
        when(instructionMapper.toEntity(instruction)).thenReturn(instructionEntity);

        TypingDetailsEntity detailsEntity = mapper.toEntity(action, 1L, 2L);

        ActionEntity actionEntity = new ActionEntity().setId(10L)
                                                      .setLabel("action")
                                                      .setNextActions(List.of(2L, 3L))
                                                      .setId(14L)
                                                      .setLabel("type");
        PositionEntity positionEntity = new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                                                            .setYCoordinatePixels(BigDecimal.TEN);
        actionEntity.setPosition(positionEntity);
        Locator locatorFromEntity = new Locator(LocatorType.XPATH, "//input");
        Position mappedPosition = new Position(BigDecimal.ONE, BigDecimal.TEN);
        ValueComputationInstruction mappedInstruction = new FixedValueInstruction("mapped");
        when(elementDatabaseService.getElementLocator(detailsEntity.getElementID())).thenReturn(locatorFromEntity);
        when(instructionMapper.fromEntity(instructionEntity)).thenReturn(mappedInstruction);
        when(positionMapper.fromEntity(positionEntity)).thenReturn(mappedPosition);

        TypingAction mappedAction = mapper.fromEntity(actionEntity, detailsEntity);
        assertEquals(actionEntity.getNextActions(), mappedAction.getNextActions());
    }

    @Test
    @DisplayName("Typing domain action preserves locator for element to act on")
    void fromEntity_mapsLocatorForElementToActOn() {
        ElementDatabaseService elementDatabaseService = Mockito.mock(ElementDatabaseService.class);
        ValueComputationInstructionEntityMapper instructionMapper = Mockito.mock(
                ValueComputationInstructionEntityMapper.class);
        PositionEntityMapper positionMapper = Mockito.mock(PositionEntityMapper.class);
        TypingDetailsMapper mapper = new TypingDetailsMapper(elementDatabaseService, instructionMapper, positionMapper);

        TypingAction action = Mockito.mock(TypingAction.class);
        Locator locatorForEntity = new Locator(LocatorType.CSS, "#input");
        ValueComputationInstruction instruction = new FixedValueInstruction("value");
        ValueComputationInstructionEntity instructionEntity = Mockito.mock(ValueComputationInstructionEntity.class);
        when(action.getLocatorForElementToActOn()).thenReturn(locatorForEntity);
        when(action.getComputationInstruction()).thenReturn(instruction);
        when(action.isClearBeforeTyping()).thenReturn(true);
        when(action.getDelayAfterClearMillis()).thenReturn(125L);
        when(elementDatabaseService.getElementIDByLocator(
                new ElementDatabaseService.ElementLocator(1L, 2L, "#input"))).thenReturn(22L);
        when(instructionMapper.toEntity(instruction)).thenReturn(instructionEntity);

        TypingDetailsEntity detailsEntity = mapper.toEntity(action, 1L, 2L);

        ActionEntity actionEntity = new ActionEntity().setId(10L)
                                                      .setLabel("action")
                                                      .setNextActions(List.of(2L, 3L))
                                                      .setId(14L)
                                                      .setLabel("type");
        PositionEntity positionEntity = new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                                                            .setYCoordinatePixels(BigDecimal.TEN);
        actionEntity.setPosition(positionEntity);
        Locator locatorFromEntity = new Locator(LocatorType.XPATH, "//input");
        Position mappedPosition = new Position(BigDecimal.ONE, BigDecimal.TEN);
        ValueComputationInstruction mappedInstruction = new FixedValueInstruction("mapped");
        when(elementDatabaseService.getElementLocator(detailsEntity.getElementID())).thenReturn(locatorFromEntity);
        when(instructionMapper.fromEntity(instructionEntity)).thenReturn(mappedInstruction);
        when(positionMapper.fromEntity(positionEntity)).thenReturn(mappedPosition);

        TypingAction mappedAction = mapper.fromEntity(actionEntity, detailsEntity);
        assertEquals(locatorFromEntity, mappedAction.getLocatorForElementToActOn());
    }

    @Test
    @DisplayName("Typing domain action preserves clear before typing")
    void fromEntity_mapsClearBeforeTyping() {
        ElementDatabaseService elementDatabaseService = Mockito.mock(ElementDatabaseService.class);
        ValueComputationInstructionEntityMapper instructionMapper = Mockito.mock(
                ValueComputationInstructionEntityMapper.class);
        PositionEntityMapper positionMapper = Mockito.mock(PositionEntityMapper.class);
        TypingDetailsMapper mapper = new TypingDetailsMapper(elementDatabaseService, instructionMapper, positionMapper);

        TypingAction action = Mockito.mock(TypingAction.class);
        Locator locatorForEntity = new Locator(LocatorType.CSS, "#input");
        ValueComputationInstruction instruction = new FixedValueInstruction("value");
        ValueComputationInstructionEntity instructionEntity = Mockito.mock(ValueComputationInstructionEntity.class);
        when(action.getLocatorForElementToActOn()).thenReturn(locatorForEntity);
        when(action.getComputationInstruction()).thenReturn(instruction);
        when(action.isClearBeforeTyping()).thenReturn(true);
        when(action.getDelayAfterClearMillis()).thenReturn(125L);
        when(elementDatabaseService.getElementIDByLocator(
                new ElementDatabaseService.ElementLocator(1L, 2L, "#input"))).thenReturn(22L);
        when(instructionMapper.toEntity(instruction)).thenReturn(instructionEntity);

        TypingDetailsEntity detailsEntity = mapper.toEntity(action, 1L, 2L);

        ActionEntity actionEntity = new ActionEntity().setId(10L)
                                                      .setLabel("action")
                                                      .setNextActions(List.of(2L, 3L))
                                                      .setId(14L)
                                                      .setLabel("type");
        PositionEntity positionEntity = new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                                                            .setYCoordinatePixels(BigDecimal.TEN);
        actionEntity.setPosition(positionEntity);
        Locator locatorFromEntity = new Locator(LocatorType.XPATH, "//input");
        Position mappedPosition = new Position(BigDecimal.ONE, BigDecimal.TEN);
        ValueComputationInstruction mappedInstruction = new FixedValueInstruction("mapped");
        when(elementDatabaseService.getElementLocator(detailsEntity.getElementID())).thenReturn(locatorFromEntity);
        when(instructionMapper.fromEntity(instructionEntity)).thenReturn(mappedInstruction);
        when(positionMapper.fromEntity(positionEntity)).thenReturn(mappedPosition);

        TypingAction mappedAction = mapper.fromEntity(actionEntity, detailsEntity);
        assertEquals(detailsEntity.isClearBeforeTyping(), mappedAction.isClearBeforeTyping());
    }

    @Test
    @DisplayName("Typing domain action preserves delay after clear millis")
    void fromEntity_mapsDelayAfterClearMillis() {
        ElementDatabaseService elementDatabaseService = Mockito.mock(ElementDatabaseService.class);
        ValueComputationInstructionEntityMapper instructionMapper = Mockito.mock(
                ValueComputationInstructionEntityMapper.class);
        PositionEntityMapper positionMapper = Mockito.mock(PositionEntityMapper.class);
        TypingDetailsMapper mapper = new TypingDetailsMapper(elementDatabaseService, instructionMapper, positionMapper);

        TypingAction action = Mockito.mock(TypingAction.class);
        Locator locatorForEntity = new Locator(LocatorType.CSS, "#input");
        ValueComputationInstruction instruction = new FixedValueInstruction("value");
        ValueComputationInstructionEntity instructionEntity = Mockito.mock(ValueComputationInstructionEntity.class);
        when(action.getLocatorForElementToActOn()).thenReturn(locatorForEntity);
        when(action.getComputationInstruction()).thenReturn(instruction);
        when(action.isClearBeforeTyping()).thenReturn(true);
        when(action.getDelayAfterClearMillis()).thenReturn(125L);
        when(elementDatabaseService.getElementIDByLocator(
                new ElementDatabaseService.ElementLocator(1L, 2L, "#input"))).thenReturn(22L);
        when(instructionMapper.toEntity(instruction)).thenReturn(instructionEntity);

        TypingDetailsEntity detailsEntity = mapper.toEntity(action, 1L, 2L);

        ActionEntity actionEntity = new ActionEntity().setId(10L)
                                                      .setLabel("action")
                                                      .setNextActions(List.of(2L, 3L))
                                                      .setId(14L)
                                                      .setLabel("type");
        PositionEntity positionEntity = new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                                                            .setYCoordinatePixels(BigDecimal.TEN);
        actionEntity.setPosition(positionEntity);
        Locator locatorFromEntity = new Locator(LocatorType.XPATH, "//input");
        Position mappedPosition = new Position(BigDecimal.ONE, BigDecimal.TEN);
        ValueComputationInstruction mappedInstruction = new FixedValueInstruction("mapped");
        when(elementDatabaseService.getElementLocator(detailsEntity.getElementID())).thenReturn(locatorFromEntity);
        when(instructionMapper.fromEntity(instructionEntity)).thenReturn(mappedInstruction);
        when(positionMapper.fromEntity(positionEntity)).thenReturn(mappedPosition);

        TypingAction mappedAction = mapper.fromEntity(actionEntity, detailsEntity);
        assertEquals(detailsEntity.getDelayAfterClearMillis(), mappedAction.getDelayAfterClearMillis());
    }

    @Test
    @DisplayName("Typing domain action preserves computation instruction")
    void fromEntity_mapsComputationInstruction() {
        ElementDatabaseService elementDatabaseService = Mockito.mock(ElementDatabaseService.class);
        ValueComputationInstructionEntityMapper instructionMapper = Mockito.mock(
                ValueComputationInstructionEntityMapper.class);
        PositionEntityMapper positionMapper = Mockito.mock(PositionEntityMapper.class);
        TypingDetailsMapper mapper = new TypingDetailsMapper(elementDatabaseService, instructionMapper, positionMapper);

        TypingAction action = Mockito.mock(TypingAction.class);
        Locator locatorForEntity = new Locator(LocatorType.CSS, "#input");
        ValueComputationInstruction instruction = new FixedValueInstruction("value");
        ValueComputationInstructionEntity instructionEntity = Mockito.mock(ValueComputationInstructionEntity.class);
        when(action.getLocatorForElementToActOn()).thenReturn(locatorForEntity);
        when(action.getComputationInstruction()).thenReturn(instruction);
        when(action.isClearBeforeTyping()).thenReturn(true);
        when(action.getDelayAfterClearMillis()).thenReturn(125L);
        when(elementDatabaseService.getElementIDByLocator(
                new ElementDatabaseService.ElementLocator(1L, 2L, "#input"))).thenReturn(22L);
        when(instructionMapper.toEntity(instruction)).thenReturn(instructionEntity);

        TypingDetailsEntity detailsEntity = mapper.toEntity(action, 1L, 2L);

        ActionEntity actionEntity = new ActionEntity().setId(10L)
                                                      .setLabel("action")
                                                      .setNextActions(List.of(2L, 3L))
                                                      .setId(14L)
                                                      .setLabel("type");
        PositionEntity positionEntity = new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                                                            .setYCoordinatePixels(BigDecimal.TEN);
        actionEntity.setPosition(positionEntity);
        Locator locatorFromEntity = new Locator(LocatorType.XPATH, "//input");
        Position mappedPosition = new Position(BigDecimal.ONE, BigDecimal.TEN);
        ValueComputationInstruction mappedInstruction = new FixedValueInstruction("mapped");
        when(elementDatabaseService.getElementLocator(detailsEntity.getElementID())).thenReturn(locatorFromEntity);
        when(instructionMapper.fromEntity(instructionEntity)).thenReturn(mappedInstruction);
        when(positionMapper.fromEntity(positionEntity)).thenReturn(mappedPosition);

        TypingAction mappedAction = mapper.fromEntity(actionEntity, detailsEntity);
        assertEquals(mappedInstruction, mappedAction.getComputationInstruction());
    }

    @Test
    @DisplayName("Typing domain action preserves position")
    void fromEntity_mapsPosition() {
        ElementDatabaseService elementDatabaseService = Mockito.mock(ElementDatabaseService.class);
        ValueComputationInstructionEntityMapper instructionMapper = Mockito.mock(
                ValueComputationInstructionEntityMapper.class);
        PositionEntityMapper positionMapper = Mockito.mock(PositionEntityMapper.class);
        TypingDetailsMapper mapper = new TypingDetailsMapper(elementDatabaseService, instructionMapper, positionMapper);

        TypingAction action = Mockito.mock(TypingAction.class);
        Locator locatorForEntity = new Locator(LocatorType.CSS, "#input");
        ValueComputationInstruction instruction = new FixedValueInstruction("value");
        ValueComputationInstructionEntity instructionEntity = Mockito.mock(ValueComputationInstructionEntity.class);
        when(action.getLocatorForElementToActOn()).thenReturn(locatorForEntity);
        when(action.getComputationInstruction()).thenReturn(instruction);
        when(action.isClearBeforeTyping()).thenReturn(true);
        when(action.getDelayAfterClearMillis()).thenReturn(125L);
        when(elementDatabaseService.getElementIDByLocator(
                new ElementDatabaseService.ElementLocator(1L, 2L, "#input"))).thenReturn(22L);
        when(instructionMapper.toEntity(instruction)).thenReturn(instructionEntity);

        TypingDetailsEntity detailsEntity = mapper.toEntity(action, 1L, 2L);

        ActionEntity actionEntity = new ActionEntity().setId(10L)
                                                      .setLabel("action")
                                                      .setNextActions(List.of(2L, 3L))
                                                      .setId(14L)
                                                      .setLabel("type");
        PositionEntity positionEntity = new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                                                            .setYCoordinatePixels(BigDecimal.TEN);
        actionEntity.setPosition(positionEntity);
        Locator locatorFromEntity = new Locator(LocatorType.XPATH, "//input");
        Position mappedPosition = new Position(BigDecimal.ONE, BigDecimal.TEN);
        ValueComputationInstruction mappedInstruction = new FixedValueInstruction("mapped");
        when(elementDatabaseService.getElementLocator(detailsEntity.getElementID())).thenReturn(locatorFromEntity);
        when(instructionMapper.fromEntity(instructionEntity)).thenReturn(mappedInstruction);
        when(positionMapper.fromEntity(positionEntity)).thenReturn(mappedPosition);

        TypingAction mappedAction = mapper.fromEntity(actionEntity, detailsEntity);
        assertEquals(mappedPosition, mappedAction.getPosition());
    }

}

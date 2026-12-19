package io.github.yaforster.trails.adapter.mysql.testplan.mapper.detail.field;

import io.github.yaforster.trails.adapter.mysql.testplan.entity.ActionEntity;
import io.github.yaforster.trails.adapter.mysql.testplan.entity.PositionEntity;
import io.github.yaforster.trails.adapter.mysql.testplan.entity.instruction.ValueComputationInstructionEntity;
import io.github.yaforster.trails.adapter.mysql.testplan.entity.details.ElementValueCheckDetailsEntity;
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

class ElementValueCheckDetailsMapperTest {

    @Test
    @DisplayName("Element Value Check stored details preserves element id")
    void toEntity_mapsElementID() {
        ElementDatabaseService elementDatabaseService = Mockito.mock(ElementDatabaseService.class);
        ValueComputationInstructionEntityMapper instructionMapper = Mockito.mock(
                ValueComputationInstructionEntityMapper.class);
        PositionEntityMapper positionMapper = Mockito.mock(PositionEntityMapper.class);
        ElementValueCheckDetailsMapper mapper = new ElementValueCheckDetailsMapper(elementDatabaseService,
                instructionMapper, positionMapper);

        ElementValueCheckAction action = Mockito.mock(ElementValueCheckAction.class);
        Locator locatorForEntity = new Locator(LocatorType.CSS, ".button");
        ValueComputationInstruction instruction = new FixedValueInstruction("primary");
        ValueComputationInstructionEntity instructionEntity = Mockito.mock(ValueComputationInstructionEntity.class);
        when(action.getLocatorForElementToActOn()).thenReturn(locatorForEntity);
        when(action.getValueSource()).thenReturn(ElementValueSource.ATTRIBUTE);
        when(action.getValueName()).thenReturn("data-variant");
        when(action.getComputationInstruction()).thenReturn(instruction);
        when(elementDatabaseService.getElementIDByLocator(
                new ElementDatabaseService.ElementLocator(1L, 2L, ".button"))).thenReturn(33L);
        when(instructionMapper.toEntity(instruction)).thenReturn(instructionEntity);

        ElementValueCheckDetailsEntity detailsEntity = mapper.toEntity(action, 1L, 2L);
        assertEquals(33L, detailsEntity.getElementID());
    }

    @Test
    @DisplayName("Element Value Check stored details preserves value source")
    void toEntity_mapsValueSource() {
        ElementDatabaseService elementDatabaseService = Mockito.mock(ElementDatabaseService.class);
        ValueComputationInstructionEntityMapper instructionMapper = Mockito.mock(
                ValueComputationInstructionEntityMapper.class);
        PositionEntityMapper positionMapper = Mockito.mock(PositionEntityMapper.class);
        ElementValueCheckDetailsMapper mapper = new ElementValueCheckDetailsMapper(elementDatabaseService,
                instructionMapper, positionMapper);

        ElementValueCheckAction action = Mockito.mock(ElementValueCheckAction.class);
        Locator locatorForEntity = new Locator(LocatorType.CSS, ".button");
        ValueComputationInstruction instruction = new FixedValueInstruction("primary");
        ValueComputationInstructionEntity instructionEntity = Mockito.mock(ValueComputationInstructionEntity.class);
        when(action.getLocatorForElementToActOn()).thenReturn(locatorForEntity);
        when(action.getValueSource()).thenReturn(ElementValueSource.ATTRIBUTE);
        when(action.getValueName()).thenReturn("data-variant");
        when(action.getComputationInstruction()).thenReturn(instruction);
        when(elementDatabaseService.getElementIDByLocator(
                new ElementDatabaseService.ElementLocator(1L, 2L, ".button"))).thenReturn(33L);
        when(instructionMapper.toEntity(instruction)).thenReturn(instructionEntity);

        ElementValueCheckDetailsEntity detailsEntity = mapper.toEntity(action, 1L, 2L);
        assertEquals(ElementValueSource.ATTRIBUTE, detailsEntity.getValueSource());
    }

    @Test
    @DisplayName("Element Value Check stored details preserves value name")
    void toEntity_mapsValueName() {
        ElementDatabaseService elementDatabaseService = Mockito.mock(ElementDatabaseService.class);
        ValueComputationInstructionEntityMapper instructionMapper = Mockito.mock(
                ValueComputationInstructionEntityMapper.class);
        PositionEntityMapper positionMapper = Mockito.mock(PositionEntityMapper.class);
        ElementValueCheckDetailsMapper mapper = new ElementValueCheckDetailsMapper(elementDatabaseService,
                instructionMapper, positionMapper);

        ElementValueCheckAction action = Mockito.mock(ElementValueCheckAction.class);
        Locator locatorForEntity = new Locator(LocatorType.CSS, ".button");
        ValueComputationInstruction instruction = new FixedValueInstruction("primary");
        ValueComputationInstructionEntity instructionEntity = Mockito.mock(ValueComputationInstructionEntity.class);
        when(action.getLocatorForElementToActOn()).thenReturn(locatorForEntity);
        when(action.getValueSource()).thenReturn(ElementValueSource.ATTRIBUTE);
        when(action.getValueName()).thenReturn("data-variant");
        when(action.getComputationInstruction()).thenReturn(instruction);
        when(elementDatabaseService.getElementIDByLocator(
                new ElementDatabaseService.ElementLocator(1L, 2L, ".button"))).thenReturn(33L);
        when(instructionMapper.toEntity(instruction)).thenReturn(instructionEntity);

        ElementValueCheckDetailsEntity detailsEntity = mapper.toEntity(action, 1L, 2L);
        assertEquals("data-variant", detailsEntity.getValueName());
    }

    @Test
    @DisplayName("Element Value Check stored details preserves value computation")
    void toEntity_mapsValueComputation() {
        ElementDatabaseService elementDatabaseService = Mockito.mock(ElementDatabaseService.class);
        ValueComputationInstructionEntityMapper instructionMapper = Mockito.mock(
                ValueComputationInstructionEntityMapper.class);
        PositionEntityMapper positionMapper = Mockito.mock(PositionEntityMapper.class);
        ElementValueCheckDetailsMapper mapper = new ElementValueCheckDetailsMapper(elementDatabaseService,
                instructionMapper, positionMapper);

        ElementValueCheckAction action = Mockito.mock(ElementValueCheckAction.class);
        Locator locatorForEntity = new Locator(LocatorType.CSS, ".button");
        ValueComputationInstruction instruction = new FixedValueInstruction("primary");
        ValueComputationInstructionEntity instructionEntity = Mockito.mock(ValueComputationInstructionEntity.class);
        when(action.getLocatorForElementToActOn()).thenReturn(locatorForEntity);
        when(action.getValueSource()).thenReturn(ElementValueSource.ATTRIBUTE);
        when(action.getValueName()).thenReturn("data-variant");
        when(action.getComputationInstruction()).thenReturn(instruction);
        when(elementDatabaseService.getElementIDByLocator(
                new ElementDatabaseService.ElementLocator(1L, 2L, ".button"))).thenReturn(33L);
        when(instructionMapper.toEntity(instruction)).thenReturn(instructionEntity);

        ElementValueCheckDetailsEntity detailsEntity = mapper.toEntity(action, 1L, 2L);
        assertEquals(instructionEntity, detailsEntity.getValueComputation());
    }

    @Test
    @DisplayName("Element Value Check domain action preserves action id")
    void fromEntity_mapsActionID() {
        ElementDatabaseService elementDatabaseService = Mockito.mock(ElementDatabaseService.class);
        ValueComputationInstructionEntityMapper instructionMapper = Mockito.mock(
                ValueComputationInstructionEntityMapper.class);
        PositionEntityMapper positionMapper = Mockito.mock(PositionEntityMapper.class);
        ElementValueCheckDetailsMapper mapper = new ElementValueCheckDetailsMapper(elementDatabaseService,
                instructionMapper, positionMapper);

        ElementValueCheckAction action = Mockito.mock(ElementValueCheckAction.class);
        Locator locatorForEntity = new Locator(LocatorType.CSS, ".button");
        ValueComputationInstruction instruction = new FixedValueInstruction("primary");
        ValueComputationInstructionEntity instructionEntity = Mockito.mock(ValueComputationInstructionEntity.class);
        when(action.getLocatorForElementToActOn()).thenReturn(locatorForEntity);
        when(action.getValueSource()).thenReturn(ElementValueSource.ATTRIBUTE);
        when(action.getValueName()).thenReturn("data-variant");
        when(action.getComputationInstruction()).thenReturn(instruction);
        when(elementDatabaseService.getElementIDByLocator(
                new ElementDatabaseService.ElementLocator(1L, 2L, ".button"))).thenReturn(33L);
        when(instructionMapper.toEntity(instruction)).thenReturn(instructionEntity);

        ElementValueCheckDetailsEntity detailsEntity = mapper.toEntity(action, 1L, 2L);

        ActionEntity actionEntity = new ActionEntity().setId(10L)
                                                      .setLabel("action")
                                                      .setNextActions(List.of(2L, 3L))
                                                      .setId(13L)
                                                      .setLabel("attribute check");
        PositionEntity positionEntity = new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                                                            .setYCoordinatePixels(BigDecimal.TEN);
        actionEntity.setPosition(positionEntity);
        Locator locatorFromEntity = new Locator(LocatorType.XPATH, "//button");
        Position mappedPosition = new Position(BigDecimal.ONE, BigDecimal.TEN);
        ValueComputationInstruction mappedInstruction = new FixedValueInstruction("mapped");
        when(elementDatabaseService.getElementLocator(detailsEntity.getElementID())).thenReturn(locatorFromEntity);
        when(instructionMapper.fromEntity(instructionEntity)).thenReturn(mappedInstruction);
        when(positionMapper.fromEntity(positionEntity)).thenReturn(mappedPosition);

        ElementValueCheckAction mappedAction = mapper.fromEntity(actionEntity, detailsEntity);
        assertEquals(actionEntity.getId(), mappedAction.getActionID());
    }

    @Test
    @DisplayName("Element Value Check domain action preserves label")
    void fromEntity_mapsLabel() {
        ElementDatabaseService elementDatabaseService = Mockito.mock(ElementDatabaseService.class);
        ValueComputationInstructionEntityMapper instructionMapper = Mockito.mock(
                ValueComputationInstructionEntityMapper.class);
        PositionEntityMapper positionMapper = Mockito.mock(PositionEntityMapper.class);
        ElementValueCheckDetailsMapper mapper = new ElementValueCheckDetailsMapper(elementDatabaseService,
                instructionMapper, positionMapper);

        ElementValueCheckAction action = Mockito.mock(ElementValueCheckAction.class);
        Locator locatorForEntity = new Locator(LocatorType.CSS, ".button");
        ValueComputationInstruction instruction = new FixedValueInstruction("primary");
        ValueComputationInstructionEntity instructionEntity = Mockito.mock(ValueComputationInstructionEntity.class);
        when(action.getLocatorForElementToActOn()).thenReturn(locatorForEntity);
        when(action.getValueSource()).thenReturn(ElementValueSource.ATTRIBUTE);
        when(action.getValueName()).thenReturn("data-variant");
        when(action.getComputationInstruction()).thenReturn(instruction);
        when(elementDatabaseService.getElementIDByLocator(
                new ElementDatabaseService.ElementLocator(1L, 2L, ".button"))).thenReturn(33L);
        when(instructionMapper.toEntity(instruction)).thenReturn(instructionEntity);

        ElementValueCheckDetailsEntity detailsEntity = mapper.toEntity(action, 1L, 2L);

        ActionEntity actionEntity = new ActionEntity().setId(10L)
                                                      .setLabel("action")
                                                      .setNextActions(List.of(2L, 3L))
                                                      .setId(13L)
                                                      .setLabel("attribute check");
        PositionEntity positionEntity = new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                                                            .setYCoordinatePixels(BigDecimal.TEN);
        actionEntity.setPosition(positionEntity);
        Locator locatorFromEntity = new Locator(LocatorType.XPATH, "//button");
        Position mappedPosition = new Position(BigDecimal.ONE, BigDecimal.TEN);
        ValueComputationInstruction mappedInstruction = new FixedValueInstruction("mapped");
        when(elementDatabaseService.getElementLocator(detailsEntity.getElementID())).thenReturn(locatorFromEntity);
        when(instructionMapper.fromEntity(instructionEntity)).thenReturn(mappedInstruction);
        when(positionMapper.fromEntity(positionEntity)).thenReturn(mappedPosition);

        ElementValueCheckAction mappedAction = mapper.fromEntity(actionEntity, detailsEntity);
        assertEquals(actionEntity.getLabel(), mappedAction.getLabel());
    }

    @Test
    @DisplayName("Element Value Check domain action preserves next actions")
    void fromEntity_mapsNextActions() {
        ElementDatabaseService elementDatabaseService = Mockito.mock(ElementDatabaseService.class);
        ValueComputationInstructionEntityMapper instructionMapper = Mockito.mock(
                ValueComputationInstructionEntityMapper.class);
        PositionEntityMapper positionMapper = Mockito.mock(PositionEntityMapper.class);
        ElementValueCheckDetailsMapper mapper = new ElementValueCheckDetailsMapper(elementDatabaseService,
                instructionMapper, positionMapper);

        ElementValueCheckAction action = Mockito.mock(ElementValueCheckAction.class);
        Locator locatorForEntity = new Locator(LocatorType.CSS, ".button");
        ValueComputationInstruction instruction = new FixedValueInstruction("primary");
        ValueComputationInstructionEntity instructionEntity = Mockito.mock(ValueComputationInstructionEntity.class);
        when(action.getLocatorForElementToActOn()).thenReturn(locatorForEntity);
        when(action.getValueSource()).thenReturn(ElementValueSource.ATTRIBUTE);
        when(action.getValueName()).thenReturn("data-variant");
        when(action.getComputationInstruction()).thenReturn(instruction);
        when(elementDatabaseService.getElementIDByLocator(
                new ElementDatabaseService.ElementLocator(1L, 2L, ".button"))).thenReturn(33L);
        when(instructionMapper.toEntity(instruction)).thenReturn(instructionEntity);

        ElementValueCheckDetailsEntity detailsEntity = mapper.toEntity(action, 1L, 2L);

        ActionEntity actionEntity = new ActionEntity().setId(10L)
                                                      .setLabel("action")
                                                      .setNextActions(List.of(2L, 3L))
                                                      .setId(13L)
                                                      .setLabel("attribute check");
        PositionEntity positionEntity = new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                                                            .setYCoordinatePixels(BigDecimal.TEN);
        actionEntity.setPosition(positionEntity);
        Locator locatorFromEntity = new Locator(LocatorType.XPATH, "//button");
        Position mappedPosition = new Position(BigDecimal.ONE, BigDecimal.TEN);
        ValueComputationInstruction mappedInstruction = new FixedValueInstruction("mapped");
        when(elementDatabaseService.getElementLocator(detailsEntity.getElementID())).thenReturn(locatorFromEntity);
        when(instructionMapper.fromEntity(instructionEntity)).thenReturn(mappedInstruction);
        when(positionMapper.fromEntity(positionEntity)).thenReturn(mappedPosition);

        ElementValueCheckAction mappedAction = mapper.fromEntity(actionEntity, detailsEntity);
        assertEquals(actionEntity.getNextActions(), mappedAction.getNextActions());
    }

    @Test
    @DisplayName("Element Value Check domain action preserves locator for element to act on")
    void fromEntity_mapsLocatorForElementToActOn() {
        ElementDatabaseService elementDatabaseService = Mockito.mock(ElementDatabaseService.class);
        ValueComputationInstructionEntityMapper instructionMapper = Mockito.mock(
                ValueComputationInstructionEntityMapper.class);
        PositionEntityMapper positionMapper = Mockito.mock(PositionEntityMapper.class);
        ElementValueCheckDetailsMapper mapper = new ElementValueCheckDetailsMapper(elementDatabaseService,
                instructionMapper, positionMapper);

        ElementValueCheckAction action = Mockito.mock(ElementValueCheckAction.class);
        Locator locatorForEntity = new Locator(LocatorType.CSS, ".button");
        ValueComputationInstruction instruction = new FixedValueInstruction("primary");
        ValueComputationInstructionEntity instructionEntity = Mockito.mock(ValueComputationInstructionEntity.class);
        when(action.getLocatorForElementToActOn()).thenReturn(locatorForEntity);
        when(action.getValueSource()).thenReturn(ElementValueSource.ATTRIBUTE);
        when(action.getValueName()).thenReturn("data-variant");
        when(action.getComputationInstruction()).thenReturn(instruction);
        when(elementDatabaseService.getElementIDByLocator(
                new ElementDatabaseService.ElementLocator(1L, 2L, ".button"))).thenReturn(33L);
        when(instructionMapper.toEntity(instruction)).thenReturn(instructionEntity);

        ElementValueCheckDetailsEntity detailsEntity = mapper.toEntity(action, 1L, 2L);

        ActionEntity actionEntity = new ActionEntity().setId(10L)
                                                      .setLabel("action")
                                                      .setNextActions(List.of(2L, 3L))
                                                      .setId(13L)
                                                      .setLabel("attribute check");
        PositionEntity positionEntity = new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                                                            .setYCoordinatePixels(BigDecimal.TEN);
        actionEntity.setPosition(positionEntity);
        Locator locatorFromEntity = new Locator(LocatorType.XPATH, "//button");
        Position mappedPosition = new Position(BigDecimal.ONE, BigDecimal.TEN);
        ValueComputationInstruction mappedInstruction = new FixedValueInstruction("mapped");
        when(elementDatabaseService.getElementLocator(detailsEntity.getElementID())).thenReturn(locatorFromEntity);
        when(instructionMapper.fromEntity(instructionEntity)).thenReturn(mappedInstruction);
        when(positionMapper.fromEntity(positionEntity)).thenReturn(mappedPosition);

        ElementValueCheckAction mappedAction = mapper.fromEntity(actionEntity, detailsEntity);
        assertEquals(locatorFromEntity, mappedAction.getLocatorForElementToActOn());
    }

    @Test
    @DisplayName("Element Value Check domain action preserves value source")
    void fromEntity_mapsValueSource() {
        ElementDatabaseService elementDatabaseService = Mockito.mock(ElementDatabaseService.class);
        ValueComputationInstructionEntityMapper instructionMapper = Mockito.mock(
                ValueComputationInstructionEntityMapper.class);
        PositionEntityMapper positionMapper = Mockito.mock(PositionEntityMapper.class);
        ElementValueCheckDetailsMapper mapper = new ElementValueCheckDetailsMapper(elementDatabaseService,
                instructionMapper, positionMapper);

        ElementValueCheckAction action = Mockito.mock(ElementValueCheckAction.class);
        Locator locatorForEntity = new Locator(LocatorType.CSS, ".button");
        ValueComputationInstruction instruction = new FixedValueInstruction("primary");
        ValueComputationInstructionEntity instructionEntity = Mockito.mock(ValueComputationInstructionEntity.class);
        when(action.getLocatorForElementToActOn()).thenReturn(locatorForEntity);
        when(action.getValueSource()).thenReturn(ElementValueSource.ATTRIBUTE);
        when(action.getValueName()).thenReturn("data-variant");
        when(action.getComputationInstruction()).thenReturn(instruction);
        when(elementDatabaseService.getElementIDByLocator(
                new ElementDatabaseService.ElementLocator(1L, 2L, ".button"))).thenReturn(33L);
        when(instructionMapper.toEntity(instruction)).thenReturn(instructionEntity);

        ElementValueCheckDetailsEntity detailsEntity = mapper.toEntity(action, 1L, 2L);

        ActionEntity actionEntity = new ActionEntity().setId(10L)
                                                      .setLabel("action")
                                                      .setNextActions(List.of(2L, 3L))
                                                      .setId(13L)
                                                      .setLabel("attribute check");
        PositionEntity positionEntity = new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                                                            .setYCoordinatePixels(BigDecimal.TEN);
        actionEntity.setPosition(positionEntity);
        Locator locatorFromEntity = new Locator(LocatorType.XPATH, "//button");
        Position mappedPosition = new Position(BigDecimal.ONE, BigDecimal.TEN);
        ValueComputationInstruction mappedInstruction = new FixedValueInstruction("mapped");
        when(elementDatabaseService.getElementLocator(detailsEntity.getElementID())).thenReturn(locatorFromEntity);
        when(instructionMapper.fromEntity(instructionEntity)).thenReturn(mappedInstruction);
        when(positionMapper.fromEntity(positionEntity)).thenReturn(mappedPosition);

        ElementValueCheckAction mappedAction = mapper.fromEntity(actionEntity, detailsEntity);
        assertEquals(ElementValueSource.ATTRIBUTE, mappedAction.getValueSource());
    }

    @Test
    @DisplayName("Element Value Check domain action preserves value name")
    void fromEntity_mapsValueName() {
        ElementDatabaseService elementDatabaseService = Mockito.mock(ElementDatabaseService.class);
        ValueComputationInstructionEntityMapper instructionMapper = Mockito.mock(
                ValueComputationInstructionEntityMapper.class);
        PositionEntityMapper positionMapper = Mockito.mock(PositionEntityMapper.class);
        ElementValueCheckDetailsMapper mapper = new ElementValueCheckDetailsMapper(elementDatabaseService,
                instructionMapper, positionMapper);

        ElementValueCheckAction action = Mockito.mock(ElementValueCheckAction.class);
        Locator locatorForEntity = new Locator(LocatorType.CSS, ".button");
        ValueComputationInstruction instruction = new FixedValueInstruction("primary");
        ValueComputationInstructionEntity instructionEntity = Mockito.mock(ValueComputationInstructionEntity.class);
        when(action.getLocatorForElementToActOn()).thenReturn(locatorForEntity);
        when(action.getValueSource()).thenReturn(ElementValueSource.ATTRIBUTE);
        when(action.getValueName()).thenReturn("data-variant");
        when(action.getComputationInstruction()).thenReturn(instruction);
        when(elementDatabaseService.getElementIDByLocator(
                new ElementDatabaseService.ElementLocator(1L, 2L, ".button"))).thenReturn(33L);
        when(instructionMapper.toEntity(instruction)).thenReturn(instructionEntity);

        ElementValueCheckDetailsEntity detailsEntity = mapper.toEntity(action, 1L, 2L);

        ActionEntity actionEntity = new ActionEntity().setId(10L)
                                                      .setLabel("action")
                                                      .setNextActions(List.of(2L, 3L))
                                                      .setId(13L)
                                                      .setLabel("attribute check");
        PositionEntity positionEntity = new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                                                            .setYCoordinatePixels(BigDecimal.TEN);
        actionEntity.setPosition(positionEntity);
        Locator locatorFromEntity = new Locator(LocatorType.XPATH, "//button");
        Position mappedPosition = new Position(BigDecimal.ONE, BigDecimal.TEN);
        ValueComputationInstruction mappedInstruction = new FixedValueInstruction("mapped");
        when(elementDatabaseService.getElementLocator(detailsEntity.getElementID())).thenReturn(locatorFromEntity);
        when(instructionMapper.fromEntity(instructionEntity)).thenReturn(mappedInstruction);
        when(positionMapper.fromEntity(positionEntity)).thenReturn(mappedPosition);

        ElementValueCheckAction mappedAction = mapper.fromEntity(actionEntity, detailsEntity);
        assertEquals("data-variant", mappedAction.getValueName());
    }

    @Test
    @DisplayName("Element Value Check domain action preserves computation instruction")
    void fromEntity_mapsComputationInstruction() {
        ElementDatabaseService elementDatabaseService = Mockito.mock(ElementDatabaseService.class);
        ValueComputationInstructionEntityMapper instructionMapper = Mockito.mock(
                ValueComputationInstructionEntityMapper.class);
        PositionEntityMapper positionMapper = Mockito.mock(PositionEntityMapper.class);
        ElementValueCheckDetailsMapper mapper = new ElementValueCheckDetailsMapper(elementDatabaseService,
                instructionMapper, positionMapper);

        ElementValueCheckAction action = Mockito.mock(ElementValueCheckAction.class);
        Locator locatorForEntity = new Locator(LocatorType.CSS, ".button");
        ValueComputationInstruction instruction = new FixedValueInstruction("primary");
        ValueComputationInstructionEntity instructionEntity = Mockito.mock(ValueComputationInstructionEntity.class);
        when(action.getLocatorForElementToActOn()).thenReturn(locatorForEntity);
        when(action.getValueSource()).thenReturn(ElementValueSource.ATTRIBUTE);
        when(action.getValueName()).thenReturn("data-variant");
        when(action.getComputationInstruction()).thenReturn(instruction);
        when(elementDatabaseService.getElementIDByLocator(
                new ElementDatabaseService.ElementLocator(1L, 2L, ".button"))).thenReturn(33L);
        when(instructionMapper.toEntity(instruction)).thenReturn(instructionEntity);

        ElementValueCheckDetailsEntity detailsEntity = mapper.toEntity(action, 1L, 2L);

        ActionEntity actionEntity = new ActionEntity().setId(10L)
                                                      .setLabel("action")
                                                      .setNextActions(List.of(2L, 3L))
                                                      .setId(13L)
                                                      .setLabel("attribute check");
        PositionEntity positionEntity = new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                                                            .setYCoordinatePixels(BigDecimal.TEN);
        actionEntity.setPosition(positionEntity);
        Locator locatorFromEntity = new Locator(LocatorType.XPATH, "//button");
        Position mappedPosition = new Position(BigDecimal.ONE, BigDecimal.TEN);
        ValueComputationInstruction mappedInstruction = new FixedValueInstruction("mapped");
        when(elementDatabaseService.getElementLocator(detailsEntity.getElementID())).thenReturn(locatorFromEntity);
        when(instructionMapper.fromEntity(instructionEntity)).thenReturn(mappedInstruction);
        when(positionMapper.fromEntity(positionEntity)).thenReturn(mappedPosition);

        ElementValueCheckAction mappedAction = mapper.fromEntity(actionEntity, detailsEntity);
        assertEquals(mappedInstruction, mappedAction.getComputationInstruction());
    }

    @Test
    @DisplayName("Element Value Check domain action preserves position")
    void fromEntity_mapsPosition() {
        ElementDatabaseService elementDatabaseService = Mockito.mock(ElementDatabaseService.class);
        ValueComputationInstructionEntityMapper instructionMapper = Mockito.mock(
                ValueComputationInstructionEntityMapper.class);
        PositionEntityMapper positionMapper = Mockito.mock(PositionEntityMapper.class);
        ElementValueCheckDetailsMapper mapper = new ElementValueCheckDetailsMapper(elementDatabaseService,
                instructionMapper, positionMapper);

        ElementValueCheckAction action = Mockito.mock(ElementValueCheckAction.class);
        Locator locatorForEntity = new Locator(LocatorType.CSS, ".button");
        ValueComputationInstruction instruction = new FixedValueInstruction("primary");
        ValueComputationInstructionEntity instructionEntity = Mockito.mock(ValueComputationInstructionEntity.class);
        when(action.getLocatorForElementToActOn()).thenReturn(locatorForEntity);
        when(action.getValueSource()).thenReturn(ElementValueSource.ATTRIBUTE);
        when(action.getValueName()).thenReturn("data-variant");
        when(action.getComputationInstruction()).thenReturn(instruction);
        when(elementDatabaseService.getElementIDByLocator(
                new ElementDatabaseService.ElementLocator(1L, 2L, ".button"))).thenReturn(33L);
        when(instructionMapper.toEntity(instruction)).thenReturn(instructionEntity);

        ElementValueCheckDetailsEntity detailsEntity = mapper.toEntity(action, 1L, 2L);

        ActionEntity actionEntity = new ActionEntity().setId(10L)
                                                      .setLabel("action")
                                                      .setNextActions(List.of(2L, 3L))
                                                      .setId(13L)
                                                      .setLabel("attribute check");
        PositionEntity positionEntity = new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                                                            .setYCoordinatePixels(BigDecimal.TEN);
        actionEntity.setPosition(positionEntity);
        Locator locatorFromEntity = new Locator(LocatorType.XPATH, "//button");
        Position mappedPosition = new Position(BigDecimal.ONE, BigDecimal.TEN);
        ValueComputationInstruction mappedInstruction = new FixedValueInstruction("mapped");
        when(elementDatabaseService.getElementLocator(detailsEntity.getElementID())).thenReturn(locatorFromEntity);
        when(instructionMapper.fromEntity(instructionEntity)).thenReturn(mappedInstruction);
        when(positionMapper.fromEntity(positionEntity)).thenReturn(mappedPosition);

        ElementValueCheckAction mappedAction = mapper.fromEntity(actionEntity, detailsEntity);
        assertEquals(mappedPosition, mappedAction.getPosition());
    }

}

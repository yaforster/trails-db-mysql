package io.github.yaforster.trails.adapter.mysql.testplan.mapper.detail.field;

import io.github.yaforster.trails.adapter.mysql.testplan.entity.ActionEntity;
import io.github.yaforster.trails.adapter.mysql.testplan.entity.PositionEntity;
import io.github.yaforster.trails.adapter.mysql.testplan.entity.details.CheckExistenceActionDetailsEntity;
import io.github.yaforster.trails.adapter.mysql.testplan.mapper.PositionEntityMapper;
import io.github.yaforster.trails.app.services.ElementDatabaseService;
import io.github.yaforster.trails.core.test.Position;
import io.github.yaforster.trails.core.test.action.element.CheckExistenceAction;
import io.github.yaforster.trails.core.test.action.element.Locator;
import io.github.yaforster.trails.core.test.action.element.LocatorType;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

class CheckExistenceDetailsMapperTest {

    @Test
    @DisplayName("Check Existence stored details preserves element id")
    void toEntity_mapsElementID() {
        ElementDatabaseService elementDatabaseService = Mockito.mock(ElementDatabaseService.class);
        PositionEntityMapper positionMapper = Mockito.mock(PositionEntityMapper.class);
        CheckExistenceDetailsMapper mapper = new CheckExistenceDetailsMapper(elementDatabaseService, positionMapper);

        CheckExistenceAction action = Mockito.mock(CheckExistenceAction.class);
        Locator locatorForEntity = new Locator(LocatorType.CSS, ".exists");
        when(action.getLocatorForElementToActOn()).thenReturn(locatorForEntity);
        when(elementDatabaseService.getElementIDByLocator(
                new ElementDatabaseService.ElementLocator(1L, 2L, ".exists"))).thenReturn(55L);

        CheckExistenceActionDetailsEntity detailsEntity = mapper.toEntity(action, 1L, 2L);
        assertEquals(55L, detailsEntity.getElementID());
    }

    @Test
    @DisplayName("Check Existence domain action preserves action id")
    void fromEntity_mapsActionID() {
        ElementDatabaseService elementDatabaseService = Mockito.mock(ElementDatabaseService.class);
        PositionEntityMapper positionMapper = Mockito.mock(PositionEntityMapper.class);
        CheckExistenceDetailsMapper mapper = new CheckExistenceDetailsMapper(elementDatabaseService, positionMapper);

        CheckExistenceAction action = Mockito.mock(CheckExistenceAction.class);
        Locator locatorForEntity = new Locator(LocatorType.CSS, ".exists");
        when(action.getLocatorForElementToActOn()).thenReturn(locatorForEntity);
        when(elementDatabaseService.getElementIDByLocator(
                new ElementDatabaseService.ElementLocator(1L, 2L, ".exists"))).thenReturn(55L);

        CheckExistenceActionDetailsEntity detailsEntity = mapper.toEntity(action, 1L, 2L);

        ActionEntity actionEntity = new ActionEntity().setId(10L)
                                                      .setLabel("action")
                                                      .setNextActions(List.of(2L, 3L))
                                                      .setId(11L)
                                                      .setLabel("exists");
        PositionEntity positionEntity = new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                                                            .setYCoordinatePixels(BigDecimal.TEN);
        actionEntity.setPosition(positionEntity);
        Locator locatorFromEntity = new Locator(LocatorType.XPATH, "//div");
        Position mappedPosition = new Position(BigDecimal.ONE, BigDecimal.TEN);
        when(elementDatabaseService.getElementLocator(detailsEntity.getElementID())).thenReturn(locatorFromEntity);
        when(positionMapper.fromEntity(positionEntity)).thenReturn(mappedPosition);

        CheckExistenceAction mappedAction = mapper.fromEntity(actionEntity, detailsEntity);
        assertEquals(actionEntity.getId(), mappedAction.getActionID());
    }

    @Test
    @DisplayName("Check Existence domain action preserves label")
    void fromEntity_mapsLabel() {
        ElementDatabaseService elementDatabaseService = Mockito.mock(ElementDatabaseService.class);
        PositionEntityMapper positionMapper = Mockito.mock(PositionEntityMapper.class);
        CheckExistenceDetailsMapper mapper = new CheckExistenceDetailsMapper(elementDatabaseService, positionMapper);

        CheckExistenceAction action = Mockito.mock(CheckExistenceAction.class);
        Locator locatorForEntity = new Locator(LocatorType.CSS, ".exists");
        when(action.getLocatorForElementToActOn()).thenReturn(locatorForEntity);
        when(elementDatabaseService.getElementIDByLocator(
                new ElementDatabaseService.ElementLocator(1L, 2L, ".exists"))).thenReturn(55L);

        CheckExistenceActionDetailsEntity detailsEntity = mapper.toEntity(action, 1L, 2L);

        ActionEntity actionEntity = new ActionEntity().setId(10L)
                                                      .setLabel("action")
                                                      .setNextActions(List.of(2L, 3L))
                                                      .setId(11L)
                                                      .setLabel("exists");
        PositionEntity positionEntity = new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                                                            .setYCoordinatePixels(BigDecimal.TEN);
        actionEntity.setPosition(positionEntity);
        Locator locatorFromEntity = new Locator(LocatorType.XPATH, "//div");
        Position mappedPosition = new Position(BigDecimal.ONE, BigDecimal.TEN);
        when(elementDatabaseService.getElementLocator(detailsEntity.getElementID())).thenReturn(locatorFromEntity);
        when(positionMapper.fromEntity(positionEntity)).thenReturn(mappedPosition);

        CheckExistenceAction mappedAction = mapper.fromEntity(actionEntity, detailsEntity);
        assertEquals(actionEntity.getLabel(), mappedAction.getLabel());
    }

    @Test
    @DisplayName("Check Existence domain action preserves next actions")
    void fromEntity_mapsNextActions() {
        ElementDatabaseService elementDatabaseService = Mockito.mock(ElementDatabaseService.class);
        PositionEntityMapper positionMapper = Mockito.mock(PositionEntityMapper.class);
        CheckExistenceDetailsMapper mapper = new CheckExistenceDetailsMapper(elementDatabaseService, positionMapper);

        CheckExistenceAction action = Mockito.mock(CheckExistenceAction.class);
        Locator locatorForEntity = new Locator(LocatorType.CSS, ".exists");
        when(action.getLocatorForElementToActOn()).thenReturn(locatorForEntity);
        when(elementDatabaseService.getElementIDByLocator(
                new ElementDatabaseService.ElementLocator(1L, 2L, ".exists"))).thenReturn(55L);

        CheckExistenceActionDetailsEntity detailsEntity = mapper.toEntity(action, 1L, 2L);

        ActionEntity actionEntity = new ActionEntity().setId(10L)
                                                      .setLabel("action")
                                                      .setNextActions(List.of(2L, 3L))
                                                      .setId(11L)
                                                      .setLabel("exists");
        PositionEntity positionEntity = new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                                                            .setYCoordinatePixels(BigDecimal.TEN);
        actionEntity.setPosition(positionEntity);
        Locator locatorFromEntity = new Locator(LocatorType.XPATH, "//div");
        Position mappedPosition = new Position(BigDecimal.ONE, BigDecimal.TEN);
        when(elementDatabaseService.getElementLocator(detailsEntity.getElementID())).thenReturn(locatorFromEntity);
        when(positionMapper.fromEntity(positionEntity)).thenReturn(mappedPosition);

        CheckExistenceAction mappedAction = mapper.fromEntity(actionEntity, detailsEntity);
        assertEquals(actionEntity.getNextActions(), mappedAction.getNextActions());
    }

    @Test
    @DisplayName("Check Existence domain action preserves locator for element to act on")
    void fromEntity_mapsLocatorForElementToActOn() {
        ElementDatabaseService elementDatabaseService = Mockito.mock(ElementDatabaseService.class);
        PositionEntityMapper positionMapper = Mockito.mock(PositionEntityMapper.class);
        CheckExistenceDetailsMapper mapper = new CheckExistenceDetailsMapper(elementDatabaseService, positionMapper);

        CheckExistenceAction action = Mockito.mock(CheckExistenceAction.class);
        Locator locatorForEntity = new Locator(LocatorType.CSS, ".exists");
        when(action.getLocatorForElementToActOn()).thenReturn(locatorForEntity);
        when(elementDatabaseService.getElementIDByLocator(
                new ElementDatabaseService.ElementLocator(1L, 2L, ".exists"))).thenReturn(55L);

        CheckExistenceActionDetailsEntity detailsEntity = mapper.toEntity(action, 1L, 2L);

        ActionEntity actionEntity = new ActionEntity().setId(10L)
                                                      .setLabel("action")
                                                      .setNextActions(List.of(2L, 3L))
                                                      .setId(11L)
                                                      .setLabel("exists");
        PositionEntity positionEntity = new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                                                            .setYCoordinatePixels(BigDecimal.TEN);
        actionEntity.setPosition(positionEntity);
        Locator locatorFromEntity = new Locator(LocatorType.XPATH, "//div");
        Position mappedPosition = new Position(BigDecimal.ONE, BigDecimal.TEN);
        when(elementDatabaseService.getElementLocator(detailsEntity.getElementID())).thenReturn(locatorFromEntity);
        when(positionMapper.fromEntity(positionEntity)).thenReturn(mappedPosition);

        CheckExistenceAction mappedAction = mapper.fromEntity(actionEntity, detailsEntity);
        assertEquals(locatorFromEntity, mappedAction.getLocatorForElementToActOn());
    }

    @Test
    @DisplayName("Check Existence domain action preserves position")
    void fromEntity_mapsPosition() {
        ElementDatabaseService elementDatabaseService = Mockito.mock(ElementDatabaseService.class);
        PositionEntityMapper positionMapper = Mockito.mock(PositionEntityMapper.class);
        CheckExistenceDetailsMapper mapper = new CheckExistenceDetailsMapper(elementDatabaseService, positionMapper);

        CheckExistenceAction action = Mockito.mock(CheckExistenceAction.class);
        Locator locatorForEntity = new Locator(LocatorType.CSS, ".exists");
        when(action.getLocatorForElementToActOn()).thenReturn(locatorForEntity);
        when(elementDatabaseService.getElementIDByLocator(
                new ElementDatabaseService.ElementLocator(1L, 2L, ".exists"))).thenReturn(55L);

        CheckExistenceActionDetailsEntity detailsEntity = mapper.toEntity(action, 1L, 2L);

        ActionEntity actionEntity = new ActionEntity().setId(10L)
                                                      .setLabel("action")
                                                      .setNextActions(List.of(2L, 3L))
                                                      .setId(11L)
                                                      .setLabel("exists");
        PositionEntity positionEntity = new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                                                            .setYCoordinatePixels(BigDecimal.TEN);
        actionEntity.setPosition(positionEntity);
        Locator locatorFromEntity = new Locator(LocatorType.XPATH, "//div");
        Position mappedPosition = new Position(BigDecimal.ONE, BigDecimal.TEN);
        when(elementDatabaseService.getElementLocator(detailsEntity.getElementID())).thenReturn(locatorFromEntity);
        when(positionMapper.fromEntity(positionEntity)).thenReturn(mappedPosition);

        CheckExistenceAction mappedAction = mapper.fromEntity(actionEntity, detailsEntity);
        assertEquals(mappedPosition, mappedAction.getPosition());
    }

}

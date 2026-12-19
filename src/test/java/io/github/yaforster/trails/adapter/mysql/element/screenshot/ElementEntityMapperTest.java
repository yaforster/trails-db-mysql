package io.github.yaforster.trails.adapter.mysql.element.screenshot;

import io.github.yaforster.trails.core.data.ElementType;
import io.github.yaforster.trails.core.definition.ElementDefinition;
import io.github.yaforster.trails.core.persisted.PersistedElement;
import io.github.yaforster.trails.core.test.action.element.LocatorType;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class ElementEntityMapperTest {

    private final ElementEntityMapper mapper = new ElementEntityMapper();

    @Test
    @DisplayName("To Entity Should Map Element Definition (id)")
    void toEntity_ShouldMapElementDefinition_IdAbsent() {
        ElementDefinition definition = new ElementDefinition(ElementType.TEXT, "label", "#locator", LocatorType.CSS);

        var entity = mapper.toEntity(11L, 22L, definition);
        assertNull(entity.getId());
    }

    @Test
    @DisplayName("To Entity Should Map Element Definition (application id)")
    void toEntity_ShouldMapElementDefinition_ApplicationId() {
        ElementDefinition definition = new ElementDefinition(ElementType.TEXT, "label", "#locator", LocatorType.CSS);

        var entity = mapper.toEntity(11L, 22L, definition);
        assertEquals(11L, entity.getApplicationId());
    }

    @Test
    @DisplayName("To Entity Should Map Element Definition (stage id)")
    void toEntity_ShouldMapElementDefinition_StageId() {
        ElementDefinition definition = new ElementDefinition(ElementType.TEXT, "label", "#locator", LocatorType.CSS);

        var entity = mapper.toEntity(11L, 22L, definition);
        assertEquals(22L, entity.getStageId());
    }

    @Test
    @DisplayName("To Entity Should Map Element Definition (label)")
    void toEntity_ShouldMapElementDefinition_Label() {
        ElementDefinition definition = new ElementDefinition(ElementType.TEXT, "label", "#locator", LocatorType.CSS);

        var entity = mapper.toEntity(11L, 22L, definition);
        assertEquals("label", entity.getLabel());
    }

    @Test
    @DisplayName("To Entity Should Map Element Definition (locator)")
    void toEntity_ShouldMapElementDefinition_Locator() {
        ElementDefinition definition = new ElementDefinition(ElementType.TEXT, "label", "#locator", LocatorType.CSS);

        var entity = mapper.toEntity(11L, 22L, definition);
        assertEquals("#locator", entity.getLocator());
    }

    @Test
    @DisplayName("To Entity Should Map Element Definition (locator type)")
    void toEntity_ShouldMapElementDefinition_LocatorType() {
        ElementDefinition definition = new ElementDefinition(ElementType.TEXT, "label", "#locator", LocatorType.CSS);

        var entity = mapper.toEntity(11L, 22L, definition);
        assertEquals(LocatorType.CSS, entity.getLocatorType());
    }

    @Test
    @DisplayName("To Entity Should Map Element Definition (type)")
    void toEntity_ShouldMapElementDefinition_Type() {
        ElementDefinition definition = new ElementDefinition(ElementType.TEXT, "label", "#locator", LocatorType.CSS);

        var entity = mapper.toEntity(11L, 22L, definition);
        assertEquals(ElementType.TEXT, entity.getType());
    }

    @Test
    @DisplayName("To Persisted Should Map Element Entity (id)")
    void toPersisted_ShouldMapElementEntity_Id() {
        var entity = mapper.toEntity(11L, 22L,
                new ElementDefinition(ElementType.SELECT, "x", "//a", LocatorType.XPATH));
        entity.setId(123L);

        PersistedElement persisted = mapper.toPersisted(entity);
        assertEquals(123L, persisted.id());
    }

    @Test
    @DisplayName("To Persisted Should Map Element Entity (application id)")
    void toPersisted_ShouldMapElementEntity_ApplicationId() {
        var entity = mapper.toEntity(11L, 22L,
                new ElementDefinition(ElementType.SELECT, "x", "//a", LocatorType.XPATH));
        entity.setId(123L);

        PersistedElement persisted = mapper.toPersisted(entity);
        assertEquals(11L, persisted.applicationId());
    }

    @Test
    @DisplayName("To Persisted Should Map Element Entity (stage id)")
    void toPersisted_ShouldMapElementEntity_StageId() {
        var entity = mapper.toEntity(11L, 22L,
                new ElementDefinition(ElementType.SELECT, "x", "//a", LocatorType.XPATH));
        entity.setId(123L);

        PersistedElement persisted = mapper.toPersisted(entity);
        assertEquals(22L, persisted.stageId());
    }

    @Test
    @DisplayName("To Persisted Should Map Element Entity (label)")
    void toPersisted_ShouldMapElementEntity_Label() {
        var entity = mapper.toEntity(11L, 22L,
                new ElementDefinition(ElementType.SELECT, "x", "//a", LocatorType.XPATH));
        entity.setId(123L);

        PersistedElement persisted = mapper.toPersisted(entity);
        assertEquals("x", persisted.label());
    }

    @Test
    @DisplayName("To Persisted Should Map Element Entity (locator)")
    void toPersisted_ShouldMapElementEntity_Locator() {
        var entity = mapper.toEntity(11L, 22L,
                new ElementDefinition(ElementType.SELECT, "x", "//a", LocatorType.XPATH));
        entity.setId(123L);

        PersistedElement persisted = mapper.toPersisted(entity);
        assertEquals("//a", persisted.locator());
    }

    @Test
    @DisplayName("To Persisted Should Map Element Entity (locator type)")
    void toPersisted_ShouldMapElementEntity_LocatorType() {
        var entity = mapper.toEntity(11L, 22L,
                new ElementDefinition(ElementType.SELECT, "x", "//a", LocatorType.XPATH));
        entity.setId(123L);

        PersistedElement persisted = mapper.toPersisted(entity);
        assertEquals(LocatorType.XPATH, persisted.locatorType());
    }

    @Test
    @DisplayName("To Persisted Should Map Element Entity (type)")
    void toPersisted_ShouldMapElementEntity_Type() {
        var entity = mapper.toEntity(11L, 22L,
                new ElementDefinition(ElementType.SELECT, "x", "//a", LocatorType.XPATH));
        entity.setId(123L);

        PersistedElement persisted = mapper.toPersisted(entity);
        assertEquals(ElementType.SELECT, persisted.type());
    }

}

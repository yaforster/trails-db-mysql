package io.github.yaforster.trails.adapter.mysql.testdata;

import io.github.yaforster.trails.core.data.TestDataEntry;
import io.github.yaforster.trails.core.data.TestDataSet;
import io.github.yaforster.trails.core.definition.TestDataSetDefinition;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

class TestDataEntityMapperTest {

    private final TestDataEntityMapper mapper = new TestDataEntityMapper();

    @Test
    @DisplayName("To Entity Should Map Test Data Set Definition (label)")
    void toEntity_ShouldMapTestDataSetDefinition_Label() {
        TestDataSetDefinition definition = new TestDataSetDefinition("dataset",
                List.of(new TestDataEntry("mail", "me@example.com")));

        TestDataSetEntity entity = mapper.toEntity(definition);
        assertEquals("dataset", entity.getLabel());
    }

    @Test
    @DisplayName("To Entity Should Map Test Data Set Definition (values size)")
    void toEntity_ShouldMapTestDataSetDefinition_Valuessize() {
        TestDataSetDefinition definition = new TestDataSetDefinition("dataset",
                List.of(new TestDataEntry("mail", "me@example.com")));

        TestDataSetEntity entity = mapper.toEntity(definition);
        assertEquals(1, entity.getValues()
                              .size());
    }

    @Test
    @DisplayName("To Entity Should Map Test Data Set Definition (values first key)")
    void toEntity_ShouldMapTestDataSetDefinition_ValuesFirstKey() {
        TestDataSetDefinition definition = new TestDataSetDefinition("dataset",
                List.of(new TestDataEntry("mail", "me@example.com")));

        TestDataSetEntity entity = mapper.toEntity(definition);
        assertEquals("mail", entity.getValues()
                                   .getFirst()
                                   .getKey());
    }

    @Test
    @DisplayName("To Entity Should Map Test Data Set Definition (values first value)")
    void toEntity_ShouldMapTestDataSetDefinition_ValuesFirstValue() {
        TestDataSetDefinition definition = new TestDataSetDefinition("dataset",
                List.of(new TestDataEntry("mail", "me@example.com")));

        TestDataSetEntity entity = mapper.toEntity(definition);
        assertEquals("me@example.com", entity.getValues()
                                             .getFirst()
                                             .getValue());
    }

    @Test
    @DisplayName("To Entity Should Map Test Data Set Definition (values first test data set)")
    void toEntity_ShouldMapTestDataSetDefinition_ValuesFirstTestDataSet() {
        TestDataSetDefinition definition = new TestDataSetDefinition("dataset",
                List.of(new TestDataEntry("mail", "me@example.com")));

        TestDataSetEntity entity = mapper.toEntity(definition);
        assertSame(entity, entity.getValues()
                                 .getFirst()
                                 .getTestDataSet());
    }

    @Test
    @DisplayName("Update Entity Should Reuse Existing Entry When Key Is Still Present (label)")
    void updateEntity_ShouldReuseExistingEntry_WhenKeyIsStillPresent_Label() {
        TestDataSetEntity entity = new TestDataSetEntity().setLabel("old");
        TestDataEntryEntity existingEntry = new TestDataEntryEntity().setId(10L)
                                                                     .setTestDataSet(entity)
                                                                     .setKey("some value")
                                                                     .setValue("my.test@mail.de");
        entity.getValues()
              .add(existingEntry);

        mapper.updateEntity(entity, new TestDataSetDefinition("My first test data set",
                List.of(new TestDataEntry("some value", "my.test@mail.de"), new TestDataEntry("new value", "test"))));
        assertEquals("My first test data set", entity.getLabel());
    }

    @Test
    @DisplayName("Update Entity Should Reuse Existing Entry When Key Is Still Present (values size)")
    void updateEntity_ShouldReuseExistingEntry_WhenKeyIsStillPresent_Valuessize() {
        TestDataSetEntity entity = new TestDataSetEntity().setLabel("old");
        TestDataEntryEntity existingEntry = new TestDataEntryEntity().setId(10L)
                                                                     .setTestDataSet(entity)
                                                                     .setKey("some value")
                                                                     .setValue("my.test@mail.de");
        entity.getValues()
              .add(existingEntry);

        mapper.updateEntity(entity, new TestDataSetDefinition("My first test data set",
                List.of(new TestDataEntry("some value", "my.test@mail.de"), new TestDataEntry("new value", "test"))));
        assertEquals(2, entity.getValues()
                              .size());
    }

    @Test
    @DisplayName("Update Entity Should Reuse Existing Entry When Key Is Still Present (values)")
    void updateEntity_ShouldReuseExistingEntry_WhenKeyIsStillPresent_Values() {
        TestDataSetEntity entity = new TestDataSetEntity().setLabel("old");
        TestDataEntryEntity existingEntry = new TestDataEntryEntity().setId(10L)
                                                                     .setTestDataSet(entity)
                                                                     .setKey("some value")
                                                                     .setValue("my.test@mail.de");
        entity.getValues()
              .add(existingEntry);

        mapper.updateEntity(entity, new TestDataSetDefinition("My first test data set",
                List.of(new TestDataEntry("some value", "my.test@mail.de"), new TestDataEntry("new value", "test"))));
        assertSame(existingEntry, entity.getValues()
                                        .get(0));
    }

    @Test
    @DisplayName("Update Entity Should Reuse Existing Entry When Key Is Still Present (values value)")
    void updateEntity_ShouldReuseExistingEntry_WhenKeyIsStillPresent_ValuesValue() {
        TestDataSetEntity entity = new TestDataSetEntity().setLabel("old");
        TestDataEntryEntity existingEntry = new TestDataEntryEntity().setId(10L)
                                                                     .setTestDataSet(entity)
                                                                     .setKey("some value")
                                                                     .setValue("my.test@mail.de");
        entity.getValues()
              .add(existingEntry);

        mapper.updateEntity(entity, new TestDataSetDefinition("My first test data set",
                List.of(new TestDataEntry("some value", "my.test@mail.de"), new TestDataEntry("new value", "test"))));
        assertEquals("my.test@mail.de", entity.getValues()
                                              .get(0)
                                              .getValue());
    }

    @Test
    @DisplayName("Update Entity Should Reuse Existing Entry When Key Is Still Present (values key)")
    void updateEntity_ShouldReuseExistingEntry_WhenKeyIsStillPresent_ValuesKey() {
        TestDataSetEntity entity = new TestDataSetEntity().setLabel("old");
        TestDataEntryEntity existingEntry = new TestDataEntryEntity().setId(10L)
                                                                     .setTestDataSet(entity)
                                                                     .setKey("some value")
                                                                     .setValue("my.test@mail.de");
        entity.getValues()
              .add(existingEntry);

        mapper.updateEntity(entity, new TestDataSetDefinition("My first test data set",
                List.of(new TestDataEntry("some value", "my.test@mail.de"), new TestDataEntry("new value", "test"))));
        assertEquals("new value", entity.getValues()
                                        .get(1)
                                        .getKey());
    }

    @Test
    @DisplayName("Update Entity Should Reuse Existing Entry When Key Is Still Present (values value)")
    void updateEntity_ShouldReuseExistingEntry_WhenKeyIsStillPresent_ValuesValue6() {
        TestDataSetEntity entity = new TestDataSetEntity().setLabel("old");
        TestDataEntryEntity existingEntry = new TestDataEntryEntity().setId(10L)
                                                                     .setTestDataSet(entity)
                                                                     .setKey("some value")
                                                                     .setValue("my.test@mail.de");
        entity.getValues()
              .add(existingEntry);

        mapper.updateEntity(entity, new TestDataSetDefinition("My first test data set",
                List.of(new TestDataEntry("some value", "my.test@mail.de"), new TestDataEntry("new value", "test"))));
        assertEquals("test", entity.getValues()
                                   .get(1)
                                   .getValue());
    }

    @Test
    @DisplayName("Update Entity Should Reuse Existing Entry When Key Is Still Present (values test data set)")
    void updateEntity_ShouldReuseExistingEntry_WhenKeyIsStillPresent_ValuesTestDataSet() {
        TestDataSetEntity entity = new TestDataSetEntity().setLabel("old");
        TestDataEntryEntity existingEntry = new TestDataEntryEntity().setId(10L)
                                                                     .setTestDataSet(entity)
                                                                     .setKey("some value")
                                                                     .setValue("my.test@mail.de");
        entity.getValues()
              .add(existingEntry);

        mapper.updateEntity(entity, new TestDataSetDefinition("My first test data set",
                List.of(new TestDataEntry("some value", "my.test@mail.de"), new TestDataEntry("new value", "test"))));
        assertSame(entity, entity.getValues()
                                 .get(1)
                                 .getTestDataSet());
    }

    @Test
    @DisplayName("Update Entity Should Remove Entries Missing From Definition")
    void updateEntity_ShouldRemoveEntriesMissingFromDefinition() {
        TestDataSetEntity entity = new TestDataSetEntity();
        entity.getValues()
              .add(new TestDataEntryEntity().setId(10L)
                                            .setTestDataSet(entity)
                                            .setKey("old")
                                            .setValue("unused"));
        TestDataEntryEntity keptEntry = new TestDataEntryEntity().setId(11L)
                                                                 .setTestDataSet(entity)
                                                                 .setKey("kept")
                                                                 .setValue("before");
        entity.getValues()
              .add(keptEntry);

        mapper.updateEntity(entity, new TestDataSetDefinition("dataset", List.of(new TestDataEntry("kept", "after"))));

        assertEquals(1, entity.getValues()
                              .size());
        assertSame(keptEntry, entity.getValues()
                                    .getFirst());
        assertEquals("after", entity.getValues()
                                    .getFirst()
                                    .getValue());
    }

    @Test
    @DisplayName("To Domain Should Map Test Data Set Entity (id)")
    void toDomain_ShouldMapTestDataSetEntity_Id() {
        Instant creationDate = Instant.parse("2026-05-24T15:54:33Z");
        TestDataSetEntity entity = new TestDataSetEntity().setId(1L)
                                                          .setLabel("dataset")
                                                          .setCreationDate(creationDate)
                                                          .setRetired(false);
        entity.getValues()
              .add(new TestDataEntryEntity().setTestDataSet(entity)
                                            .setKey("mail")
                                            .setValue("me@example.com"));

        TestDataSet domain = mapper.toDomain(entity);
        assertEquals(1L, domain.id());
    }

    @Test
    @DisplayName("To Domain Should Map Test Data Set Entity (label)")
    void toDomain_ShouldMapTestDataSetEntity_Label() {
        Instant creationDate = Instant.parse("2026-05-24T15:54:33Z");
        TestDataSetEntity entity = new TestDataSetEntity().setId(1L)
                                                          .setLabel("dataset")
                                                          .setCreationDate(creationDate)
                                                          .setRetired(false);
        entity.getValues()
              .add(new TestDataEntryEntity().setTestDataSet(entity)
                                            .setKey("mail")
                                            .setValue("me@example.com"));

        TestDataSet domain = mapper.toDomain(entity);
        assertEquals("dataset", domain.label());
    }

    @Test
    @DisplayName("To Domain Should Map Test Data Set Entity (creation date)")
    void toDomain_ShouldMapTestDataSetEntity_CreationDate() {
        Instant creationDate = Instant.parse("2026-05-24T15:54:33Z");
        TestDataSetEntity entity = new TestDataSetEntity().setId(1L)
                                                          .setLabel("dataset")
                                                          .setCreationDate(creationDate)
                                                          .setRetired(false);
        entity.getValues()
              .add(new TestDataEntryEntity().setTestDataSet(entity)
                                            .setKey("mail")
                                            .setValue("me@example.com"));

        TestDataSet domain = mapper.toDomain(entity);
        assertEquals(creationDate, domain.creationDate());
    }

    @Test
    @DisplayName("To Domain Should Map Test Data Set Entity (values)")
    void toDomain_ShouldMapTestDataSetEntity_Values() {
        Instant creationDate = Instant.parse("2026-05-24T15:54:33Z");
        TestDataSetEntity entity = new TestDataSetEntity().setId(1L)
                                                          .setLabel("dataset")
                                                          .setCreationDate(creationDate)
                                                          .setRetired(false);
        entity.getValues()
              .add(new TestDataEntryEntity().setTestDataSet(entity)
                                            .setKey("mail")
                                            .setValue("me@example.com"));

        TestDataSet domain = mapper.toDomain(entity);
        assertEquals(List.of(new TestDataEntry("mail", "me@example.com")), domain.values());
    }

}

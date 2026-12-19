package io.github.yaforster.trails.adapter.mysql.testplan.mapper;

import io.github.yaforster.trails.adapter.mysql.testplan.entity.ActionEntity;
import io.github.yaforster.trails.adapter.mysql.testplan.entity.TestPlanEntity;
import io.github.yaforster.trails.adapter.mysql.testplan.mapper.detail.ActionEntityMapper;
import io.github.yaforster.trails.core.data.TestPlan;
import io.github.yaforster.trails.core.definition.TestPlanDefinition;
import io.github.yaforster.trails.core.persisted.PersistedTestPlan;
import io.github.yaforster.trails.core.test.Action;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

class TestPlanEntityMapperTest {

    private final ActionEntityMapper actionMapper = Mockito.mock(ActionEntityMapper.class);
    private final TestPlanEntityMapper testPlanEntityMapper = new TestPlanEntityMapper(actionMapper);

    @Test
    @DisplayName("From Entity Should Map Test Plan Entity To Test Plan (result)")
    void fromEntity_ShouldMapTestPlanEntityToTestPlan_ResultPresent() {
        ActionEntity actionEntity = new ActionEntity().setId(10L)
                                                      .setLabel("action")
                                                      .setNextActions(List.of(2L, 3L));
        TestPlanEntity testPlanEntity = new TestPlanEntity().setId(9L)
                                                            .setApplicationId(1L)
                                                            .setStageId(2L)
                                                            .setLabel("plan")
                                                            .setTestSteps(List.of(actionEntity));

        Action mockAction = Mockito.mock(Action.class);
        when(actionMapper.fromEntity(actionEntity)).thenReturn(mockAction);

        TestPlan result = testPlanEntityMapper.fromEntity(testPlanEntity);
        assertNotNull(result);
    }

    @Test
    @DisplayName("From Entity Should Map Test Plan Entity To Test Plan (id)")
    void fromEntity_ShouldMapTestPlanEntityToTestPlan_Id() {
        ActionEntity actionEntity = new ActionEntity().setId(10L)
                                                      .setLabel("action")
                                                      .setNextActions(List.of(2L, 3L));
        TestPlanEntity testPlanEntity = new TestPlanEntity().setId(9L)
                                                            .setApplicationId(1L)
                                                            .setStageId(2L)
                                                            .setLabel("plan")
                                                            .setTestSteps(List.of(actionEntity));

        Action mockAction = Mockito.mock(Action.class);
        when(actionMapper.fromEntity(actionEntity)).thenReturn(mockAction);

        TestPlan result = testPlanEntityMapper.fromEntity(testPlanEntity);
        assertEquals(testPlanEntity.getId(), result.getId());
    }

    @Test
    @DisplayName("From Entity Should Map Test Plan Entity To Test Plan (application id)")
    void fromEntity_ShouldMapTestPlanEntityToTestPlan_ApplicationID() {
        ActionEntity actionEntity = new ActionEntity().setId(10L)
                                                      .setLabel("action")
                                                      .setNextActions(List.of(2L, 3L));
        TestPlanEntity testPlanEntity = new TestPlanEntity().setId(9L)
                                                            .setApplicationId(1L)
                                                            .setStageId(2L)
                                                            .setLabel("plan")
                                                            .setTestSteps(List.of(actionEntity));

        Action mockAction = Mockito.mock(Action.class);
        when(actionMapper.fromEntity(actionEntity)).thenReturn(mockAction);

        TestPlan result = testPlanEntityMapper.fromEntity(testPlanEntity);
        assertEquals(testPlanEntity.getApplicationId(), result.getApplicationID());
    }

    @Test
    @DisplayName("From Entity Should Map Test Plan Entity To Test Plan (stage id)")
    void fromEntity_ShouldMapTestPlanEntityToTestPlan_StageID() {
        ActionEntity actionEntity = new ActionEntity().setId(10L)
                                                      .setLabel("action")
                                                      .setNextActions(List.of(2L, 3L));
        TestPlanEntity testPlanEntity = new TestPlanEntity().setId(9L)
                                                            .setApplicationId(1L)
                                                            .setStageId(2L)
                                                            .setLabel("plan")
                                                            .setTestSteps(List.of(actionEntity));

        Action mockAction = Mockito.mock(Action.class);
        when(actionMapper.fromEntity(actionEntity)).thenReturn(mockAction);

        TestPlan result = testPlanEntityMapper.fromEntity(testPlanEntity);
        assertEquals(testPlanEntity.getStageId(), result.getStageID());
    }

    @Test
    @DisplayName("From Entity Should Map Test Plan Entity To Test Plan (label)")
    void fromEntity_ShouldMapTestPlanEntityToTestPlan_Label() {
        ActionEntity actionEntity = new ActionEntity().setId(10L)
                                                      .setLabel("action")
                                                      .setNextActions(List.of(2L, 3L));
        TestPlanEntity testPlanEntity = new TestPlanEntity().setId(9L)
                                                            .setApplicationId(1L)
                                                            .setStageId(2L)
                                                            .setLabel("plan")
                                                            .setTestSteps(List.of(actionEntity));

        Action mockAction = Mockito.mock(Action.class);
        when(actionMapper.fromEntity(actionEntity)).thenReturn(mockAction);

        TestPlan result = testPlanEntityMapper.fromEntity(testPlanEntity);
        assertEquals(testPlanEntity.getLabel(), result.getLabel());
    }

    @Test
    @DisplayName("From Entity Should Map Test Plan Entity To Test Plan (actions)")
    void fromEntity_ShouldMapTestPlanEntityToTestPlan_ActionsPresent() {
        ActionEntity actionEntity = new ActionEntity().setId(10L)
                                                      .setLabel("action")
                                                      .setNextActions(List.of(2L, 3L));
        TestPlanEntity testPlanEntity = new TestPlanEntity().setId(9L)
                                                            .setApplicationId(1L)
                                                            .setStageId(2L)
                                                            .setLabel("plan")
                                                            .setTestSteps(List.of(actionEntity));

        Action mockAction = Mockito.mock(Action.class);
        when(actionMapper.fromEntity(actionEntity)).thenReturn(mockAction);

        TestPlan result = testPlanEntityMapper.fromEntity(testPlanEntity);
        assertNotNull(result.getActions());
    }

    @Test
    @DisplayName("From Entity Should Map Test Plan Entity To Test Plan (actions size)")
    void fromEntity_ShouldMapTestPlanEntityToTestPlan_Actionssize() {
        ActionEntity actionEntity = new ActionEntity().setId(10L)
                                                      .setLabel("action")
                                                      .setNextActions(List.of(2L, 3L));
        TestPlanEntity testPlanEntity = new TestPlanEntity().setId(9L)
                                                            .setApplicationId(1L)
                                                            .setStageId(2L)
                                                            .setLabel("plan")
                                                            .setTestSteps(List.of(actionEntity));

        Action mockAction = Mockito.mock(Action.class);
        when(actionMapper.fromEntity(actionEntity)).thenReturn(mockAction);

        TestPlan result = testPlanEntityMapper.fromEntity(testPlanEntity);
        assertEquals(1, result.getActions()
                              .size());
    }

    @Test
    @DisplayName("From Entity Should Map Test Plan Entity To Test Plan (actions)")
    void fromEntity_ShouldMapTestPlanEntityToTestPlan_Actions() {
        ActionEntity actionEntity = new ActionEntity().setId(10L)
                                                      .setLabel("action")
                                                      .setNextActions(List.of(2L, 3L));
        TestPlanEntity testPlanEntity = new TestPlanEntity().setId(9L)
                                                            .setApplicationId(1L)
                                                            .setStageId(2L)
                                                            .setLabel("plan")
                                                            .setTestSteps(List.of(actionEntity));

        Action mockAction = Mockito.mock(Action.class);
        when(actionMapper.fromEntity(actionEntity)).thenReturn(mockAction);

        TestPlan result = testPlanEntityMapper.fromEntity(testPlanEntity);
        assertEquals(mockAction, result.getActions()
                                       .get(0));
    }

    @Test
    @DisplayName("From Entity Should Handle Empty Test Steps (result)")
    void fromEntity_ShouldHandleEmptyTestSteps_ResultPresent() {
        TestPlanEntity emptyTestStepsEntity = new TestPlanEntity().setId(9L)
                                                                  .setApplicationId(1L)
                                                                  .setStageId(2L)
                                                                  .setLabel("plan")
                                                                  .setTestSteps(List.of());

        TestPlan result = testPlanEntityMapper.fromEntity(emptyTestStepsEntity);
        assertNotNull(result);
    }

    @Test
    @DisplayName("From Entity Should Handle Empty Test Steps (id)")
    void fromEntity_ShouldHandleEmptyTestSteps_Id() {
        TestPlanEntity emptyTestStepsEntity = new TestPlanEntity().setId(9L)
                                                                  .setApplicationId(1L)
                                                                  .setStageId(2L)
                                                                  .setLabel("plan")
                                                                  .setTestSteps(List.of());

        TestPlan result = testPlanEntityMapper.fromEntity(emptyTestStepsEntity);
        assertEquals(emptyTestStepsEntity.getId(), result.getId());
    }

    @Test
    @DisplayName("From Entity Should Handle Empty Test Steps (application id)")
    void fromEntity_ShouldHandleEmptyTestSteps_ApplicationID() {
        TestPlanEntity emptyTestStepsEntity = new TestPlanEntity().setId(9L)
                                                                  .setApplicationId(1L)
                                                                  .setStageId(2L)
                                                                  .setLabel("plan")
                                                                  .setTestSteps(List.of());

        TestPlan result = testPlanEntityMapper.fromEntity(emptyTestStepsEntity);
        assertEquals(emptyTestStepsEntity.getApplicationId(), result.getApplicationID());
    }

    @Test
    @DisplayName("From Entity Should Handle Empty Test Steps (stage id)")
    void fromEntity_ShouldHandleEmptyTestSteps_StageID() {
        TestPlanEntity emptyTestStepsEntity = new TestPlanEntity().setId(9L)
                                                                  .setApplicationId(1L)
                                                                  .setStageId(2L)
                                                                  .setLabel("plan")
                                                                  .setTestSteps(List.of());

        TestPlan result = testPlanEntityMapper.fromEntity(emptyTestStepsEntity);
        assertEquals(emptyTestStepsEntity.getStageId(), result.getStageID());
    }

    @Test
    @DisplayName("From Entity Should Handle Empty Test Steps (label)")
    void fromEntity_ShouldHandleEmptyTestSteps_Label() {
        TestPlanEntity emptyTestStepsEntity = new TestPlanEntity().setId(9L)
                                                                  .setApplicationId(1L)
                                                                  .setStageId(2L)
                                                                  .setLabel("plan")
                                                                  .setTestSteps(List.of());

        TestPlan result = testPlanEntityMapper.fromEntity(emptyTestStepsEntity);
        assertEquals(emptyTestStepsEntity.getLabel(), result.getLabel());
    }

    @Test
    @DisplayName("From Entity Should Handle Empty Test Steps (actions)")
    void fromEntity_ShouldHandleEmptyTestSteps_ActionsPresent() {
        TestPlanEntity emptyTestStepsEntity = new TestPlanEntity().setId(9L)
                                                                  .setApplicationId(1L)
                                                                  .setStageId(2L)
                                                                  .setLabel("plan")
                                                                  .setTestSteps(List.of());

        TestPlan result = testPlanEntityMapper.fromEntity(emptyTestStepsEntity);
        assertNotNull(result.getActions());
    }

    @Test
    @DisplayName("From Entity Should Handle Empty Test Steps (actions size)")
    void fromEntity_ShouldHandleEmptyTestSteps_Actionssize() {
        TestPlanEntity emptyTestStepsEntity = new TestPlanEntity().setId(9L)
                                                                  .setApplicationId(1L)
                                                                  .setStageId(2L)
                                                                  .setLabel("plan")
                                                                  .setTestSteps(List.of());

        TestPlan result = testPlanEntityMapper.fromEntity(emptyTestStepsEntity);
        assertEquals(0, result.getActions()
                              .size());
    }

    @Test
    @DisplayName("From Entity Should Throw When Test Steps Are Null")
    void fromEntity_ShouldThrowWhenTestStepsAreNull() {
        TestPlanEntity nullTestStepsEntity = new TestPlanEntity();
        nullTestStepsEntity.setTestSteps(null);

        assertThrows(NullPointerException.class, () -> testPlanEntityMapper.fromEntity(nullTestStepsEntity));
    }

    @Test
    @DisplayName("To Entity Should Map Test Plan To Test Plan Entity (result)")
    void toEntity_ShouldMapTestPlanToTestPlanEntity_ResultPresent() {
        Action action1 = Mockito.mock(Action.class);
        Action action2 = Mockito.mock(Action.class);
        TestPlan testPlan = new TestPlan(9L, 1L, 2L, "plan", List.of(action1, action2));

        ActionEntity actionEntity1 = new ActionEntity().setId(10L)
                                                       .setLabel("action")
                                                       .setNextActions(List.of(2L, 3L));
        ActionEntity actionEntity2 = new ActionEntity().setId(10L)
                                                       .setLabel("action")
                                                       .setNextActions(List.of(2L, 3L));
        when(actionMapper.toEntity(action1, testPlan.getApplicationID(), testPlan.getStageID())).thenReturn(
                actionEntity1);
        when(actionMapper.toEntity(action2, testPlan.getApplicationID(), testPlan.getStageID())).thenReturn(
                actionEntity2);

        TestPlanEntity result = testPlanEntityMapper.toEntity(testPlan);
        assertNotNull(result);
    }

    @Test
    @DisplayName("To Entity Should Map Test Plan To Test Plan Entity (id)")
    void toEntity_ShouldMapTestPlanToTestPlanEntity_IdAbsent() {
        Action action1 = Mockito.mock(Action.class);
        Action action2 = Mockito.mock(Action.class);
        TestPlan testPlan = new TestPlan(9L, 1L, 2L, "plan", List.of(action1, action2));

        ActionEntity actionEntity1 = new ActionEntity().setId(10L)
                                                       .setLabel("action")
                                                       .setNextActions(List.of(2L, 3L));
        ActionEntity actionEntity2 = new ActionEntity().setId(10L)
                                                       .setLabel("action")
                                                       .setNextActions(List.of(2L, 3L));
        when(actionMapper.toEntity(action1, testPlan.getApplicationID(), testPlan.getStageID())).thenReturn(
                actionEntity1);
        when(actionMapper.toEntity(action2, testPlan.getApplicationID(), testPlan.getStageID())).thenReturn(
                actionEntity2);

        TestPlanEntity result = testPlanEntityMapper.toEntity(testPlan);
        assertNull(result.getId());
    }

    @Test
    @DisplayName("To Entity Should Map Test Plan To Test Plan Entity (application id)")
    void toEntity_ShouldMapTestPlanToTestPlanEntity_ApplicationId() {
        Action action1 = Mockito.mock(Action.class);
        Action action2 = Mockito.mock(Action.class);
        TestPlan testPlan = new TestPlan(9L, 1L, 2L, "plan", List.of(action1, action2));

        ActionEntity actionEntity1 = new ActionEntity().setId(10L)
                                                       .setLabel("action")
                                                       .setNextActions(List.of(2L, 3L));
        ActionEntity actionEntity2 = new ActionEntity().setId(10L)
                                                       .setLabel("action")
                                                       .setNextActions(List.of(2L, 3L));
        when(actionMapper.toEntity(action1, testPlan.getApplicationID(), testPlan.getStageID())).thenReturn(
                actionEntity1);
        when(actionMapper.toEntity(action2, testPlan.getApplicationID(), testPlan.getStageID())).thenReturn(
                actionEntity2);

        TestPlanEntity result = testPlanEntityMapper.toEntity(testPlan);
        assertEquals(testPlan.getApplicationID(), result.getApplicationId());
    }

    @Test
    @DisplayName("To Entity Should Map Test Plan To Test Plan Entity (stage id)")
    void toEntity_ShouldMapTestPlanToTestPlanEntity_StageId() {
        Action action1 = Mockito.mock(Action.class);
        Action action2 = Mockito.mock(Action.class);
        TestPlan testPlan = new TestPlan(9L, 1L, 2L, "plan", List.of(action1, action2));

        ActionEntity actionEntity1 = new ActionEntity().setId(10L)
                                                       .setLabel("action")
                                                       .setNextActions(List.of(2L, 3L));
        ActionEntity actionEntity2 = new ActionEntity().setId(10L)
                                                       .setLabel("action")
                                                       .setNextActions(List.of(2L, 3L));
        when(actionMapper.toEntity(action1, testPlan.getApplicationID(), testPlan.getStageID())).thenReturn(
                actionEntity1);
        when(actionMapper.toEntity(action2, testPlan.getApplicationID(), testPlan.getStageID())).thenReturn(
                actionEntity2);

        TestPlanEntity result = testPlanEntityMapper.toEntity(testPlan);
        assertEquals(testPlan.getStageID(), result.getStageId());
    }

    @Test
    @DisplayName("To Entity Should Map Test Plan To Test Plan Entity (label)")
    void toEntity_ShouldMapTestPlanToTestPlanEntity_Label() {
        Action action1 = Mockito.mock(Action.class);
        Action action2 = Mockito.mock(Action.class);
        TestPlan testPlan = new TestPlan(9L, 1L, 2L, "plan", List.of(action1, action2));

        ActionEntity actionEntity1 = new ActionEntity().setId(10L)
                                                       .setLabel("action")
                                                       .setNextActions(List.of(2L, 3L));
        ActionEntity actionEntity2 = new ActionEntity().setId(10L)
                                                       .setLabel("action")
                                                       .setNextActions(List.of(2L, 3L));
        when(actionMapper.toEntity(action1, testPlan.getApplicationID(), testPlan.getStageID())).thenReturn(
                actionEntity1);
        when(actionMapper.toEntity(action2, testPlan.getApplicationID(), testPlan.getStageID())).thenReturn(
                actionEntity2);

        TestPlanEntity result = testPlanEntityMapper.toEntity(testPlan);
        assertEquals(testPlan.getLabel(), result.getLabel());
    }

    @Test
    @DisplayName("To Entity Should Map Test Plan To Test Plan Entity (test steps)")
    void toEntity_ShouldMapTestPlanToTestPlanEntity_TestStepsPresent() {
        Action action1 = Mockito.mock(Action.class);
        Action action2 = Mockito.mock(Action.class);
        TestPlan testPlan = new TestPlan(9L, 1L, 2L, "plan", List.of(action1, action2));

        ActionEntity actionEntity1 = new ActionEntity().setId(10L)
                                                       .setLabel("action")
                                                       .setNextActions(List.of(2L, 3L));
        ActionEntity actionEntity2 = new ActionEntity().setId(10L)
                                                       .setLabel("action")
                                                       .setNextActions(List.of(2L, 3L));
        when(actionMapper.toEntity(action1, testPlan.getApplicationID(), testPlan.getStageID())).thenReturn(
                actionEntity1);
        when(actionMapper.toEntity(action2, testPlan.getApplicationID(), testPlan.getStageID())).thenReturn(
                actionEntity2);

        TestPlanEntity result = testPlanEntityMapper.toEntity(testPlan);
        assertNotNull(result.getTestSteps());
    }

    @Test
    @DisplayName("To Entity Should Map Test Plan To Test Plan Entity (test steps size)")
    void toEntity_ShouldMapTestPlanToTestPlanEntity_TestStepssize() {
        Action action1 = Mockito.mock(Action.class);
        Action action2 = Mockito.mock(Action.class);
        TestPlan testPlan = new TestPlan(9L, 1L, 2L, "plan", List.of(action1, action2));

        ActionEntity actionEntity1 = new ActionEntity().setId(10L)
                                                       .setLabel("action")
                                                       .setNextActions(List.of(2L, 3L));
        ActionEntity actionEntity2 = new ActionEntity().setId(10L)
                                                       .setLabel("action")
                                                       .setNextActions(List.of(2L, 3L));
        when(actionMapper.toEntity(action1, testPlan.getApplicationID(), testPlan.getStageID())).thenReturn(
                actionEntity1);
        when(actionMapper.toEntity(action2, testPlan.getApplicationID(), testPlan.getStageID())).thenReturn(
                actionEntity2);

        TestPlanEntity result = testPlanEntityMapper.toEntity(testPlan);
        assertEquals(2, result.getTestSteps()
                              .size());
    }

    @Test
    @DisplayName("To Entity Should Map Test Plan To Test Plan Entity (test steps)")
    void toEntity_ShouldMapTestPlanToTestPlanEntity_TestSteps() {
        Action action1 = Mockito.mock(Action.class);
        Action action2 = Mockito.mock(Action.class);
        TestPlan testPlan = new TestPlan(9L, 1L, 2L, "plan", List.of(action1, action2));

        ActionEntity actionEntity1 = new ActionEntity().setId(10L)
                                                       .setLabel("action")
                                                       .setNextActions(List.of(2L, 3L));
        ActionEntity actionEntity2 = new ActionEntity().setId(10L)
                                                       .setLabel("action")
                                                       .setNextActions(List.of(2L, 3L));
        when(actionMapper.toEntity(action1, testPlan.getApplicationID(), testPlan.getStageID())).thenReturn(
                actionEntity1);
        when(actionMapper.toEntity(action2, testPlan.getApplicationID(), testPlan.getStageID())).thenReturn(
                actionEntity2);

        TestPlanEntity result = testPlanEntityMapper.toEntity(testPlan);
        assertEquals(actionEntity1, result.getTestSteps()
                                          .get(0));
    }

    @Test
    @DisplayName("To Entity Should Map Test Plan To Test Plan Entity (test steps)")
    void toEntity_ShouldMapTestPlanToTestPlanEntity_TestSteps9() {
        Action action1 = Mockito.mock(Action.class);
        Action action2 = Mockito.mock(Action.class);
        TestPlan testPlan = new TestPlan(9L, 1L, 2L, "plan", List.of(action1, action2));

        ActionEntity actionEntity1 = new ActionEntity().setId(10L)
                                                       .setLabel("action")
                                                       .setNextActions(List.of(2L, 3L));
        ActionEntity actionEntity2 = new ActionEntity().setId(10L)
                                                       .setLabel("action")
                                                       .setNextActions(List.of(2L, 3L));
        when(actionMapper.toEntity(action1, testPlan.getApplicationID(), testPlan.getStageID())).thenReturn(
                actionEntity1);
        when(actionMapper.toEntity(action2, testPlan.getApplicationID(), testPlan.getStageID())).thenReturn(
                actionEntity2);

        TestPlanEntity result = testPlanEntityMapper.toEntity(testPlan);
        assertEquals(actionEntity2, result.getTestSteps()
                                          .get(1));
    }

    @Test
    @DisplayName("To Entity Should Map Test Plan Definition To Test Plan Entity (result)")
    void toEntity_ShouldMapTestPlanDefinitionToTestPlanEntity_ResultPresent() {
        Action action1 = Mockito.mock(Action.class);
        Action action2 = Mockito.mock(Action.class);
        TestPlanDefinition definition = new TestPlanDefinition(1L, 2L, "plan", List.of(action1, action2), List.of());

        ActionEntity actionEntity1 = new ActionEntity().setId(10L)
                                                       .setLabel("action")
                                                       .setNextActions(List.of(2L, 3L));
        ActionEntity actionEntity2 = new ActionEntity().setId(10L)
                                                       .setLabel("action")
                                                       .setNextActions(List.of(2L, 3L));
        when(actionMapper.toEntity(action1, definition.applicationID(), definition.stageID())).thenReturn(
                actionEntity1);
        when(actionMapper.toEntity(action2, definition.applicationID(), definition.stageID())).thenReturn(
                actionEntity2);

        TestPlanEntity result = testPlanEntityMapper.toEntity(definition);
        assertNotNull(result);
    }

    @Test
    @DisplayName("To Entity Should Map Test Plan Definition To Test Plan Entity (id)")
    void toEntity_ShouldMapTestPlanDefinitionToTestPlanEntity_IdAbsent() {
        Action action1 = Mockito.mock(Action.class);
        Action action2 = Mockito.mock(Action.class);
        TestPlanDefinition definition = new TestPlanDefinition(1L, 2L, "plan", List.of(action1, action2), List.of());

        ActionEntity actionEntity1 = new ActionEntity().setId(10L)
                                                       .setLabel("action")
                                                       .setNextActions(List.of(2L, 3L));
        ActionEntity actionEntity2 = new ActionEntity().setId(10L)
                                                       .setLabel("action")
                                                       .setNextActions(List.of(2L, 3L));
        when(actionMapper.toEntity(action1, definition.applicationID(), definition.stageID())).thenReturn(
                actionEntity1);
        when(actionMapper.toEntity(action2, definition.applicationID(), definition.stageID())).thenReturn(
                actionEntity2);

        TestPlanEntity result = testPlanEntityMapper.toEntity(definition);
        assertNull(result.getId());
    }

    @Test
    @DisplayName("To Entity Should Map Test Plan Definition To Test Plan Entity (application id)")
    void toEntity_ShouldMapTestPlanDefinitionToTestPlanEntity_ApplicationId() {
        Action action1 = Mockito.mock(Action.class);
        Action action2 = Mockito.mock(Action.class);
        TestPlanDefinition definition = new TestPlanDefinition(1L, 2L, "plan", List.of(action1, action2), List.of());

        ActionEntity actionEntity1 = new ActionEntity().setId(10L)
                                                       .setLabel("action")
                                                       .setNextActions(List.of(2L, 3L));
        ActionEntity actionEntity2 = new ActionEntity().setId(10L)
                                                       .setLabel("action")
                                                       .setNextActions(List.of(2L, 3L));
        when(actionMapper.toEntity(action1, definition.applicationID(), definition.stageID())).thenReturn(
                actionEntity1);
        when(actionMapper.toEntity(action2, definition.applicationID(), definition.stageID())).thenReturn(
                actionEntity2);

        TestPlanEntity result = testPlanEntityMapper.toEntity(definition);
        assertEquals(definition.applicationID(), result.getApplicationId());
    }

    @Test
    @DisplayName("To Entity Should Map Test Plan Definition To Test Plan Entity (stage id)")
    void toEntity_ShouldMapTestPlanDefinitionToTestPlanEntity_StageId() {
        Action action1 = Mockito.mock(Action.class);
        Action action2 = Mockito.mock(Action.class);
        TestPlanDefinition definition = new TestPlanDefinition(1L, 2L, "plan", List.of(action1, action2), List.of());

        ActionEntity actionEntity1 = new ActionEntity().setId(10L)
                                                       .setLabel("action")
                                                       .setNextActions(List.of(2L, 3L));
        ActionEntity actionEntity2 = new ActionEntity().setId(10L)
                                                       .setLabel("action")
                                                       .setNextActions(List.of(2L, 3L));
        when(actionMapper.toEntity(action1, definition.applicationID(), definition.stageID())).thenReturn(
                actionEntity1);
        when(actionMapper.toEntity(action2, definition.applicationID(), definition.stageID())).thenReturn(
                actionEntity2);

        TestPlanEntity result = testPlanEntityMapper.toEntity(definition);
        assertEquals(definition.stageID(), result.getStageId());
    }

    @Test
    @DisplayName("To Entity Should Map Test Plan Definition To Test Plan Entity (label)")
    void toEntity_ShouldMapTestPlanDefinitionToTestPlanEntity_Label() {
        Action action1 = Mockito.mock(Action.class);
        Action action2 = Mockito.mock(Action.class);
        TestPlanDefinition definition = new TestPlanDefinition(1L, 2L, "plan", List.of(action1, action2), List.of());

        ActionEntity actionEntity1 = new ActionEntity().setId(10L)
                                                       .setLabel("action")
                                                       .setNextActions(List.of(2L, 3L));
        ActionEntity actionEntity2 = new ActionEntity().setId(10L)
                                                       .setLabel("action")
                                                       .setNextActions(List.of(2L, 3L));
        when(actionMapper.toEntity(action1, definition.applicationID(), definition.stageID())).thenReturn(
                actionEntity1);
        when(actionMapper.toEntity(action2, definition.applicationID(), definition.stageID())).thenReturn(
                actionEntity2);

        TestPlanEntity result = testPlanEntityMapper.toEntity(definition);
        assertEquals(definition.label(), result.getLabel());
    }

    @Test
    @DisplayName("To Entity Should Map Test Plan Definition To Test Plan Entity (test steps)")
    void toEntity_ShouldMapTestPlanDefinitionToTestPlanEntity_TestStepsPresent() {
        Action action1 = Mockito.mock(Action.class);
        Action action2 = Mockito.mock(Action.class);
        TestPlanDefinition definition = new TestPlanDefinition(1L, 2L, "plan", List.of(action1, action2), List.of());

        ActionEntity actionEntity1 = new ActionEntity().setId(10L)
                                                       .setLabel("action")
                                                       .setNextActions(List.of(2L, 3L));
        ActionEntity actionEntity2 = new ActionEntity().setId(10L)
                                                       .setLabel("action")
                                                       .setNextActions(List.of(2L, 3L));
        when(actionMapper.toEntity(action1, definition.applicationID(), definition.stageID())).thenReturn(
                actionEntity1);
        when(actionMapper.toEntity(action2, definition.applicationID(), definition.stageID())).thenReturn(
                actionEntity2);

        TestPlanEntity result = testPlanEntityMapper.toEntity(definition);
        assertNotNull(result.getTestSteps());
    }

    @Test
    @DisplayName("To Entity Should Map Test Plan Definition To Test Plan Entity (test steps size)")
    void toEntity_ShouldMapTestPlanDefinitionToTestPlanEntity_TestStepssize() {
        Action action1 = Mockito.mock(Action.class);
        Action action2 = Mockito.mock(Action.class);
        TestPlanDefinition definition = new TestPlanDefinition(1L, 2L, "plan", List.of(action1, action2), List.of());

        ActionEntity actionEntity1 = new ActionEntity().setId(10L)
                                                       .setLabel("action")
                                                       .setNextActions(List.of(2L, 3L));
        ActionEntity actionEntity2 = new ActionEntity().setId(10L)
                                                       .setLabel("action")
                                                       .setNextActions(List.of(2L, 3L));
        when(actionMapper.toEntity(action1, definition.applicationID(), definition.stageID())).thenReturn(
                actionEntity1);
        when(actionMapper.toEntity(action2, definition.applicationID(), definition.stageID())).thenReturn(
                actionEntity2);

        TestPlanEntity result = testPlanEntityMapper.toEntity(definition);
        assertEquals(2, result.getTestSteps()
                              .size());
    }

    @Test
    @DisplayName("To Entity Should Map Test Plan Definition To Test Plan Entity (test steps)")
    void toEntity_ShouldMapTestPlanDefinitionToTestPlanEntity_TestSteps() {
        Action action1 = Mockito.mock(Action.class);
        Action action2 = Mockito.mock(Action.class);
        TestPlanDefinition definition = new TestPlanDefinition(1L, 2L, "plan", List.of(action1, action2), List.of());

        ActionEntity actionEntity1 = new ActionEntity().setId(10L)
                                                       .setLabel("action")
                                                       .setNextActions(List.of(2L, 3L));
        ActionEntity actionEntity2 = new ActionEntity().setId(10L)
                                                       .setLabel("action")
                                                       .setNextActions(List.of(2L, 3L));
        when(actionMapper.toEntity(action1, definition.applicationID(), definition.stageID())).thenReturn(
                actionEntity1);
        when(actionMapper.toEntity(action2, definition.applicationID(), definition.stageID())).thenReturn(
                actionEntity2);

        TestPlanEntity result = testPlanEntityMapper.toEntity(definition);
        assertEquals(actionEntity1, result.getTestSteps()
                                          .get(0));
    }

    @Test
    @DisplayName("To Entity Should Map Test Plan Definition To Test Plan Entity (test steps)")
    void toEntity_ShouldMapTestPlanDefinitionToTestPlanEntity_TestSteps9() {
        Action action1 = Mockito.mock(Action.class);
        Action action2 = Mockito.mock(Action.class);
        TestPlanDefinition definition = new TestPlanDefinition(1L, 2L, "plan", List.of(action1, action2), List.of());

        ActionEntity actionEntity1 = new ActionEntity().setId(10L)
                                                       .setLabel("action")
                                                       .setNextActions(List.of(2L, 3L));
        ActionEntity actionEntity2 = new ActionEntity().setId(10L)
                                                       .setLabel("action")
                                                       .setNextActions(List.of(2L, 3L));
        when(actionMapper.toEntity(action1, definition.applicationID(), definition.stageID())).thenReturn(
                actionEntity1);
        when(actionMapper.toEntity(action2, definition.applicationID(), definition.stageID())).thenReturn(
                actionEntity2);

        TestPlanEntity result = testPlanEntityMapper.toEntity(definition);
        assertEquals(actionEntity2, result.getTestSteps()
                                          .get(1));
    }

    @Test
    @DisplayName("Map Entity To Persisted Test Plan Should Map Fields (result)")
    void mapEntityToPersistedTestPlan_ShouldMapFields_ResultPresent() {
        TestPlanEntity entity = new TestPlanEntity().setId(9L)
                                                    .setApplicationId(1L)
                                                    .setStageId(2L)
                                                    .setLabel("plan")
                                                    .setTestSteps(List.of());

        PersistedTestPlan result = testPlanEntityMapper.mapEntityToPersistedTestPlan(entity);
        assertNotNull(result);
    }

    @Test
    @DisplayName("Map Entity To Persisted Test Plan Should Map Fields (id)")
    void mapEntityToPersistedTestPlan_ShouldMapFields_Id() {
        TestPlanEntity entity = new TestPlanEntity().setId(9L)
                                                    .setApplicationId(1L)
                                                    .setStageId(2L)
                                                    .setLabel("plan")
                                                    .setTestSteps(List.of());

        PersistedTestPlan result = testPlanEntityMapper.mapEntityToPersistedTestPlan(entity);
        assertEquals(entity.getId(), result.id());
    }

    @Test
    @DisplayName("Map Entity To Persisted Test Plan Should Map Fields (application id)")
    void mapEntityToPersistedTestPlan_ShouldMapFields_ApplicationID() {
        TestPlanEntity entity = new TestPlanEntity().setId(9L)
                                                    .setApplicationId(1L)
                                                    .setStageId(2L)
                                                    .setLabel("plan")
                                                    .setTestSteps(List.of());

        PersistedTestPlan result = testPlanEntityMapper.mapEntityToPersistedTestPlan(entity);
        assertEquals(entity.getApplicationId(), result.applicationID());
    }

    @Test
    @DisplayName("Map Entity To Persisted Test Plan Should Map Fields (stage id)")
    void mapEntityToPersistedTestPlan_ShouldMapFields_StageID() {
        TestPlanEntity entity = new TestPlanEntity().setId(9L)
                                                    .setApplicationId(1L)
                                                    .setStageId(2L)
                                                    .setLabel("plan")
                                                    .setTestSteps(List.of());

        PersistedTestPlan result = testPlanEntityMapper.mapEntityToPersistedTestPlan(entity);
        assertEquals(entity.getStageId(), result.stageID());
    }

    @Test
    @DisplayName("Map Entity To Persisted Test Plan Should Map Fields (label)")
    void mapEntityToPersistedTestPlan_ShouldMapFields_Label() {
        TestPlanEntity entity = new TestPlanEntity().setId(9L)
                                                    .setApplicationId(1L)
                                                    .setStageId(2L)
                                                    .setLabel("plan")
                                                    .setTestSteps(List.of());

        PersistedTestPlan result = testPlanEntityMapper.mapEntityToPersistedTestPlan(entity);
        assertEquals(entity.getLabel(), result.label());
    }

}

package io.github.yaforster.trails.adapter.mysql.testplan;

import io.github.yaforster.trails.adapter.mysql.testplan.entity.ActionEntity;
import io.github.yaforster.trails.adapter.mysql.testplan.entity.TestPlanEntity;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TestPlanActionReferenceResolverTest {

    private final TestPlanActionReferenceResolver resolver = new TestPlanActionReferenceResolver();

    @Test
    @DisplayName("Resolve References Should Replace Definition References With Persisted Action IDs (test plan id)")
    void resolveReferences_ShouldReplaceDefinitionReferencesWithPersistedActionIds_TestPlanId() {
        ActionEntity firstAction = new ActionEntity().setId(100L)
                                                     .setActionId(10L)
                                                     .setNextActions(List.of(20L, 30L));
        ActionEntity secondAction = new ActionEntity().setId(200L)
                                                      .setActionId(20L)
                                                      .setNextActions(List.of());
        ActionEntity thirdAction = new ActionEntity().setId(300L)
                                                     .setActionId(30L)
                                                     .setNextActions(null);
        TestPlanEntity testPlan = new TestPlanEntity().setId(900L)
                                                      .setTestSteps(List.of(firstAction, secondAction, thirdAction));

        resolver.resolveReferences(testPlan);
        assertEquals(900L, firstAction.getTestPlanId());
    }

    @Test
    @DisplayName("Resolve References Should Replace Definition References With Persisted Action IDs (test plan id)")
    void resolveReferences_ShouldReplaceDefinitionReferencesWithPersistedActionIds_TestPlanId2() {
        ActionEntity firstAction = new ActionEntity().setId(100L)
                                                     .setActionId(10L)
                                                     .setNextActions(List.of(20L, 30L));
        ActionEntity secondAction = new ActionEntity().setId(200L)
                                                      .setActionId(20L)
                                                      .setNextActions(List.of());
        ActionEntity thirdAction = new ActionEntity().setId(300L)
                                                     .setActionId(30L)
                                                     .setNextActions(null);
        TestPlanEntity testPlan = new TestPlanEntity().setId(900L)
                                                      .setTestSteps(List.of(firstAction, secondAction, thirdAction));

        resolver.resolveReferences(testPlan);
        assertEquals(900L, secondAction.getTestPlanId());
    }

    @Test
    @DisplayName("Resolve References Should Replace Definition References With Persisted Action IDs (test plan id)")
    void resolveReferences_ShouldReplaceDefinitionReferencesWithPersistedActionIds_TestPlanId3() {
        ActionEntity firstAction = new ActionEntity().setId(100L)
                                                     .setActionId(10L)
                                                     .setNextActions(List.of(20L, 30L));
        ActionEntity secondAction = new ActionEntity().setId(200L)
                                                      .setActionId(20L)
                                                      .setNextActions(List.of());
        ActionEntity thirdAction = new ActionEntity().setId(300L)
                                                     .setActionId(30L)
                                                     .setNextActions(null);
        TestPlanEntity testPlan = new TestPlanEntity().setId(900L)
                                                      .setTestSteps(List.of(firstAction, secondAction, thirdAction));

        resolver.resolveReferences(testPlan);
        assertEquals(900L, thirdAction.getTestPlanId());
    }

    @Test
    @DisplayName("Resolve References Should Replace Definition References With Persisted Action IDs (next actions)")
    void resolveReferences_ShouldReplaceDefinitionReferencesWithPersistedActionIds_NextActions() {
        ActionEntity firstAction = new ActionEntity().setId(100L)
                                                     .setActionId(10L)
                                                     .setNextActions(List.of(20L, 30L));
        ActionEntity secondAction = new ActionEntity().setId(200L)
                                                      .setActionId(20L)
                                                      .setNextActions(List.of());
        ActionEntity thirdAction = new ActionEntity().setId(300L)
                                                     .setActionId(30L)
                                                     .setNextActions(null);
        TestPlanEntity testPlan = new TestPlanEntity().setId(900L)
                                                      .setTestSteps(List.of(firstAction, secondAction, thirdAction));

        resolver.resolveReferences(testPlan);
        assertEquals(List.of(200L, 300L), firstAction.getNextActions());
    }

    @Test
    @DisplayName("Resolve References Should Replace Definition References With Persisted Action IDs (next actions)")
    void resolveReferences_ShouldReplaceDefinitionReferencesWithPersistedActionIds_NextActions5() {
        ActionEntity firstAction = new ActionEntity().setId(100L)
                                                     .setActionId(10L)
                                                     .setNextActions(List.of(20L, 30L));
        ActionEntity secondAction = new ActionEntity().setId(200L)
                                                      .setActionId(20L)
                                                      .setNextActions(List.of());
        ActionEntity thirdAction = new ActionEntity().setId(300L)
                                                     .setActionId(30L)
                                                     .setNextActions(null);
        TestPlanEntity testPlan = new TestPlanEntity().setId(900L)
                                                      .setTestSteps(List.of(firstAction, secondAction, thirdAction));

        resolver.resolveReferences(testPlan);
        assertEquals(List.of(), secondAction.getNextActions());
    }

    @Test
    @DisplayName("Resolve References Should Replace Definition References With Persisted Action IDs (next actions)")
    void resolveReferences_ShouldReplaceDefinitionReferencesWithPersistedActionIds_NextActions6() {
        ActionEntity firstAction = new ActionEntity().setId(100L)
                                                     .setActionId(10L)
                                                     .setNextActions(List.of(20L, 30L));
        ActionEntity secondAction = new ActionEntity().setId(200L)
                                                      .setActionId(20L)
                                                      .setNextActions(List.of());
        ActionEntity thirdAction = new ActionEntity().setId(300L)
                                                     .setActionId(30L)
                                                     .setNextActions(null);
        TestPlanEntity testPlan = new TestPlanEntity().setId(900L)
                                                      .setTestSteps(List.of(firstAction, secondAction, thirdAction));

        resolver.resolveReferences(testPlan);
        assertEquals(List.of(), thirdAction.getNextActions());
    }

    @Test
    @DisplayName("Resolve References Should Throw When Action Reference ID Is Missing")
    void resolveReferences_ShouldThrow_WhenActionReferenceIdIsMissing() {
        TestPlanEntity testPlan = new TestPlanEntity().setTestSteps(List.of(new ActionEntity().setId(100L)
                                                                                              .setActionId(null)
                                                                                              .setNextActions(
                                                                                                      List.of())));

        IllegalStateException exception = assertThrows(IllegalStateException.class,
                () -> resolver.resolveReferences(testPlan));

        assertEquals("Action referenceID must be set when storing a test plan", exception.getMessage());
    }

    @Test
    @DisplayName("Resolve References Should Throw When Next Action Reference Is Unknown")
    void resolveReferences_ShouldThrow_WhenNextActionReferenceIsUnknown() {
        TestPlanEntity testPlan = new TestPlanEntity().setTestSteps(List.of(new ActionEntity().setId(100L)
                                                                                              .setActionId(10L)
                                                                                              .setNextActions(
                                                                                                      List.of(999L))));

        IllegalStateException exception = assertThrows(IllegalStateException.class,
                () -> resolver.resolveReferences(testPlan));

        assertEquals("Unknown next action referenceID: 999", exception.getMessage());
    }

}

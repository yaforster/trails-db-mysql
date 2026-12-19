package io.github.yaforster.trails.adapter.mysql.testplan.promotion;

import io.github.yaforster.trails.adapter.mysql.testplan.TestPlanPromotionService;
import io.github.yaforster.trails.adapter.mysql.testplan.TestPlanCopy;
import io.github.yaforster.trails.adapter.mysql.testplan.entity.instruction.EnvInstructionEntity;
import io.github.yaforster.trails.adapter.mysql.testplan.entity.instruction.FixedValueEntity;
import io.github.yaforster.trails.adapter.mysql.testplan.entity.instruction.RandomValueInstructionEntity;
import io.github.yaforster.trails.adapter.mysql.testplan.entity.instruction.RelativeDateInstructionEntity;
import io.github.yaforster.trails.adapter.mysql.testplan.entity.instruction.TestDataValueInstructionEntity;
import io.github.yaforster.trails.adapter.mysql.testplan.entity.instruction.TimeStampInstructionEntity;
import io.github.yaforster.trails.adapter.mysql.testplan.entity.instruction.ValueComputationInstructionEntity;

import io.github.yaforster.trails.adapter.mysql.testplan.entity.*;
import io.github.yaforster.trails.adapter.mysql.testplan.entity.details.*;
import io.github.yaforster.trails.app.services.ElementDatabaseService;
import io.github.yaforster.trails.core.test.action.element.ElementValueSource;
import io.github.yaforster.trails.core.test.action.browser.viewport.ViewportMove;
import io.github.yaforster.trails.core.test.action.browser.viewport.ViewportMoveDirection;
import io.github.yaforster.trails.core.test.action.browser.viewport.ViewportMoveUnit;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class TestPlanPromotionServiceTest {

    @Test
    @DisplayName("A plan is copied when target elements exist")
    void shouldCopyPlan_whenTargetElementsExist() {
        ElementDatabaseService elementDatabaseService = mock(ElementDatabaseService.class);
        ValueComputationInstructionCopyService instructionCopyService = new ValueComputationInstructionCopyService(
                List.of(new FixedValueInstructionCopyVariant()));
        ActionDetailsCopyService actionDetailsCopyService = new ActionDetailsCopyService(elementDatabaseService,
                instructionCopyService, List.of(new TypingDetailsCopyVariant()));
        TestPlanPromotionService service = new TestPlanPromotionService(actionDetailsCopyService);

        when(elementDatabaseService.findPromotionTargetElementId(
                new ElementDatabaseService.ElementPromotionTarget(1L, 30L, 3L))).thenReturn(Optional.of(40L));
        ActionEntity action = new ActionEntity().setId(100L)
                                                .setActionId(100L + 1)
                                                .setLabel("action-" + 100L)
                                                .setDetails(new TypingDetailsEntity(30L, true, 50L,
                                                        new FixedValueEntity("abc")))
                                                .setPosition(new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                                                                                 .setYCoordinatePixels(BigDecimal.TEN))
                                                .setNextActions(List.of());
        TestPlanEntity source = new TestPlanEntity().setId(9L)
                                                    .setApplicationId(1L)
                                                    .setStageId(2L)
                                                    .setLabel("plan")
                                                    .setRetired(true)
                                                    .setTestSteps(List.of(action));

        Optional<TestPlanCopy> result = service.copyToStage(source, 3L);

        assertTrue(result.isPresent());
    }

    @Test
    @DisplayName("A copied plan has no persisted ID")
    void shouldClearPlanId_whenCopying() {
        ElementDatabaseService elementDatabaseService = mock(ElementDatabaseService.class);
        ValueComputationInstructionCopyService instructionCopyService = new ValueComputationInstructionCopyService(
                List.of(new FixedValueInstructionCopyVariant()));
        ActionDetailsCopyService actionDetailsCopyService = new ActionDetailsCopyService(elementDatabaseService,
                instructionCopyService, List.of(new TypingDetailsCopyVariant()));
        TestPlanPromotionService service = new TestPlanPromotionService(actionDetailsCopyService);

        when(elementDatabaseService.findPromotionTargetElementId(
                new ElementDatabaseService.ElementPromotionTarget(1L, 30L, 3L))).thenReturn(Optional.of(40L));
        ActionEntity action = new ActionEntity().setId(100L)
                                                .setActionId(100L + 1)
                                                .setLabel("action-" + 100L)
                                                .setDetails(new TypingDetailsEntity(30L, true, 50L,
                                                        new FixedValueEntity("abc")))
                                                .setPosition(new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                                                                                 .setYCoordinatePixels(BigDecimal.TEN))
                                                .setNextActions(List.of());
        TestPlanEntity source = new TestPlanEntity().setId(9L)
                                                    .setApplicationId(1L)
                                                    .setStageId(2L)
                                                    .setLabel("plan")
                                                    .setRetired(true)
                                                    .setTestSteps(List.of(action));

        Optional<TestPlanCopy> result = service.copyToStage(source, 3L);

        TestPlanEntity copy = result.orElseThrow()
                                    .entity();
        assertNull(copy.getId());
    }

    @Test
    @DisplayName("A copied plan retains its application")
    void shouldRetainApplicationId_whenCopying() {
        ElementDatabaseService elementDatabaseService = mock(ElementDatabaseService.class);
        ValueComputationInstructionCopyService instructionCopyService = new ValueComputationInstructionCopyService(
                List.of(new FixedValueInstructionCopyVariant()));
        ActionDetailsCopyService actionDetailsCopyService = new ActionDetailsCopyService(elementDatabaseService,
                instructionCopyService, List.of(new TypingDetailsCopyVariant()));
        TestPlanPromotionService service = new TestPlanPromotionService(actionDetailsCopyService);

        when(elementDatabaseService.findPromotionTargetElementId(
                new ElementDatabaseService.ElementPromotionTarget(1L, 30L, 3L))).thenReturn(Optional.of(40L));
        ActionEntity action = new ActionEntity().setId(100L)
                                                .setActionId(100L + 1)
                                                .setLabel("action-" + 100L)
                                                .setDetails(new TypingDetailsEntity(30L, true, 50L,
                                                        new FixedValueEntity("abc")))
                                                .setPosition(new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                                                                                 .setYCoordinatePixels(BigDecimal.TEN))
                                                .setNextActions(List.of());
        TestPlanEntity source = new TestPlanEntity().setId(9L)
                                                    .setApplicationId(1L)
                                                    .setStageId(2L)
                                                    .setLabel("plan")
                                                    .setRetired(true)
                                                    .setTestSteps(List.of(action));

        Optional<TestPlanCopy> result = service.copyToStage(source, 3L);

        TestPlanEntity copy = result.orElseThrow()
                                    .entity();
        assertEquals(1L, copy.getApplicationId());
    }

    @Test
    @DisplayName("A copied plan belongs to the target stage")
    void shouldAssignTargetStage_whenCopying() {
        ElementDatabaseService elementDatabaseService = mock(ElementDatabaseService.class);
        ValueComputationInstructionCopyService instructionCopyService = new ValueComputationInstructionCopyService(
                List.of(new FixedValueInstructionCopyVariant()));
        ActionDetailsCopyService actionDetailsCopyService = new ActionDetailsCopyService(elementDatabaseService,
                instructionCopyService, List.of(new TypingDetailsCopyVariant()));
        TestPlanPromotionService service = new TestPlanPromotionService(actionDetailsCopyService);

        when(elementDatabaseService.findPromotionTargetElementId(
                new ElementDatabaseService.ElementPromotionTarget(1L, 30L, 3L))).thenReturn(Optional.of(40L));
        ActionEntity action = new ActionEntity().setId(100L)
                                                .setActionId(100L + 1)
                                                .setLabel("action-" + 100L)
                                                .setDetails(new TypingDetailsEntity(30L, true, 50L,
                                                        new FixedValueEntity("abc")))
                                                .setPosition(new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                                                                                 .setYCoordinatePixels(BigDecimal.TEN))
                                                .setNextActions(List.of());
        TestPlanEntity source = new TestPlanEntity().setId(9L)
                                                    .setApplicationId(1L)
                                                    .setStageId(2L)
                                                    .setLabel("plan")
                                                    .setRetired(true)
                                                    .setTestSteps(List.of(action));

        Optional<TestPlanCopy> result = service.copyToStage(source, 3L);

        TestPlanEntity copy = result.orElseThrow()
                                    .entity();
        assertEquals(3L, copy.getStageId());
    }

    @Test
    @DisplayName("A copied plan retains its label")
    void shouldRetainPlanLabel_whenCopying() {
        ElementDatabaseService elementDatabaseService = mock(ElementDatabaseService.class);
        ValueComputationInstructionCopyService instructionCopyService = new ValueComputationInstructionCopyService(
                List.of(new FixedValueInstructionCopyVariant()));
        ActionDetailsCopyService actionDetailsCopyService = new ActionDetailsCopyService(elementDatabaseService,
                instructionCopyService, List.of(new TypingDetailsCopyVariant()));
        TestPlanPromotionService service = new TestPlanPromotionService(actionDetailsCopyService);

        when(elementDatabaseService.findPromotionTargetElementId(
                new ElementDatabaseService.ElementPromotionTarget(1L, 30L, 3L))).thenReturn(Optional.of(40L));
        ActionEntity action = new ActionEntity().setId(100L)
                                                .setActionId(100L + 1)
                                                .setLabel("action-" + 100L)
                                                .setDetails(new TypingDetailsEntity(30L, true, 50L,
                                                        new FixedValueEntity("abc")))
                                                .setPosition(new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                                                                                 .setYCoordinatePixels(BigDecimal.TEN))
                                                .setNextActions(List.of());
        TestPlanEntity source = new TestPlanEntity().setId(9L)
                                                    .setApplicationId(1L)
                                                    .setStageId(2L)
                                                    .setLabel("plan")
                                                    .setRetired(true)
                                                    .setTestSteps(List.of(action));

        Optional<TestPlanCopy> result = service.copyToStage(source, 3L);

        TestPlanEntity copy = result.orElseThrow()
                                    .entity();
        assertEquals("plan", copy.getLabel());
    }

    @Test
    @DisplayName("A copied plan is active even when the source is retired")
    void shouldActivateCopiedPlan_whenSourceIsRetired() {
        ElementDatabaseService elementDatabaseService = mock(ElementDatabaseService.class);
        ValueComputationInstructionCopyService instructionCopyService = new ValueComputationInstructionCopyService(
                List.of(new FixedValueInstructionCopyVariant()));
        ActionDetailsCopyService actionDetailsCopyService = new ActionDetailsCopyService(elementDatabaseService,
                instructionCopyService, List.of(new TypingDetailsCopyVariant()));
        TestPlanPromotionService service = new TestPlanPromotionService(actionDetailsCopyService);

        when(elementDatabaseService.findPromotionTargetElementId(
                new ElementDatabaseService.ElementPromotionTarget(1L, 30L, 3L))).thenReturn(Optional.of(40L));
        ActionEntity action = new ActionEntity().setId(100L)
                                                .setActionId(100L + 1)
                                                .setLabel("action-" + 100L)
                                                .setDetails(new TypingDetailsEntity(30L, true, 50L,
                                                        new FixedValueEntity("abc")))
                                                .setPosition(new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                                                                                 .setYCoordinatePixels(BigDecimal.TEN))
                                                .setNextActions(List.of());
        TestPlanEntity source = new TestPlanEntity().setId(9L)
                                                    .setApplicationId(1L)
                                                    .setStageId(2L)
                                                    .setLabel("plan")
                                                    .setRetired(true)
                                                    .setTestSteps(List.of(action));

        Optional<TestPlanCopy> result = service.copyToStage(source, 3L);

        TestPlanEntity copy = result.orElseThrow()
                                    .entity();
        assertFalse(copy.isRetired());
    }

    @Test
    @DisplayName("A copied plan contains the source actions")
    void shouldCopyActions_whenCopyingPlan() {
        ElementDatabaseService elementDatabaseService = mock(ElementDatabaseService.class);
        ValueComputationInstructionCopyService instructionCopyService = new ValueComputationInstructionCopyService(
                List.of(new FixedValueInstructionCopyVariant()));
        ActionDetailsCopyService actionDetailsCopyService = new ActionDetailsCopyService(elementDatabaseService,
                instructionCopyService, List.of(new TypingDetailsCopyVariant()));
        TestPlanPromotionService service = new TestPlanPromotionService(actionDetailsCopyService);

        when(elementDatabaseService.findPromotionTargetElementId(
                new ElementDatabaseService.ElementPromotionTarget(1L, 30L, 3L))).thenReturn(Optional.of(40L));
        ActionEntity action = new ActionEntity().setId(100L)
                                                .setActionId(100L + 1)
                                                .setLabel("action-" + 100L)
                                                .setDetails(new TypingDetailsEntity(30L, true, 50L,
                                                        new FixedValueEntity("abc")))
                                                .setPosition(new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                                                                                 .setYCoordinatePixels(BigDecimal.TEN))
                                                .setNextActions(List.of());
        TestPlanEntity source = new TestPlanEntity().setId(9L)
                                                    .setApplicationId(1L)
                                                    .setStageId(2L)
                                                    .setLabel("plan")
                                                    .setRetired(true)
                                                    .setTestSteps(List.of(action));

        Optional<TestPlanCopy> result = service.copyToStage(source, 3L);

        TestPlanEntity copy = result.orElseThrow()
                                    .entity();
        assertEquals(1, copy.getTestSteps()
                            .size());
    }

    @Test
    @DisplayName("A copied action has no persisted ID")
    void shouldClearActionId_whenCopyingPlan() {
        ElementDatabaseService elementDatabaseService = mock(ElementDatabaseService.class);
        ValueComputationInstructionCopyService instructionCopyService = new ValueComputationInstructionCopyService(
                List.of(new FixedValueInstructionCopyVariant()));
        ActionDetailsCopyService actionDetailsCopyService = new ActionDetailsCopyService(elementDatabaseService,
                instructionCopyService, List.of(new TypingDetailsCopyVariant()));
        TestPlanPromotionService service = new TestPlanPromotionService(actionDetailsCopyService);

        when(elementDatabaseService.findPromotionTargetElementId(
                new ElementDatabaseService.ElementPromotionTarget(1L, 30L, 3L))).thenReturn(Optional.of(40L));
        ActionEntity action = new ActionEntity().setId(100L)
                                                .setActionId(100L + 1)
                                                .setLabel("action-" + 100L)
                                                .setDetails(new TypingDetailsEntity(30L, true, 50L,
                                                        new FixedValueEntity("abc")))
                                                .setPosition(new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                                                                                 .setYCoordinatePixels(BigDecimal.TEN))
                                                .setNextActions(List.of());
        TestPlanEntity source = new TestPlanEntity().setId(9L)
                                                    .setApplicationId(1L)
                                                    .setStageId(2L)
                                                    .setLabel("plan")
                                                    .setRetired(true)
                                                    .setTestSteps(List.of(action));

        Optional<TestPlanCopy> result = service.copyToStage(source, 3L);

        TestPlanEntity copy = result.orElseThrow()
                                    .entity();
        assertNotSame(action, copy.getTestSteps()
                                  .getFirst());
    }

    @Test
    @DisplayName("Copied actions retain links until they are resolved")
    void shouldKeepActionLinks_whenCopyingPlan() {
        ElementDatabaseService elementDatabaseService = mock(ElementDatabaseService.class);
        ValueComputationInstructionCopyService instructionCopyService = new ValueComputationInstructionCopyService(
                List.of(new FixedValueInstructionCopyVariant()));
        ActionDetailsCopyService actionDetailsCopyService = new ActionDetailsCopyService(elementDatabaseService,
                instructionCopyService, List.of(new TypingDetailsCopyVariant()));
        TestPlanPromotionService service = new TestPlanPromotionService(actionDetailsCopyService);

        when(elementDatabaseService.findPromotionTargetElementId(
                new ElementDatabaseService.ElementPromotionTarget(1L, 30L, 3L))).thenReturn(Optional.of(40L));
        ActionEntity action = new ActionEntity().setId(100L)
                                                .setActionId(100L + 1)
                                                .setLabel("action-" + 100L)
                                                .setDetails(new TypingDetailsEntity(30L, true, 50L,
                                                        new FixedValueEntity("abc")))
                                                .setPosition(new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                                                                                 .setYCoordinatePixels(BigDecimal.TEN))
                                                .setNextActions(List.of());
        TestPlanEntity source = new TestPlanEntity().setId(9L)
                                                    .setApplicationId(1L)
                                                    .setStageId(2L)
                                                    .setLabel("plan")
                                                    .setRetired(true)
                                                    .setTestSteps(List.of(action));

        Optional<TestPlanCopy> result = service.copyToStage(source, 3L);

        TestPlanEntity copy = result.orElseThrow()
                                    .entity();
        assertEquals(List.of(), copy.getTestSteps()
                                    .getFirst()
                                    .getNextActions());
    }

    @Test
    @DisplayName("Copy To Stage Should Rewrite Element Bound Details To Matching Target Element (element id)")
    void copyToStage_ShouldRewriteElementBoundDetailsToMatchingTargetElement_ElementID() {
        ElementDatabaseService elementDatabaseService = mock(ElementDatabaseService.class);
        ValueComputationInstructionCopyService instructionCopyService = new ValueComputationInstructionCopyService(
                List.of(new FixedValueInstructionCopyVariant()));
        ActionDetailsCopyService actionDetailsCopyService = new ActionDetailsCopyService(elementDatabaseService,
                instructionCopyService, List.of(new ElementValueCheckDetailsCopyVariant()));
        TestPlanPromotionService service = new TestPlanPromotionService(actionDetailsCopyService);

        when(elementDatabaseService.findPromotionTargetElementId(
                new ElementDatabaseService.ElementPromotionTarget(1L, 30L, 3L))).thenReturn(Optional.of(40L));
        ActionEntity action = new ActionEntity().setId(100L)
                                                .setActionId(100L + 1)
                                                .setLabel("action-" + 100L)
                                                .setDetails(new ElementValueCheckDetailsEntity(30L,
                                                        ElementValueSource.ATTRIBUTE, "href",
                                                        new FixedValueEntity("expected")))
                                                .setPosition(new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                                                                                 .setYCoordinatePixels(BigDecimal.TEN))
                                                .setNextActions(List.of());
        TestPlanEntity source = new TestPlanEntity().setId(9L)
                                                    .setApplicationId(1L)
                                                    .setStageId(2L)
                                                    .setLabel("plan")
                                                    .setRetired(true)
                                                    .setTestSteps(List.of(action));

        TestPlanEntity copy = service.copyToStage(source, 3L)
                                     .orElseThrow()
                                     .entity();

        ElementValueCheckDetailsEntity details = (ElementValueCheckDetailsEntity) copy.getTestSteps()
                                                                                      .getFirst()
                                                                                      .getDetails();
        assertEquals(40L, details.getElementID());
    }

    @Test
    @DisplayName("Copy To Stage Should Rewrite Element Bound Details To Matching Target Element (value source)")
    void copyToStage_ShouldRewriteElementBoundDetailsToMatchingTargetElement_ValueSource() {
        ElementDatabaseService elementDatabaseService = mock(ElementDatabaseService.class);
        ValueComputationInstructionCopyService instructionCopyService = new ValueComputationInstructionCopyService(
                List.of(new FixedValueInstructionCopyVariant()));
        ActionDetailsCopyService actionDetailsCopyService = new ActionDetailsCopyService(elementDatabaseService,
                instructionCopyService, List.of(new ElementValueCheckDetailsCopyVariant()));
        TestPlanPromotionService service = new TestPlanPromotionService(actionDetailsCopyService);

        when(elementDatabaseService.findPromotionTargetElementId(
                new ElementDatabaseService.ElementPromotionTarget(1L, 30L, 3L))).thenReturn(Optional.of(40L));
        ActionEntity action = new ActionEntity().setId(100L)
                                                .setActionId(100L + 1)
                                                .setLabel("action-" + 100L)
                                                .setDetails(new ElementValueCheckDetailsEntity(30L,
                                                        ElementValueSource.ATTRIBUTE, "href",
                                                        new FixedValueEntity("expected")))
                                                .setPosition(new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                                                                                 .setYCoordinatePixels(BigDecimal.TEN))
                                                .setNextActions(List.of());
        TestPlanEntity source = new TestPlanEntity().setId(9L)
                                                    .setApplicationId(1L)
                                                    .setStageId(2L)
                                                    .setLabel("plan")
                                                    .setRetired(true)
                                                    .setTestSteps(List.of(action));

        TestPlanEntity copy = service.copyToStage(source, 3L)
                                     .orElseThrow()
                                     .entity();

        ElementValueCheckDetailsEntity details = (ElementValueCheckDetailsEntity) copy.getTestSteps()
                                                                                      .getFirst()
                                                                                      .getDetails();
        assertEquals(ElementValueSource.ATTRIBUTE, details.getValueSource());
    }

    @Test
    @DisplayName("Copy To Stage Should Rewrite Element Bound Details To Matching Target Element (value name)")
    void copyToStage_ShouldRewriteElementBoundDetailsToMatchingTargetElement_ValueName() {
        ElementDatabaseService elementDatabaseService = mock(ElementDatabaseService.class);
        ValueComputationInstructionCopyService instructionCopyService = new ValueComputationInstructionCopyService(
                List.of(new FixedValueInstructionCopyVariant()));
        ActionDetailsCopyService actionDetailsCopyService = new ActionDetailsCopyService(elementDatabaseService,
                instructionCopyService, List.of(new ElementValueCheckDetailsCopyVariant()));
        TestPlanPromotionService service = new TestPlanPromotionService(actionDetailsCopyService);

        when(elementDatabaseService.findPromotionTargetElementId(
                new ElementDatabaseService.ElementPromotionTarget(1L, 30L, 3L))).thenReturn(Optional.of(40L));
        ActionEntity action = new ActionEntity().setId(100L)
                                                .setActionId(100L + 1)
                                                .setLabel("action-" + 100L)
                                                .setDetails(new ElementValueCheckDetailsEntity(30L,
                                                        ElementValueSource.ATTRIBUTE, "href",
                                                        new FixedValueEntity("expected")))
                                                .setPosition(new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                                                                                 .setYCoordinatePixels(BigDecimal.TEN))
                                                .setNextActions(List.of());
        TestPlanEntity source = new TestPlanEntity().setId(9L)
                                                    .setApplicationId(1L)
                                                    .setStageId(2L)
                                                    .setLabel("plan")
                                                    .setRetired(true)
                                                    .setTestSteps(List.of(action));

        TestPlanEntity copy = service.copyToStage(source, 3L)
                                     .orElseThrow()
                                     .entity();

        ElementValueCheckDetailsEntity details = (ElementValueCheckDetailsEntity) copy.getTestSteps()
                                                                                      .getFirst()
                                                                                      .getDetails();
        assertEquals("href", details.getValueName());
    }

    @Test
    @DisplayName("Copy To Stage Should Rewrite Element Bound Details To Matching Target Element (value computation)")
    void copyToStage_ShouldRewriteElementBoundDetailsToMatchingTargetElement_ValueComputation() {
        ElementDatabaseService elementDatabaseService = mock(ElementDatabaseService.class);
        ValueComputationInstructionCopyService instructionCopyService = new ValueComputationInstructionCopyService(
                List.of(new FixedValueInstructionCopyVariant()));
        ActionDetailsCopyService actionDetailsCopyService = new ActionDetailsCopyService(elementDatabaseService,
                instructionCopyService, List.of(new ElementValueCheckDetailsCopyVariant()));
        TestPlanPromotionService service = new TestPlanPromotionService(actionDetailsCopyService);

        when(elementDatabaseService.findPromotionTargetElementId(
                new ElementDatabaseService.ElementPromotionTarget(1L, 30L, 3L))).thenReturn(Optional.of(40L));
        ActionEntity action = new ActionEntity().setId(100L)
                                                .setActionId(100L + 1)
                                                .setLabel("action-" + 100L)
                                                .setDetails(new ElementValueCheckDetailsEntity(30L,
                                                        ElementValueSource.ATTRIBUTE, "href",
                                                        new FixedValueEntity("expected")))
                                                .setPosition(new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                                                                                 .setYCoordinatePixels(BigDecimal.TEN))
                                                .setNextActions(List.of());
        TestPlanEntity source = new TestPlanEntity().setId(9L)
                                                    .setApplicationId(1L)
                                                    .setStageId(2L)
                                                    .setLabel("plan")
                                                    .setRetired(true)
                                                    .setTestSteps(List.of(action));

        TestPlanEntity copy = service.copyToStage(source, 3L)
                                     .orElseThrow()
                                     .entity();

        ElementValueCheckDetailsEntity details = (ElementValueCheckDetailsEntity) copy.getTestSteps()
                                                                                      .getFirst()
                                                                                      .getDetails();
        assertNotSame(((ElementValueCheckDetailsEntity) action.getDetails()).getValueComputation(),
                details.getValueComputation());
    }

    @Test
    @DisplayName("Copy To Stage Should Rewrite Element Bound Details To Matching Target Element (value computation)")
    void copyToStage_ShouldRewriteElementBoundDetailsToMatchingTargetElement_ValueComputationType() {
        ElementDatabaseService elementDatabaseService = mock(ElementDatabaseService.class);
        ValueComputationInstructionCopyService instructionCopyService = new ValueComputationInstructionCopyService(
                List.of(new FixedValueInstructionCopyVariant()));
        ActionDetailsCopyService actionDetailsCopyService = new ActionDetailsCopyService(elementDatabaseService,
                instructionCopyService, List.of(new ElementValueCheckDetailsCopyVariant()));
        TestPlanPromotionService service = new TestPlanPromotionService(actionDetailsCopyService);

        when(elementDatabaseService.findPromotionTargetElementId(
                new ElementDatabaseService.ElementPromotionTarget(1L, 30L, 3L))).thenReturn(Optional.of(40L));
        ActionEntity action = new ActionEntity().setId(100L)
                                                .setActionId(100L + 1)
                                                .setLabel("action-" + 100L)
                                                .setDetails(new ElementValueCheckDetailsEntity(30L,
                                                        ElementValueSource.ATTRIBUTE, "href",
                                                        new FixedValueEntity("expected")))
                                                .setPosition(new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                                                                                 .setYCoordinatePixels(BigDecimal.TEN))
                                                .setNextActions(List.of());
        TestPlanEntity source = new TestPlanEntity().setId(9L)
                                                    .setApplicationId(1L)
                                                    .setStageId(2L)
                                                    .setLabel("plan")
                                                    .setRetired(true)
                                                    .setTestSteps(List.of(action));

        TestPlanEntity copy = service.copyToStage(source, 3L)
                                     .orElseThrow()
                                     .entity();

        ElementValueCheckDetailsEntity details = (ElementValueCheckDetailsEntity) copy.getTestSteps()
                                                                                      .getFirst()
                                                                                      .getDetails();
        assertInstanceOf(FixedValueEntity.class, details.getValueComputation());
    }

    @Test
    @DisplayName("Copy To Stage Should Rewrite Element Bound Details To Matching Target Element (value computation value)")
    void copyToStage_ShouldRewriteElementBoundDetailsToMatchingTargetElement_ValueComputationValue() {
        ElementDatabaseService elementDatabaseService = mock(ElementDatabaseService.class);
        ValueComputationInstructionCopyService instructionCopyService = new ValueComputationInstructionCopyService(
                List.of(new FixedValueInstructionCopyVariant()));
        ActionDetailsCopyService actionDetailsCopyService = new ActionDetailsCopyService(elementDatabaseService,
                instructionCopyService, List.of(new ElementValueCheckDetailsCopyVariant()));
        TestPlanPromotionService service = new TestPlanPromotionService(actionDetailsCopyService);

        when(elementDatabaseService.findPromotionTargetElementId(
                new ElementDatabaseService.ElementPromotionTarget(1L, 30L, 3L))).thenReturn(Optional.of(40L));
        ActionEntity action = new ActionEntity().setId(100L)
                                                .setActionId(100L + 1)
                                                .setLabel("action-" + 100L)
                                                .setDetails(new ElementValueCheckDetailsEntity(30L,
                                                        ElementValueSource.ATTRIBUTE, "href",
                                                        new FixedValueEntity("expected")))
                                                .setPosition(new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                                                                                 .setYCoordinatePixels(BigDecimal.TEN))
                                                .setNextActions(List.of());
        TestPlanEntity source = new TestPlanEntity().setId(9L)
                                                    .setApplicationId(1L)
                                                    .setStageId(2L)
                                                    .setLabel("plan")
                                                    .setRetired(true)
                                                    .setTestSteps(List.of(action));

        TestPlanEntity copy = service.copyToStage(source, 3L)
                                     .orElseThrow()
                                     .entity();

        ElementValueCheckDetailsEntity details = (ElementValueCheckDetailsEntity) copy.getTestSteps()
                                                                                      .getFirst()
                                                                                      .getDetails();
        assertEquals("expected", ((FixedValueEntity) details.getValueComputation()).getValue());
    }

    @Test
    @DisplayName("Existence checks reference the target element")
    void copyToStage_rewritesExistenceCheck() {
        ElementDatabaseService elementDatabaseService = mock(ElementDatabaseService.class);
        ValueComputationInstructionCopyService instructionCopyService = new ValueComputationInstructionCopyService(
                List.of());
        ActionDetailsCopyService actionDetailsCopyService = new ActionDetailsCopyService(elementDatabaseService,
                instructionCopyService, List.of(new CheckExistenceDetailsCopyVariant()));
        TestPlanPromotionService service = new TestPlanPromotionService(actionDetailsCopyService);

        when(elementDatabaseService.findPromotionTargetElementId(
                new ElementDatabaseService.ElementPromotionTarget(1L, 30L, 3L))).thenReturn(Optional.of(40L));
        ActionEntity action = new ActionEntity().setId(100L)
                                                .setActionId(100L + 1)
                                                .setLabel("action-" + 100L)
                                                .setDetails(new CheckExistenceActionDetailsEntity(30L))
                                                .setPosition(new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                                                                                 .setYCoordinatePixels(BigDecimal.TEN))
                                                .setNextActions(List.of());
        TestPlanEntity source = new TestPlanEntity().setId(9L)
                                                    .setApplicationId(1L)
                                                    .setStageId(2L)
                                                    .setLabel("plan")
                                                    .setRetired(true)
                                                    .setTestSteps(List.of(action));
        TestPlanCopy copy = service.copyToStage(source, 3L)
                                   .orElseThrow();
        ActionDetailsEntity copied = copy.entity()
                                         .getTestSteps()
                                         .getFirst()
                                         .getDetails();
        assertEquals(40L, ((CheckExistenceActionDetailsEntity) copied).getElementID());
    }

    @Test
    @DisplayName("Selection actions reference the target element")
    void copyToStage_rewritesSelection() {
        ElementDatabaseService elementDatabaseService = mock(ElementDatabaseService.class);
        ValueComputationInstructionCopyService instructionCopyService = new ValueComputationInstructionCopyService(
                List.of(new FixedValueInstructionCopyVariant()));
        ActionDetailsCopyService actionDetailsCopyService = new ActionDetailsCopyService(elementDatabaseService,
                instructionCopyService, List.of(new SelectionDetailsCopyVariant()));
        TestPlanPromotionService service = new TestPlanPromotionService(actionDetailsCopyService);

        when(elementDatabaseService.findPromotionTargetElementId(
                new ElementDatabaseService.ElementPromotionTarget(1L, 30L, 3L))).thenReturn(Optional.of(40L));
        ActionEntity action = new ActionEntity().setId(100L)
                                                .setActionId(100L + 1)
                                                .setLabel("action-" + 100L)
                                                .setDetails(
                                                        new SelectionDetailsEntity(30L, new FixedValueEntity("option")))
                                                .setPosition(new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                                                                                 .setYCoordinatePixels(BigDecimal.TEN))
                                                .setNextActions(List.of());
        TestPlanEntity source = new TestPlanEntity().setId(9L)
                                                    .setApplicationId(1L)
                                                    .setStageId(2L)
                                                    .setLabel("plan")
                                                    .setRetired(true)
                                                    .setTestSteps(List.of(action));
        TestPlanCopy copy = service.copyToStage(source, 3L)
                                   .orElseThrow();
        ActionDetailsEntity copied = copy.entity()
                                         .getTestSteps()
                                         .getFirst()
                                         .getDetails();
        assertEquals(40L, ((SelectionDetailsEntity) copied).getElementID());
    }

    @Test
    @DisplayName("Text checks reference the target element")
    void copyToStage_rewritesTextCheck() {
        ElementDatabaseService elementDatabaseService = mock(ElementDatabaseService.class);
        ValueComputationInstructionCopyService instructionCopyService = new ValueComputationInstructionCopyService(
                List.of(new FixedValueInstructionCopyVariant()));
        ActionDetailsCopyService actionDetailsCopyService = new ActionDetailsCopyService(elementDatabaseService,
                instructionCopyService, List.of(new TextCheckDetailsCopyVariant()));
        TestPlanPromotionService service = new TestPlanPromotionService(actionDetailsCopyService);

        when(elementDatabaseService.findPromotionTargetElementId(
                new ElementDatabaseService.ElementPromotionTarget(1L, 30L, 3L))).thenReturn(Optional.of(40L));
        ActionEntity action = new ActionEntity().setId(100L)
                                                .setActionId(100L + 1)
                                                .setLabel("action-" + 100L)
                                                .setDetails(
                                                        new TextCheckDetailsEntity(30L, new FixedValueEntity("text")))
                                                .setPosition(new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                                                                                 .setYCoordinatePixels(BigDecimal.TEN))
                                                .setNextActions(List.of());
        TestPlanEntity source = new TestPlanEntity().setId(9L)
                                                    .setApplicationId(1L)
                                                    .setStageId(2L)
                                                    .setLabel("plan")
                                                    .setRetired(true)
                                                    .setTestSteps(List.of(action));
        TestPlanCopy copy = service.copyToStage(source, 3L)
                                   .orElseThrow();
        ActionDetailsEntity copied = copy.entity()
                                         .getTestSteps()
                                         .getFirst()
                                         .getDetails();
        assertEquals(40L, ((TextCheckDetailsEntity) copied).getElementID());
    }

    @Test
    @DisplayName("Copy To Stage Should Copy Non Element Details Without Element Lookup — Cookie Name")
    void copyToStage_ShouldCopyNonElementDetailsWithoutElementLookup_CookieName() {
        ElementDatabaseService elementDatabaseService = mock(ElementDatabaseService.class);
        ValueComputationInstructionCopyService instructionCopyService = new ValueComputationInstructionCopyService(
                List.of(new EnvInstructionCopyVariant()));
        ActionDetailsCopyService actionDetailsCopyService = new ActionDetailsCopyService(elementDatabaseService,
                instructionCopyService, List.of(new CookieSearchDetailsCopyVariant()));
        TestPlanPromotionService service = new TestPlanPromotionService(actionDetailsCopyService);

        ActionEntity action = new ActionEntity().setId(100L)
                                                .setActionId(100L + 1)
                                                .setLabel("action-" + 100L)
                                                .setDetails(new CookieSearchDetailsEntity("session",
                                                        new EnvInstructionEntity("TOKEN", "dev")))
                                                .setPosition(new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                                                                                 .setYCoordinatePixels(BigDecimal.TEN))
                                                .setNextActions(List.of());
        TestPlanEntity source = new TestPlanEntity().setId(9L)
                                                    .setApplicationId(1L)
                                                    .setStageId(2L)
                                                    .setLabel("plan")
                                                    .setRetired(true)
                                                    .setTestSteps(List.of(action));

        TestPlanEntity copy = service.copyToStage(source, 3L)
                                     .orElseThrow()
                                     .entity();

        CookieSearchDetailsEntity details = (CookieSearchDetailsEntity) copy.getTestSteps()
                                                                            .getFirst()
                                                                            .getDetails();
        assertEquals("session", details.getCookieName());
        EnvInstructionEntity instruction = (EnvInstructionEntity) details.getValueComputation();
    }

    @Test
    @DisplayName("Copy To Stage Should Copy Non Element Details Without Element Lookup — Instruction Type")
    void copyToStage_ShouldCopyNonElementDetailsWithoutElementLookup_InstructionType() {
        ElementDatabaseService elementDatabaseService = mock(ElementDatabaseService.class);
        ValueComputationInstructionCopyService instructionCopyService = new ValueComputationInstructionCopyService(
                List.of(new EnvInstructionCopyVariant()));
        ActionDetailsCopyService actionDetailsCopyService = new ActionDetailsCopyService(elementDatabaseService,
                instructionCopyService, List.of(new CookieSearchDetailsCopyVariant()));
        TestPlanPromotionService service = new TestPlanPromotionService(actionDetailsCopyService);

        ActionEntity action = new ActionEntity().setId(100L)
                                                .setActionId(100L + 1)
                                                .setLabel("action-" + 100L)
                                                .setDetails(new CookieSearchDetailsEntity("session",
                                                        new EnvInstructionEntity("TOKEN", "dev")))
                                                .setPosition(new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                                                                                 .setYCoordinatePixels(BigDecimal.TEN))
                                                .setNextActions(List.of());
        TestPlanEntity source = new TestPlanEntity().setId(9L)
                                                    .setApplicationId(1L)
                                                    .setStageId(2L)
                                                    .setLabel("plan")
                                                    .setRetired(true)
                                                    .setTestSteps(List.of(action));

        TestPlanEntity copy = service.copyToStage(source, 3L)
                                     .orElseThrow()
                                     .entity();

        CookieSearchDetailsEntity details = (CookieSearchDetailsEntity) copy.getTestSteps()
                                                                            .getFirst()
                                                                            .getDetails();
        assertInstanceOf(EnvInstructionEntity.class, details.getValueComputation());
        EnvInstructionEntity instruction = (EnvInstructionEntity) details.getValueComputation();
    }

    @Test
    @DisplayName("Copy To Stage Should Copy Non Element Details Without Element Lookup — Variable Name")
    void copyToStage_ShouldCopyNonElementDetailsWithoutElementLookup_VariableName() {
        ElementDatabaseService elementDatabaseService = mock(ElementDatabaseService.class);
        ValueComputationInstructionCopyService instructionCopyService = new ValueComputationInstructionCopyService(
                List.of(new EnvInstructionCopyVariant()));
        ActionDetailsCopyService actionDetailsCopyService = new ActionDetailsCopyService(elementDatabaseService,
                instructionCopyService, List.of(new CookieSearchDetailsCopyVariant()));
        TestPlanPromotionService service = new TestPlanPromotionService(actionDetailsCopyService);

        ActionEntity action = new ActionEntity().setId(100L)
                                                .setActionId(100L + 1)
                                                .setLabel("action-" + 100L)
                                                .setDetails(new CookieSearchDetailsEntity("session",
                                                        new EnvInstructionEntity("TOKEN", "dev")))
                                                .setPosition(new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                                                                                 .setYCoordinatePixels(BigDecimal.TEN))
                                                .setNextActions(List.of());
        TestPlanEntity source = new TestPlanEntity().setId(9L)
                                                    .setApplicationId(1L)
                                                    .setStageId(2L)
                                                    .setLabel("plan")
                                                    .setRetired(true)
                                                    .setTestSteps(List.of(action));

        TestPlanEntity copy = service.copyToStage(source, 3L)
                                     .orElseThrow()
                                     .entity();

        CookieSearchDetailsEntity details = (CookieSearchDetailsEntity) copy.getTestSteps()
                                                                            .getFirst()
                                                                            .getDetails();
        EnvInstructionEntity instruction = (EnvInstructionEntity) details.getValueComputation();
        assertEquals("TOKEN", instruction.getVariableName());
    }

    @Test
    @DisplayName("Copy To Stage Should Copy Non Element Details Without Element Lookup — Default Value")
    void copyToStage_ShouldCopyNonElementDetailsWithoutElementLookup_DefaultValue() {
        ElementDatabaseService elementDatabaseService = mock(ElementDatabaseService.class);
        ValueComputationInstructionCopyService instructionCopyService = new ValueComputationInstructionCopyService(
                List.of(new EnvInstructionCopyVariant()));
        ActionDetailsCopyService actionDetailsCopyService = new ActionDetailsCopyService(elementDatabaseService,
                instructionCopyService, List.of(new CookieSearchDetailsCopyVariant()));
        TestPlanPromotionService service = new TestPlanPromotionService(actionDetailsCopyService);

        ActionEntity action = new ActionEntity().setId(100L)
                                                .setActionId(100L + 1)
                                                .setLabel("action-" + 100L)
                                                .setDetails(new CookieSearchDetailsEntity("session",
                                                        new EnvInstructionEntity("TOKEN", "dev")))
                                                .setPosition(new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                                                                                 .setYCoordinatePixels(BigDecimal.TEN))
                                                .setNextActions(List.of());
        TestPlanEntity source = new TestPlanEntity().setId(9L)
                                                    .setApplicationId(1L)
                                                    .setStageId(2L)
                                                    .setLabel("plan")
                                                    .setRetired(true)
                                                    .setTestSteps(List.of(action));

        TestPlanEntity copy = service.copyToStage(source, 3L)
                                     .orElseThrow()
                                     .entity();

        CookieSearchDetailsEntity details = (CookieSearchDetailsEntity) copy.getTestSteps()
                                                                            .getFirst()
                                                                            .getDetails();
        EnvInstructionEntity instruction = (EnvInstructionEntity) details.getValueComputation();
        assertEquals("dev", instruction.getDefaultValue());
    }

    @Test
    @DisplayName("Copy To Stage Should Copy Non Element Details Without Element Lookup — No Element Lookup")
    void copyToStage_ShouldCopyNonElementDetailsWithoutElementLookup_NoElementLookup() {
        ElementDatabaseService elementDatabaseService = mock(ElementDatabaseService.class);
        ValueComputationInstructionCopyService instructionCopyService = new ValueComputationInstructionCopyService(
                List.of(new EnvInstructionCopyVariant()));
        ActionDetailsCopyService actionDetailsCopyService = new ActionDetailsCopyService(elementDatabaseService,
                instructionCopyService, List.of(new CookieSearchDetailsCopyVariant()));
        TestPlanPromotionService service = new TestPlanPromotionService(actionDetailsCopyService);

        ActionEntity action = new ActionEntity().setId(100L)
                                                .setActionId(100L + 1)
                                                .setLabel("action-" + 100L)
                                                .setDetails(new CookieSearchDetailsEntity("session",
                                                        new EnvInstructionEntity("TOKEN", "dev")))
                                                .setPosition(new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                                                                                 .setYCoordinatePixels(BigDecimal.TEN))
                                                .setNextActions(List.of());
        TestPlanEntity source = new TestPlanEntity().setId(9L)
                                                    .setApplicationId(1L)
                                                    .setStageId(2L)
                                                    .setLabel("plan")
                                                    .setRetired(true)
                                                    .setTestSteps(List.of(action));

        TestPlanEntity copy = service.copyToStage(source, 3L)
                                     .orElseThrow()
                                     .entity();

        CookieSearchDetailsEntity details = (CookieSearchDetailsEntity) copy.getTestSteps()
                                                                            .getFirst()
                                                                            .getDetails();
        EnvInstructionEntity instruction = (EnvInstructionEntity) details.getValueComputation();
        verifyNoInteractions(elementDatabaseService);
    }

    @Test
    @DisplayName("Copy To Stage Should Return Empty When Matching Target Element Is Missing")
    void copyToStage_ShouldReturnEmpty_WhenMatchingTargetElementIsMissing() {
        ElementDatabaseService elementDatabaseService = mock(ElementDatabaseService.class);
        ValueComputationInstructionCopyService instructionCopyService = new ValueComputationInstructionCopyService(
                List.of());
        ActionDetailsCopyService actionDetailsCopyService = new ActionDetailsCopyService(elementDatabaseService,
                instructionCopyService, List.of(new ClickDetailsCopyVariant()));
        TestPlanPromotionService service = new TestPlanPromotionService(actionDetailsCopyService);

        when(elementDatabaseService.findPromotionTargetElementId(
                new ElementDatabaseService.ElementPromotionTarget(1L, 30L, 3L))).thenReturn(Optional.empty());
        TestPlanEntity source = new TestPlanEntity().setId(9L)
                                                    .setApplicationId(1L)
                                                    .setStageId(2L)
                                                    .setLabel("plan")
                                                    .setRetired(true)
                                                    .setTestSteps(List.of(new ActionEntity().setId(100L)
                                                                                            .setActionId(100L + 1)
                                                                                            .setLabel("action-" + 100L)
                                                                                            .setDetails(
                                                                                                    new ClickActionDetailsEntity(
                                                                                                            30L))
                                                                                            .setPosition(
                                                                                                    new PositionEntity().setXCoordinatePixels(
                                                                                                            BigDecimal.ONE)
                                                                                                                        .setYCoordinatePixels(
                                                                                                                                BigDecimal.TEN))
                                                                                            .setNextActions(
                                                                                                    List.of())));

        Optional<TestPlanCopy> result = service.copyToStage(source, 3L);

        assertTrue(result.isEmpty());
    }

    @Test
    @DisplayName("Copy To Stage Should Defensively Copy Position And Next Action List (position)")
    void copyToStage_ShouldDefensivelyCopyPositionAndNextActionList_Position() {
        ElementDatabaseService elementDatabaseService = mock(ElementDatabaseService.class);
        ValueComputationInstructionCopyService instructionCopyService = new ValueComputationInstructionCopyService(
                List.of());
        ActionDetailsCopyService actionDetailsCopyService = new ActionDetailsCopyService(elementDatabaseService,
                instructionCopyService, List.of(new ClickDetailsCopyVariant()));
        TestPlanPromotionService service = new TestPlanPromotionService(actionDetailsCopyService);

        when(elementDatabaseService.findPromotionTargetElementId(
                new ElementDatabaseService.ElementPromotionTarget(1L, 30L, 3L))).thenReturn(Optional.of(40L));
        PositionEntity position = new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                                                      .setYCoordinatePixels(BigDecimal.TEN);
        ActionEntity action = new ActionEntity().setId(100L)
                                                .setActionId(100L + 1)
                                                .setLabel("action-" + 100L)
                                                .setDetails(new ClickActionDetailsEntity(30L))
                                                .setPosition(new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                                                                                 .setYCoordinatePixels(BigDecimal.TEN))
                                                .setNextActions(List.of())
                                                .setPosition(position);
        TestPlanEntity source = new TestPlanEntity().setId(9L)
                                                    .setApplicationId(1L)
                                                    .setStageId(2L)
                                                    .setLabel("plan")
                                                    .setRetired(true)
                                                    .setTestSteps(List.of(action));

        ActionEntity copiedAction = service.copyToStage(source, 3L)
                                           .orElseThrow()
                                           .entity()
                                           .getTestSteps()
                                           .getFirst();
        assertNotSame(position, copiedAction.getPosition());
    }

    @Test
    @DisplayName("Copy To Stage Should Defensively Copy Position And Next Action List (position x coordinate pixels)")
    void copyToStage_ShouldDefensivelyCopyPositionAndNextActionList_PositionXCoordinatePixels() {
        ElementDatabaseService elementDatabaseService = mock(ElementDatabaseService.class);
        ValueComputationInstructionCopyService instructionCopyService = new ValueComputationInstructionCopyService(
                List.of());
        ActionDetailsCopyService actionDetailsCopyService = new ActionDetailsCopyService(elementDatabaseService,
                instructionCopyService, List.of(new ClickDetailsCopyVariant()));
        TestPlanPromotionService service = new TestPlanPromotionService(actionDetailsCopyService);

        when(elementDatabaseService.findPromotionTargetElementId(
                new ElementDatabaseService.ElementPromotionTarget(1L, 30L, 3L))).thenReturn(Optional.of(40L));
        PositionEntity position = new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                                                      .setYCoordinatePixels(BigDecimal.TEN);
        ActionEntity action = new ActionEntity().setId(100L)
                                                .setActionId(100L + 1)
                                                .setLabel("action-" + 100L)
                                                .setDetails(new ClickActionDetailsEntity(30L))
                                                .setPosition(new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                                                                                 .setYCoordinatePixels(BigDecimal.TEN))
                                                .setNextActions(List.of())
                                                .setPosition(position);
        TestPlanEntity source = new TestPlanEntity().setId(9L)
                                                    .setApplicationId(1L)
                                                    .setStageId(2L)
                                                    .setLabel("plan")
                                                    .setRetired(true)
                                                    .setTestSteps(List.of(action));

        ActionEntity copiedAction = service.copyToStage(source, 3L)
                                           .orElseThrow()
                                           .entity()
                                           .getTestSteps()
                                           .getFirst();
        assertEquals(BigDecimal.ONE, copiedAction.getPosition()
                                                 .getXCoordinatePixels());
    }

    @Test
    @DisplayName("Copy To Stage Should Defensively Copy Position And Next Action List (position y coordinate pixels)")
    void copyToStage_ShouldDefensivelyCopyPositionAndNextActionList_PositionYCoordinatePixels() {
        ElementDatabaseService elementDatabaseService = mock(ElementDatabaseService.class);
        ValueComputationInstructionCopyService instructionCopyService = new ValueComputationInstructionCopyService(
                List.of());
        ActionDetailsCopyService actionDetailsCopyService = new ActionDetailsCopyService(elementDatabaseService,
                instructionCopyService, List.of(new ClickDetailsCopyVariant()));
        TestPlanPromotionService service = new TestPlanPromotionService(actionDetailsCopyService);

        when(elementDatabaseService.findPromotionTargetElementId(
                new ElementDatabaseService.ElementPromotionTarget(1L, 30L, 3L))).thenReturn(Optional.of(40L));
        PositionEntity position = new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                                                      .setYCoordinatePixels(BigDecimal.TEN);
        ActionEntity action = new ActionEntity().setId(100L)
                                                .setActionId(100L + 1)
                                                .setLabel("action-" + 100L)
                                                .setDetails(new ClickActionDetailsEntity(30L))
                                                .setPosition(new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                                                                                 .setYCoordinatePixels(BigDecimal.TEN))
                                                .setNextActions(List.of())
                                                .setPosition(position);
        TestPlanEntity source = new TestPlanEntity().setId(9L)
                                                    .setApplicationId(1L)
                                                    .setStageId(2L)
                                                    .setLabel("plan")
                                                    .setRetired(true)
                                                    .setTestSteps(List.of(action));

        ActionEntity copiedAction = service.copyToStage(source, 3L)
                                           .orElseThrow()
                                           .entity()
                                           .getTestSteps()
                                           .getFirst();
        assertEquals(BigDecimal.TEN, copiedAction.getPosition()
                                                 .getYCoordinatePixels());
    }

    @Test
    @DisplayName("Copy To Stage Should Defensively Copy Position And Next Action List (next actions)")
    void copyToStage_ShouldDefensivelyCopyPositionAndNextActionList_NextActions() {
        ElementDatabaseService elementDatabaseService = mock(ElementDatabaseService.class);
        ValueComputationInstructionCopyService instructionCopyService = new ValueComputationInstructionCopyService(
                List.of());
        ActionDetailsCopyService actionDetailsCopyService = new ActionDetailsCopyService(elementDatabaseService,
                instructionCopyService, List.of(new ClickDetailsCopyVariant()));
        TestPlanPromotionService service = new TestPlanPromotionService(actionDetailsCopyService);

        when(elementDatabaseService.findPromotionTargetElementId(
                new ElementDatabaseService.ElementPromotionTarget(1L, 30L, 3L))).thenReturn(Optional.of(40L));
        PositionEntity position = new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                                                      .setYCoordinatePixels(BigDecimal.TEN);
        ActionEntity action = new ActionEntity().setId(100L)
                                                .setActionId(100L + 1)
                                                .setLabel("action-" + 100L)
                                                .setDetails(new ClickActionDetailsEntity(30L))
                                                .setPosition(new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                                                                                 .setYCoordinatePixels(BigDecimal.TEN))
                                                .setNextActions(List.of())
                                                .setPosition(position);
        TestPlanEntity source = new TestPlanEntity().setId(9L)
                                                    .setApplicationId(1L)
                                                    .setStageId(2L)
                                                    .setLabel("plan")
                                                    .setRetired(true)
                                                    .setTestSteps(List.of(action));

        ActionEntity copiedAction = service.copyToStage(source, 3L)
                                           .orElseThrow()
                                           .entity()
                                           .getTestSteps()
                                           .getFirst();
        assertNotSame(action.getNextActions(), copiedAction.getNextActions());
    }

    @Test
    @DisplayName("Copy To Stage Should Replace Null Next Actions With Empty List")
    void copyToStage_ShouldReplaceNullNextActionsWithEmptyList() {
        ElementDatabaseService elementDatabaseService = mock(ElementDatabaseService.class);
        ValueComputationInstructionCopyService instructionCopyService = new ValueComputationInstructionCopyService(
                List.of());
        ActionDetailsCopyService actionDetailsCopyService = new ActionDetailsCopyService(elementDatabaseService,
                instructionCopyService, List.of(new ClickDetailsCopyVariant()));
        TestPlanPromotionService service = new TestPlanPromotionService(actionDetailsCopyService);

        when(elementDatabaseService.findPromotionTargetElementId(
                new ElementDatabaseService.ElementPromotionTarget(1L, 30L, 3L))).thenReturn(Optional.of(40L));
        TestPlanEntity source = new TestPlanEntity().setId(9L)
                                                    .setApplicationId(1L)
                                                    .setStageId(2L)
                                                    .setLabel("plan")
                                                    .setRetired(true)
                                                    .setTestSteps(List.of(new ActionEntity().setId(100L)
                                                                                            .setActionId(100L + 1)
                                                                                            .setLabel("action-" + 100L)
                                                                                            .setDetails(
                                                                                                    new ClickActionDetailsEntity(
                                                                                                            30L))
                                                                                            .setPosition(
                                                                                                    new PositionEntity().setXCoordinatePixels(
                                                                                                            BigDecimal.ONE)
                                                                                                                        .setYCoordinatePixels(
                                                                                                                                BigDecimal.TEN))
                                                                                            .setNextActions(List.of())
                                                                                            .setNextActions(null)));

        ActionEntity copiedAction = service.copyToStage(source, 3L)
                                           .orElseThrow()
                                           .entity()
                                           .getTestSteps()
                                           .getFirst();

        assertEquals(List.of(), copiedAction.getNextActions());
    }

    @Test
    @DisplayName("Random cookie instructions are copied")
    void copyToStage_copiesRandomInstruction() {
        ElementDatabaseService elementDatabaseService = mock(ElementDatabaseService.class);
        ValueComputationInstructionCopyService instructionCopyService = new ValueComputationInstructionCopyService(
                List.of(new RandomValueInstructionCopyVariant()));
        ActionDetailsCopyService actionDetailsCopyService = new ActionDetailsCopyService(elementDatabaseService,
                instructionCopyService, List.of(new CookieSearchDetailsCopyVariant()));
        TestPlanPromotionService service = new TestPlanPromotionService(actionDetailsCopyService);

        ActionEntity action = new ActionEntity().setId(100L)
                                                .setActionId(100L + 1)
                                                .setLabel("action-" + 100L)
                                                .setDetails(new CookieSearchDetailsEntity("cookie",
                                                        new RandomValueInstructionEntity("pre", 8, "abc", "post")))
                                                .setPosition(new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                                                                                 .setYCoordinatePixels(BigDecimal.TEN))
                                                .setNextActions(List.of());
        TestPlanEntity source = new TestPlanEntity().setId(9L)
                                                    .setApplicationId(1L)
                                                    .setStageId(2L)
                                                    .setLabel("plan")
                                                    .setRetired(true)
                                                    .setTestSteps(List.of(action));
        TestPlanCopy copy = service.copyToStage(source, 3L)
                                   .orElseThrow();
        ActionDetailsEntity details = copy.entity()
                                          .getTestSteps()
                                          .getFirst()
                                          .getDetails();

        CookieSearchDetailsEntity copied = (CookieSearchDetailsEntity) details;
        assertInstanceOf(RandomValueInstructionEntity.class, copied.getValueComputation());
    }

    @Test
    @DisplayName("Relative dates in local storage are copied")
    void copyToStage_copiesRelativeDate() {
        ElementDatabaseService elementDatabaseService = mock(ElementDatabaseService.class);
        ValueComputationInstructionCopyService instructionCopyService = new ValueComputationInstructionCopyService(
                List.of(new RelativeDateInstructionCopyVariant()));
        ActionDetailsCopyService actionDetailsCopyService = new ActionDetailsCopyService(elementDatabaseService,
                instructionCopyService, List.of(new LocalStorageSearchDetailsCopyVariant()));
        TestPlanPromotionService service = new TestPlanPromotionService(actionDetailsCopyService);

        ActionEntity action = new ActionEntity().setId(100L)
                                                .setActionId(100L + 1)
                                                .setLabel("action-" + 100L)
                                                .setDetails(new LocalStorageSearchDetailsEntity("key",
                                                        new RelativeDateInstructionEntity(3, "yyyy-MM-dd")))
                                                .setPosition(new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                                                                                 .setYCoordinatePixels(BigDecimal.TEN))
                                                .setNextActions(List.of());
        TestPlanEntity source = new TestPlanEntity().setId(9L)
                                                    .setApplicationId(1L)
                                                    .setStageId(2L)
                                                    .setLabel("plan")
                                                    .setRetired(true)
                                                    .setTestSteps(List.of(action));
        TestPlanCopy copy = service.copyToStage(source, 3L)
                                   .orElseThrow();
        ActionDetailsEntity details = copy.entity()
                                          .getTestSteps()
                                          .getFirst()
                                          .getDetails();

        LocalStorageSearchDetailsEntity copied = (LocalStorageSearchDetailsEntity) details;
        assertInstanceOf(RelativeDateInstructionEntity.class, copied.getValueComputation());
    }

    @Test
    @DisplayName("Session timestamps are copied")
    void copyToStage_copiesTimestamp() {
        ElementDatabaseService elementDatabaseService = mock(ElementDatabaseService.class);
        ValueComputationInstructionCopyService instructionCopyService = new ValueComputationInstructionCopyService(
                List.of(new TimeStampInstructionCopyVariant()));
        ActionDetailsCopyService actionDetailsCopyService = new ActionDetailsCopyService(elementDatabaseService,
                instructionCopyService, List.of(new SessionStorageSearchDetailsCopyVariant()));
        TestPlanPromotionService service = new TestPlanPromotionService(actionDetailsCopyService);

        ActionEntity action = new ActionEntity().setId(100L)
                                                .setActionId(100L + 1)
                                                .setLabel("action-" + 100L)
                                                .setDetails(new SessionStorageSearchDetailsEntity("key",
                                                        new TimeStampInstructionEntity("HH:mm:ss")))
                                                .setPosition(new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                                                                                 .setYCoordinatePixels(BigDecimal.TEN))
                                                .setNextActions(List.of());
        TestPlanEntity source = new TestPlanEntity().setId(9L)
                                                    .setApplicationId(1L)
                                                    .setStageId(2L)
                                                    .setLabel("plan")
                                                    .setRetired(true)
                                                    .setTestSteps(List.of(action));
        TestPlanCopy copy = service.copyToStage(source, 3L)
                                   .orElseThrow();
        ActionDetailsEntity details = copy.entity()
                                          .getTestSteps()
                                          .getFirst()
                                          .getDetails();

        SessionStorageSearchDetailsEntity copied = (SessionStorageSearchDetailsEntity) details;
        assertInstanceOf(TimeStampInstructionEntity.class, copied.getValueComputation());
    }

    @Test
    @DisplayName("Test data references in website switches are copied")
    void copyToStage_copiesTestDataReference() {
        ElementDatabaseService elementDatabaseService = mock(ElementDatabaseService.class);
        ValueComputationInstructionCopyService instructionCopyService = new ValueComputationInstructionCopyService(
                List.of(new TestDataValueInstructionCopyVariant()));
        ActionDetailsCopyService actionDetailsCopyService = new ActionDetailsCopyService(elementDatabaseService,
                instructionCopyService, List.of(new SwitchWebsiteDetailsCopyVariant()));
        TestPlanPromotionService service = new TestPlanPromotionService(actionDetailsCopyService);

        ActionEntity action = new ActionEntity().setId(100L)
                                                .setActionId(100L + 1)
                                                .setLabel("action-" + 100L)
                                                .setDetails(new SwitchWebsiteDetailsEntity(
                                                        new TestDataValueInstructionEntity(7L, "url")))
                                                .setPosition(new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                                                                                 .setYCoordinatePixels(BigDecimal.TEN))
                                                .setNextActions(List.of());
        TestPlanEntity source = new TestPlanEntity().setId(9L)
                                                    .setApplicationId(1L)
                                                    .setStageId(2L)
                                                    .setLabel("plan")
                                                    .setRetired(true)
                                                    .setTestSteps(List.of(action));
        TestPlanCopy copy = service.copyToStage(source, 3L)
                                   .orElseThrow();
        ActionDetailsEntity details = copy.entity()
                                          .getTestSteps()
                                          .getFirst()
                                          .getDetails();

        SwitchWebsiteDetailsEntity copied = (SwitchWebsiteDetailsEntity) details;
        assertInstanceOf(TestDataValueInstructionEntity.class, copied.getValueComputation());
    }

    @Test
    @DisplayName("Copy To Stage Should Copy Explicit Wait Details")
    void copyToStage_ShouldCopyExplicitWaitDetails() {
        ElementDatabaseService elementDatabaseService = mock(ElementDatabaseService.class);
        ValueComputationInstructionCopyService instructionCopyService = new ValueComputationInstructionCopyService(
                List.of());
        ActionDetailsCopyService actionDetailsCopyService = new ActionDetailsCopyService(elementDatabaseService,
                instructionCopyService, List.of(new ExplicitWaitDetailsCopyVariant()));
        TestPlanPromotionService service = new TestPlanPromotionService(actionDetailsCopyService);

        TestPlanEntity source = new TestPlanEntity().setId(9L)
                                                    .setApplicationId(1L)
                                                    .setStageId(2L)
                                                    .setLabel("plan")
                                                    .setRetired(true)
                                                    .setTestSteps(List.of(new ActionEntity().setId(100L)
                                                                                            .setActionId(100L + 1)
                                                                                            .setLabel("action-" + 100L)
                                                                                            .setDetails(
                                                                                                    new ExplicitWaitDetailsEntity(
                                                                                                            500L))
                                                                                            .setPosition(
                                                                                                    new PositionEntity().setXCoordinatePixels(
                                                                                                            BigDecimal.ONE)
                                                                                                                        .setYCoordinatePixels(
                                                                                                                                BigDecimal.TEN))
                                                                                            .setNextActions(
                                                                                                    List.of())));

        ActionDetailsEntity details = service.copyToStage(source, 3L)
                                             .orElseThrow()
                                             .entity()
                                             .getTestSteps()
                                             .getFirst()
                                             .getDetails();

        assertInstanceOf(ExplicitWaitDetailsEntity.class, details);
        assertEquals(500L, ((ExplicitWaitDetailsEntity) details).getDelayMillis());
        verifyNoInteractions(elementDatabaseService);
    }

    @Test
    @DisplayName("Copy To Stage Should Copy Downloaded File Check Details")
    void copyToStage_ShouldCopyDownloadedFileCheckDetails() {
        ElementDatabaseService elementDatabaseService = mock(ElementDatabaseService.class);
        ValueComputationInstructionCopyService instructionCopyService = new ValueComputationInstructionCopyService(
                List.of());
        ActionDetailsCopyService actionDetailsCopyService = new ActionDetailsCopyService(elementDatabaseService,
                instructionCopyService, List.of(new DownloadedFileCheckDetailsCopyVariant()));
        TestPlanPromotionService service = new TestPlanPromotionService(actionDetailsCopyService);

        TestPlanEntity source = new TestPlanEntity().setId(9L)
                                                    .setApplicationId(1L)
                                                    .setStageId(2L)
                                                    .setLabel("plan")
                                                    .setRetired(true)
                                                    .setTestSteps(List.of(new ActionEntity().setId(100L)
                                                                                            .setActionId(100L + 1)
                                                                                            .setLabel("action-" + 100L)
                                                                                            .setDetails(
                                                                                                    new DownloadedFileCheckDetailsEntity(
                                                                                                            "report.pdf"))
                                                                                            .setPosition(
                                                                                                    new PositionEntity().setXCoordinatePixels(
                                                                                                            BigDecimal.ONE)
                                                                                                                        .setYCoordinatePixels(
                                                                                                                                BigDecimal.TEN))
                                                                                            .setNextActions(
                                                                                                    List.of())));

        ActionDetailsEntity details = service.copyToStage(source, 3L)
                                             .orElseThrow()
                                             .entity()
                                             .getTestSteps()
                                             .getFirst()
                                             .getDetails();

        assertInstanceOf(DownloadedFileCheckDetailsEntity.class, details);
        assertEquals("report.pdf", ((DownloadedFileCheckDetailsEntity) details).getFileName());
        verifyNoInteractions(elementDatabaseService);
    }

    @Test
    @DisplayName("Copy To Stage Should Copy Downloaded Document Text Check Details — Details Type")
    void copyToStage_ShouldCopyDownloadedDocumentTextCheckDetails_DetailsType() {
        ElementDatabaseService elementDatabaseService = mock(ElementDatabaseService.class);
        ValueComputationInstructionCopyService instructionCopyService = new ValueComputationInstructionCopyService(
                List.of());
        ActionDetailsCopyService actionDetailsCopyService = new ActionDetailsCopyService(elementDatabaseService,
                instructionCopyService, List.of(new DownloadedDocumentTextCheckDetailsCopyVariant()));
        TestPlanPromotionService service = new TestPlanPromotionService(actionDetailsCopyService);

        TestPlanEntity source = new TestPlanEntity().setId(9L)
                                                    .setApplicationId(1L)
                                                    .setStageId(2L)
                                                    .setLabel("plan")
                                                    .setRetired(true)
                                                    .setTestSteps(List.of(new ActionEntity().setId(100L)
                                                                                            .setActionId(100L + 1)
                                                                                            .setLabel("action-" + 100L)
                                                                                            .setDetails(
                                                                                                    new DownloadedDocumentTextCheckDetailsEntity(
                                                                                                            "report.pdf",
                                                                                                            "approved",
                                                                                                            true))
                                                                                            .setPosition(
                                                                                                    new PositionEntity().setXCoordinatePixels(
                                                                                                            BigDecimal.ONE)
                                                                                                                        .setYCoordinatePixels(
                                                                                                                                BigDecimal.TEN))
                                                                                            .setNextActions(
                                                                                                    List.of())));

        ActionDetailsEntity details = service.copyToStage(source, 3L)
                                             .orElseThrow()
                                             .entity()
                                             .getTestSteps()
                                             .getFirst()
                                             .getDetails();

        assertInstanceOf(DownloadedDocumentTextCheckDetailsEntity.class, details);
        DownloadedDocumentTextCheckDetailsEntity documentDetails = (DownloadedDocumentTextCheckDetailsEntity) details;
    }

    @Test
    @DisplayName("Copy To Stage Should Copy Downloaded Document Text Check Details — File Name")
    void copyToStage_ShouldCopyDownloadedDocumentTextCheckDetails_FileName() {
        ElementDatabaseService elementDatabaseService = mock(ElementDatabaseService.class);
        ValueComputationInstructionCopyService instructionCopyService = new ValueComputationInstructionCopyService(
                List.of());
        ActionDetailsCopyService actionDetailsCopyService = new ActionDetailsCopyService(elementDatabaseService,
                instructionCopyService, List.of(new DownloadedDocumentTextCheckDetailsCopyVariant()));
        TestPlanPromotionService service = new TestPlanPromotionService(actionDetailsCopyService);

        TestPlanEntity source = new TestPlanEntity().setId(9L)
                                                    .setApplicationId(1L)
                                                    .setStageId(2L)
                                                    .setLabel("plan")
                                                    .setRetired(true)
                                                    .setTestSteps(List.of(new ActionEntity().setId(100L)
                                                                                            .setActionId(100L + 1)
                                                                                            .setLabel("action-" + 100L)
                                                                                            .setDetails(
                                                                                                    new DownloadedDocumentTextCheckDetailsEntity(
                                                                                                            "report.pdf",
                                                                                                            "approved",
                                                                                                            true))
                                                                                            .setPosition(
                                                                                                    new PositionEntity().setXCoordinatePixels(
                                                                                                            BigDecimal.ONE)
                                                                                                                        .setYCoordinatePixels(
                                                                                                                                BigDecimal.TEN))
                                                                                            .setNextActions(
                                                                                                    List.of())));

        ActionDetailsEntity details = service.copyToStage(source, 3L)
                                             .orElseThrow()
                                             .entity()
                                             .getTestSteps()
                                             .getFirst()
                                             .getDetails();

        DownloadedDocumentTextCheckDetailsEntity documentDetails = (DownloadedDocumentTextCheckDetailsEntity) details;
        assertEquals("report.pdf", documentDetails.getFileName());
    }

    @Test
    @DisplayName("Copy To Stage Should Copy Downloaded Document Text Check Details — Expected Text")
    void copyToStage_ShouldCopyDownloadedDocumentTextCheckDetails_ExpectedText() {
        ElementDatabaseService elementDatabaseService = mock(ElementDatabaseService.class);
        ValueComputationInstructionCopyService instructionCopyService = new ValueComputationInstructionCopyService(
                List.of());
        ActionDetailsCopyService actionDetailsCopyService = new ActionDetailsCopyService(elementDatabaseService,
                instructionCopyService, List.of(new DownloadedDocumentTextCheckDetailsCopyVariant()));
        TestPlanPromotionService service = new TestPlanPromotionService(actionDetailsCopyService);

        TestPlanEntity source = new TestPlanEntity().setId(9L)
                                                    .setApplicationId(1L)
                                                    .setStageId(2L)
                                                    .setLabel("plan")
                                                    .setRetired(true)
                                                    .setTestSteps(List.of(new ActionEntity().setId(100L)
                                                                                            .setActionId(100L + 1)
                                                                                            .setLabel("action-" + 100L)
                                                                                            .setDetails(
                                                                                                    new DownloadedDocumentTextCheckDetailsEntity(
                                                                                                            "report.pdf",
                                                                                                            "approved",
                                                                                                            true))
                                                                                            .setPosition(
                                                                                                    new PositionEntity().setXCoordinatePixels(
                                                                                                            BigDecimal.ONE)
                                                                                                                        .setYCoordinatePixels(
                                                                                                                                BigDecimal.TEN))
                                                                                            .setNextActions(
                                                                                                    List.of())));

        ActionDetailsEntity details = service.copyToStage(source, 3L)
                                             .orElseThrow()
                                             .entity()
                                             .getTestSteps()
                                             .getFirst()
                                             .getDetails();

        DownloadedDocumentTextCheckDetailsEntity documentDetails = (DownloadedDocumentTextCheckDetailsEntity) details;
        assertEquals("approved", documentDetails.getExpectedText());
    }

    @Test
    @DisplayName("Copy To Stage Should Copy Downloaded Document Text Check Details — Case Sensitivity")
    void copyToStage_ShouldCopyDownloadedDocumentTextCheckDetails_CaseSensitivity() {
        ElementDatabaseService elementDatabaseService = mock(ElementDatabaseService.class);
        ValueComputationInstructionCopyService instructionCopyService = new ValueComputationInstructionCopyService(
                List.of());
        ActionDetailsCopyService actionDetailsCopyService = new ActionDetailsCopyService(elementDatabaseService,
                instructionCopyService, List.of(new DownloadedDocumentTextCheckDetailsCopyVariant()));
        TestPlanPromotionService service = new TestPlanPromotionService(actionDetailsCopyService);

        TestPlanEntity source = new TestPlanEntity().setId(9L)
                                                    .setApplicationId(1L)
                                                    .setStageId(2L)
                                                    .setLabel("plan")
                                                    .setRetired(true)
                                                    .setTestSteps(List.of(new ActionEntity().setId(100L)
                                                                                            .setActionId(100L + 1)
                                                                                            .setLabel("action-" + 100L)
                                                                                            .setDetails(
                                                                                                    new DownloadedDocumentTextCheckDetailsEntity(
                                                                                                            "report.pdf",
                                                                                                            "approved",
                                                                                                            true))
                                                                                            .setPosition(
                                                                                                    new PositionEntity().setXCoordinatePixels(
                                                                                                            BigDecimal.ONE)
                                                                                                                        .setYCoordinatePixels(
                                                                                                                                BigDecimal.TEN))
                                                                                            .setNextActions(
                                                                                                    List.of())));

        ActionDetailsEntity details = service.copyToStage(source, 3L)
                                             .orElseThrow()
                                             .entity()
                                             .getTestSteps()
                                             .getFirst()
                                             .getDetails();

        DownloadedDocumentTextCheckDetailsEntity documentDetails = (DownloadedDocumentTextCheckDetailsEntity) details;
        assertEquals(true, documentDetails.getCaseSensitive());
    }

    @Test
    @DisplayName("Copy To Stage Should Copy Downloaded Document Text Check Details — No Element Lookup")
    void copyToStage_ShouldCopyDownloadedDocumentTextCheckDetails_NoElementLookup() {
        ElementDatabaseService elementDatabaseService = mock(ElementDatabaseService.class);
        ValueComputationInstructionCopyService instructionCopyService = new ValueComputationInstructionCopyService(
                List.of());
        ActionDetailsCopyService actionDetailsCopyService = new ActionDetailsCopyService(elementDatabaseService,
                instructionCopyService, List.of(new DownloadedDocumentTextCheckDetailsCopyVariant()));
        TestPlanPromotionService service = new TestPlanPromotionService(actionDetailsCopyService);

        TestPlanEntity source = new TestPlanEntity().setId(9L)
                                                    .setApplicationId(1L)
                                                    .setStageId(2L)
                                                    .setLabel("plan")
                                                    .setRetired(true)
                                                    .setTestSteps(List.of(new ActionEntity().setId(100L)
                                                                                            .setActionId(100L + 1)
                                                                                            .setLabel("action-" + 100L)
                                                                                            .setDetails(
                                                                                                    new DownloadedDocumentTextCheckDetailsEntity(
                                                                                                            "report.pdf",
                                                                                                            "approved",
                                                                                                            true))
                                                                                            .setPosition(
                                                                                                    new PositionEntity().setXCoordinatePixels(
                                                                                                            BigDecimal.ONE)
                                                                                                                        .setYCoordinatePixels(
                                                                                                                                BigDecimal.TEN))
                                                                                            .setNextActions(
                                                                                                    List.of())));

        ActionDetailsEntity details = service.copyToStage(source, 3L)
                                             .orElseThrow()
                                             .entity()
                                             .getTestSteps()
                                             .getFirst()
                                             .getDetails();

        DownloadedDocumentTextCheckDetailsEntity documentDetails = (DownloadedDocumentTextCheckDetailsEntity) details;
        verifyNoInteractions(elementDatabaseService);
    }

    @Test
    @DisplayName("Copy To Stage Should Copy Viewport Move Details — Instance Of")
    void copyToStage_ShouldCopyViewportMoveDetails_InstanceOf() {
        ElementDatabaseService elementDatabaseService = mock(ElementDatabaseService.class);
        ValueComputationInstructionCopyService instructionCopyService = new ValueComputationInstructionCopyService(
                List.of());
        ActionDetailsCopyService actionDetailsCopyService = new ActionDetailsCopyService(elementDatabaseService,
                instructionCopyService, List.of(new ViewportMoveDetailsCopyVariant()));
        TestPlanPromotionService service = new TestPlanPromotionService(actionDetailsCopyService);

        TestPlanEntity source = new TestPlanEntity().setId(9L)
                                                    .setApplicationId(1L)
                                                    .setStageId(2L)
                                                    .setLabel("plan")
                                                    .setRetired(true)
                                                    .setTestSteps(List.of(new ActionEntity().setId(100L)
                                                                                            .setActionId(100L + 1)
                                                                                            .setLabel("action-" + 100L)
                                                                                            .setDetails(
                                                                                                    new ViewportMoveDetailsEntity(
                                                                                                            ViewportMove.SCROLL_BY,
                                                                                                            ViewportMoveDirection.DOWN,
                                                                                                            0.5D,
                                                                                                            ViewportMoveUnit.VIEWPORTS,
                                                                                                            250L))
                                                                                            .setPosition(
                                                                                                    new PositionEntity().setXCoordinatePixels(
                                                                                                            BigDecimal.ONE)
                                                                                                                        .setYCoordinatePixels(
                                                                                                                                BigDecimal.TEN))
                                                                                            .setNextActions(
                                                                                                    List.of())));

        ActionDetailsEntity details = service.copyToStage(source, 3L)
                                             .orElseThrow()
                                             .entity()
                                             .getTestSteps()
                                             .getFirst()
                                             .getDetails();

        assertInstanceOf(ViewportMoveDetailsEntity.class, details);
        ViewportMoveDetailsEntity moveDetails = (ViewportMoveDetailsEntity) details;
        verifyNoInteractions(elementDatabaseService);
    }

    @Test
    @DisplayName("Copy To Stage Should Copy Viewport Move Details — Movement")
    void copyToStage_ShouldCopyViewportMoveDetails_Movement() {
        ElementDatabaseService elementDatabaseService = mock(ElementDatabaseService.class);
        ValueComputationInstructionCopyService instructionCopyService = new ValueComputationInstructionCopyService(
                List.of());
        ActionDetailsCopyService actionDetailsCopyService = new ActionDetailsCopyService(elementDatabaseService,
                instructionCopyService, List.of(new ViewportMoveDetailsCopyVariant()));
        TestPlanPromotionService service = new TestPlanPromotionService(actionDetailsCopyService);

        TestPlanEntity source = new TestPlanEntity().setId(9L)
                                                    .setApplicationId(1L)
                                                    .setStageId(2L)
                                                    .setLabel("plan")
                                                    .setRetired(true)
                                                    .setTestSteps(List.of(new ActionEntity().setId(100L)
                                                                                            .setActionId(100L + 1)
                                                                                            .setLabel("action-" + 100L)
                                                                                            .setDetails(
                                                                                                    new ViewportMoveDetailsEntity(
                                                                                                            ViewportMove.SCROLL_BY,
                                                                                                            ViewportMoveDirection.DOWN,
                                                                                                            0.5D,
                                                                                                            ViewportMoveUnit.VIEWPORTS,
                                                                                                            250L))
                                                                                            .setPosition(
                                                                                                    new PositionEntity().setXCoordinatePixels(
                                                                                                            BigDecimal.ONE)
                                                                                                                        .setYCoordinatePixels(
                                                                                                                                BigDecimal.TEN))
                                                                                            .setNextActions(
                                                                                                    List.of())));

        ActionDetailsEntity details = service.copyToStage(source, 3L)
                                             .orElseThrow()
                                             .entity()
                                             .getTestSteps()
                                             .getFirst()
                                             .getDetails();

        ViewportMoveDetailsEntity moveDetails = (ViewportMoveDetailsEntity) details;
        assertEquals(ViewportMove.SCROLL_BY, moveDetails.getMovement());
        verifyNoInteractions(elementDatabaseService);
    }

    @Test
    @DisplayName("Copy To Stage Should Copy Viewport Move Details — Direction")
    void copyToStage_ShouldCopyViewportMoveDetails_Direction() {
        ElementDatabaseService elementDatabaseService = mock(ElementDatabaseService.class);
        ValueComputationInstructionCopyService instructionCopyService = new ValueComputationInstructionCopyService(
                List.of());
        ActionDetailsCopyService actionDetailsCopyService = new ActionDetailsCopyService(elementDatabaseService,
                instructionCopyService, List.of(new ViewportMoveDetailsCopyVariant()));
        TestPlanPromotionService service = new TestPlanPromotionService(actionDetailsCopyService);

        TestPlanEntity source = new TestPlanEntity().setId(9L)
                                                    .setApplicationId(1L)
                                                    .setStageId(2L)
                                                    .setLabel("plan")
                                                    .setRetired(true)
                                                    .setTestSteps(List.of(new ActionEntity().setId(100L)
                                                                                            .setActionId(100L + 1)
                                                                                            .setLabel("action-" + 100L)
                                                                                            .setDetails(
                                                                                                    new ViewportMoveDetailsEntity(
                                                                                                            ViewportMove.SCROLL_BY,
                                                                                                            ViewportMoveDirection.DOWN,
                                                                                                            0.5D,
                                                                                                            ViewportMoveUnit.VIEWPORTS,
                                                                                                            250L))
                                                                                            .setPosition(
                                                                                                    new PositionEntity().setXCoordinatePixels(
                                                                                                            BigDecimal.ONE)
                                                                                                                        .setYCoordinatePixels(
                                                                                                                                BigDecimal.TEN))
                                                                                            .setNextActions(
                                                                                                    List.of())));

        ActionDetailsEntity details = service.copyToStage(source, 3L)
                                             .orElseThrow()
                                             .entity()
                                             .getTestSteps()
                                             .getFirst()
                                             .getDetails();

        ViewportMoveDetailsEntity moveDetails = (ViewportMoveDetailsEntity) details;
        assertEquals(ViewportMoveDirection.DOWN, moveDetails.getDirection());
        verifyNoInteractions(elementDatabaseService);
    }

    @Test
    @DisplayName("Copy To Stage Should Copy Viewport Move Details — Amount")
    void copyToStage_ShouldCopyViewportMoveDetails_Amount() {
        ElementDatabaseService elementDatabaseService = mock(ElementDatabaseService.class);
        ValueComputationInstructionCopyService instructionCopyService = new ValueComputationInstructionCopyService(
                List.of());
        ActionDetailsCopyService actionDetailsCopyService = new ActionDetailsCopyService(elementDatabaseService,
                instructionCopyService, List.of(new ViewportMoveDetailsCopyVariant()));
        TestPlanPromotionService service = new TestPlanPromotionService(actionDetailsCopyService);

        TestPlanEntity source = new TestPlanEntity().setId(9L)
                                                    .setApplicationId(1L)
                                                    .setStageId(2L)
                                                    .setLabel("plan")
                                                    .setRetired(true)
                                                    .setTestSteps(List.of(new ActionEntity().setId(100L)
                                                                                            .setActionId(100L + 1)
                                                                                            .setLabel("action-" + 100L)
                                                                                            .setDetails(
                                                                                                    new ViewportMoveDetailsEntity(
                                                                                                            ViewportMove.SCROLL_BY,
                                                                                                            ViewportMoveDirection.DOWN,
                                                                                                            0.5D,
                                                                                                            ViewportMoveUnit.VIEWPORTS,
                                                                                                            250L))
                                                                                            .setPosition(
                                                                                                    new PositionEntity().setXCoordinatePixels(
                                                                                                            BigDecimal.ONE)
                                                                                                                        .setYCoordinatePixels(
                                                                                                                                BigDecimal.TEN))
                                                                                            .setNextActions(
                                                                                                    List.of())));

        ActionDetailsEntity details = service.copyToStage(source, 3L)
                                             .orElseThrow()
                                             .entity()
                                             .getTestSteps()
                                             .getFirst()
                                             .getDetails();

        ViewportMoveDetailsEntity moveDetails = (ViewportMoveDetailsEntity) details;
        assertEquals(0.5D, moveDetails.getAmount());
        verifyNoInteractions(elementDatabaseService);
    }

    @Test
    @DisplayName("Copy To Stage Should Copy Viewport Move Details — Unit")
    void copyToStage_ShouldCopyViewportMoveDetails_Unit() {
        ElementDatabaseService elementDatabaseService = mock(ElementDatabaseService.class);
        ValueComputationInstructionCopyService instructionCopyService = new ValueComputationInstructionCopyService(
                List.of());
        ActionDetailsCopyService actionDetailsCopyService = new ActionDetailsCopyService(elementDatabaseService,
                instructionCopyService, List.of(new ViewportMoveDetailsCopyVariant()));
        TestPlanPromotionService service = new TestPlanPromotionService(actionDetailsCopyService);

        TestPlanEntity source = new TestPlanEntity().setId(9L)
                                                    .setApplicationId(1L)
                                                    .setStageId(2L)
                                                    .setLabel("plan")
                                                    .setRetired(true)
                                                    .setTestSteps(List.of(new ActionEntity().setId(100L)
                                                                                            .setActionId(100L + 1)
                                                                                            .setLabel("action-" + 100L)
                                                                                            .setDetails(
                                                                                                    new ViewportMoveDetailsEntity(
                                                                                                            ViewportMove.SCROLL_BY,
                                                                                                            ViewportMoveDirection.DOWN,
                                                                                                            0.5D,
                                                                                                            ViewportMoveUnit.VIEWPORTS,
                                                                                                            250L))
                                                                                            .setPosition(
                                                                                                    new PositionEntity().setXCoordinatePixels(
                                                                                                            BigDecimal.ONE)
                                                                                                                        .setYCoordinatePixels(
                                                                                                                                BigDecimal.TEN))
                                                                                            .setNextActions(
                                                                                                    List.of())));

        ActionDetailsEntity details = service.copyToStage(source, 3L)
                                             .orElseThrow()
                                             .entity()
                                             .getTestSteps()
                                             .getFirst()
                                             .getDetails();

        ViewportMoveDetailsEntity moveDetails = (ViewportMoveDetailsEntity) details;
        assertEquals(ViewportMoveUnit.VIEWPORTS, moveDetails.getUnit());
        verifyNoInteractions(elementDatabaseService);
    }

    @Test
    @DisplayName("Copy To Stage Should Copy Viewport Move Details — Delay After Move Millis")
    void copyToStage_ShouldCopyViewportMoveDetails_DelayAfterMoveMillis() {
        ElementDatabaseService elementDatabaseService = mock(ElementDatabaseService.class);
        ValueComputationInstructionCopyService instructionCopyService = new ValueComputationInstructionCopyService(
                List.of());
        ActionDetailsCopyService actionDetailsCopyService = new ActionDetailsCopyService(elementDatabaseService,
                instructionCopyService, List.of(new ViewportMoveDetailsCopyVariant()));
        TestPlanPromotionService service = new TestPlanPromotionService(actionDetailsCopyService);

        TestPlanEntity source = new TestPlanEntity().setId(9L)
                                                    .setApplicationId(1L)
                                                    .setStageId(2L)
                                                    .setLabel("plan")
                                                    .setRetired(true)
                                                    .setTestSteps(List.of(new ActionEntity().setId(100L)
                                                                                            .setActionId(100L + 1)
                                                                                            .setLabel("action-" + 100L)
                                                                                            .setDetails(
                                                                                                    new ViewportMoveDetailsEntity(
                                                                                                            ViewportMove.SCROLL_BY,
                                                                                                            ViewportMoveDirection.DOWN,
                                                                                                            0.5D,
                                                                                                            ViewportMoveUnit.VIEWPORTS,
                                                                                                            250L))
                                                                                            .setPosition(
                                                                                                    new PositionEntity().setXCoordinatePixels(
                                                                                                            BigDecimal.ONE)
                                                                                                                        .setYCoordinatePixels(
                                                                                                                                BigDecimal.TEN))
                                                                                            .setNextActions(
                                                                                                    List.of())));

        ActionDetailsEntity details = service.copyToStage(source, 3L)
                                             .orElseThrow()
                                             .entity()
                                             .getTestSteps()
                                             .getFirst()
                                             .getDetails();

        ViewportMoveDetailsEntity moveDetails = (ViewportMoveDetailsEntity) details;
        assertEquals(250L, moveDetails.getDelayAfterMoveMillis());
        verifyNoInteractions(elementDatabaseService);
    }

    @Test
    @DisplayName("Copy To Stage Should Copy Coordinate Click Details Without Element Lookup")
    void copyToStage_ShouldCopyCoordinateClickDetailsWithoutElementLookup() {
        ElementDatabaseService elementDatabaseService = mock(ElementDatabaseService.class);
        ValueComputationInstructionCopyService instructionCopyService = new ValueComputationInstructionCopyService(
                List.of());
        ActionDetailsCopyService actionDetailsCopyService = new ActionDetailsCopyService(elementDatabaseService,
                instructionCopyService, List.of(new CoordinateClickDetailsCopyVariant()));
        TestPlanPromotionService service = new TestPlanPromotionService(actionDetailsCopyService);

        TestPlanEntity source = new TestPlanEntity().setId(9L)
                                                    .setApplicationId(1L)
                                                    .setStageId(2L)
                                                    .setLabel("plan")
                                                    .setRetired(true)
                                                    .setTestSteps(List.of(new ActionEntity().setId(100L)
                                                                                            .setActionId(100L + 1)
                                                                                            .setLabel("action-" + 100L)
                                                                                            .setDetails(
                                                                                                    new CoordinateClickDetailsEntity(
                                                                                                            12, 34))
                                                                                            .setPosition(
                                                                                                    new PositionEntity().setXCoordinatePixels(
                                                                                                            BigDecimal.ONE)
                                                                                                                        .setYCoordinatePixels(
                                                                                                                                BigDecimal.TEN))
                                                                                            .setNextActions(
                                                                                                    List.of())));

        ActionDetailsEntity details = service.copyToStage(source, 3L)
                                             .orElseThrow()
                                             .entity()
                                             .getTestSteps()
                                             .getFirst()
                                             .getDetails();

        CoordinateClickDetailsEntity coordinateDetails = assertInstanceOf(CoordinateClickDetailsEntity.class, details);
        assertEquals(12, coordinateDetails.getXCoordinate());
        assertEquals(34, coordinateDetails.getYCoordinate());
        verifyNoInteractions(elementDatabaseService);
    }

    @Test
    @DisplayName("Copy To Stage Should Copy Resize Viewport Details Without Element Lookup")
    void copyToStage_ShouldCopyResizeViewportDetailsWithoutElementLookup() {
        ElementDatabaseService elementDatabaseService = mock(ElementDatabaseService.class);
        ValueComputationInstructionCopyService instructionCopyService = new ValueComputationInstructionCopyService(
                List.of());
        ActionDetailsCopyService actionDetailsCopyService = new ActionDetailsCopyService(elementDatabaseService,
                instructionCopyService, List.of(new ResizeViewportDetailsCopyVariant()));
        TestPlanPromotionService service = new TestPlanPromotionService(actionDetailsCopyService);

        TestPlanEntity source = new TestPlanEntity().setId(9L)
                                                    .setApplicationId(1L)
                                                    .setStageId(2L)
                                                    .setLabel("plan")
                                                    .setRetired(true)
                                                    .setTestSteps(List.of(new ActionEntity().setId(100L)
                                                                                            .setActionId(100L + 1)
                                                                                            .setLabel("action-" + 100L)
                                                                                            .setDetails(
                                                                                                    new ResizeViewportDetailsEntity(
                                                                                                            800, 600))
                                                                                            .setPosition(
                                                                                                    new PositionEntity().setXCoordinatePixels(
                                                                                                            BigDecimal.ONE)
                                                                                                                        .setYCoordinatePixels(
                                                                                                                                BigDecimal.TEN))
                                                                                            .setNextActions(
                                                                                                    List.of())));

        ActionDetailsEntity details = service.copyToStage(source, 3L)
                                             .orElseThrow()
                                             .entity()
                                             .getTestSteps()
                                             .getFirst()
                                             .getDetails();

        ResizeViewportDetailsEntity resizeDetails = assertInstanceOf(ResizeViewportDetailsEntity.class, details);
        assertEquals(800, resizeDetails.getViewportWidth());
        assertEquals(600, resizeDetails.getViewportHeight());
        verifyNoInteractions(elementDatabaseService);
    }

    @Test
    @DisplayName("Copy To Stage Should Retain Null Value Computation")
    void copyToStage_ShouldRetainNullValueComputation() {
        ElementDatabaseService elementDatabaseService = mock(ElementDatabaseService.class);
        ValueComputationInstructionCopyService instructionCopyService = new ValueComputationInstructionCopyService(
                List.of());
        ActionDetailsCopyService actionDetailsCopyService = new ActionDetailsCopyService(elementDatabaseService,
                instructionCopyService, List.of(new CookieSearchDetailsCopyVariant()));
        TestPlanPromotionService service = new TestPlanPromotionService(actionDetailsCopyService);

        TestPlanEntity source = new TestPlanEntity().setId(9L)
                                                    .setApplicationId(1L)
                                                    .setStageId(2L)
                                                    .setLabel("plan")
                                                    .setRetired(true)
                                                    .setTestSteps(List.of(new ActionEntity().setId(100L)
                                                                                            .setActionId(100L + 1)
                                                                                            .setLabel("action-" + 100L)
                                                                                            .setDetails(
                                                                                                    new CookieSearchDetailsEntity(
                                                                                                            "cookie",
                                                                                                            null))
                                                                                            .setPosition(
                                                                                                    new PositionEntity().setXCoordinatePixels(
                                                                                                            BigDecimal.ONE)
                                                                                                                        .setYCoordinatePixels(
                                                                                                                                BigDecimal.TEN))
                                                                                            .setNextActions(
                                                                                                    List.of())));

        CookieSearchDetailsEntity details = (CookieSearchDetailsEntity) service.copyToStage(source, 3L)
                                                                               .orElseThrow()
                                                                               .entity()
                                                                               .getTestSteps()
                                                                               .getFirst()
                                                                               .getDetails();

        assertNull(details.getValueComputation());
    }

    @Test
    @DisplayName("Copy To Stage Should Throw When Value Computation Instruction Is Unknown")
    void copyToStage_ShouldThrow_WhenValueComputationInstructionIsUnknown() {
        ElementDatabaseService elementDatabaseService = mock(ElementDatabaseService.class);
        ValueComputationInstructionCopyService instructionCopyService = new ValueComputationInstructionCopyService(
                List.of());
        ActionDetailsCopyService actionDetailsCopyService = new ActionDetailsCopyService(elementDatabaseService,
                instructionCopyService, List.of(new CookieSearchDetailsCopyVariant()));
        TestPlanPromotionService service = new TestPlanPromotionService(actionDetailsCopyService);

        TestPlanEntity source = new TestPlanEntity().setId(9L)
                                                    .setApplicationId(1L)
                                                    .setStageId(2L)
                                                    .setLabel("plan")
                                                    .setRetired(true)
                                                    .setTestSteps(List.of(new ActionEntity().setId(100L)
                                                                                            .setActionId(100L + 1)
                                                                                            .setLabel("action-" + 100L)
                                                                                            .setDetails(
                                                                                                    new CookieSearchDetailsEntity(
                                                                                                            "cookie",
                                                                                                            new UnknownInstructionEntity()))
                                                                                            .setPosition(
                                                                                                    new PositionEntity().setXCoordinatePixels(
                                                                                                            BigDecimal.ONE)
                                                                                                                        .setYCoordinatePixels(
                                                                                                                                BigDecimal.TEN))
                                                                                            .setNextActions(
                                                                                                    List.of())));

        IllegalStateException exception = assertThrows(IllegalStateException.class,
                () -> service.copyToStage(source, 3L));

        assertTrue(exception.getMessage()
                            .contains(UnknownInstructionEntity.class.getName()));
    }

    @Test
    @DisplayName("Copy To Stage Should Return Empty When Action Details Are Unknown")
    void copyToStage_ShouldReturnEmpty_WhenActionDetailsAreUnknown() {
        ElementDatabaseService elementDatabaseService = mock(ElementDatabaseService.class);
        ValueComputationInstructionCopyService instructionCopyService = new ValueComputationInstructionCopyService(
                List.of());
        ActionDetailsCopyService actionDetailsCopyService = new ActionDetailsCopyService(elementDatabaseService,
                instructionCopyService, List.of());
        TestPlanPromotionService service = new TestPlanPromotionService(actionDetailsCopyService);

        TestPlanEntity source = new TestPlanEntity().setId(9L)
                                                    .setApplicationId(1L)
                                                    .setStageId(2L)
                                                    .setLabel("plan")
                                                    .setRetired(true)
                                                    .setTestSteps(List.of(new ActionEntity().setId(100L)
                                                                                            .setActionId(100L + 1)
                                                                                            .setLabel("action-" + 100L)
                                                                                            .setDetails(
                                                                                                    new UnknownDetailsEntity())
                                                                                            .setPosition(
                                                                                                    new PositionEntity().setXCoordinatePixels(
                                                                                                            BigDecimal.ONE)
                                                                                                                        .setYCoordinatePixels(
                                                                                                                                BigDecimal.TEN))
                                                                                            .setNextActions(
                                                                                                    List.of())));

        Optional<TestPlanCopy> result = service.copyToStage(source, 3L);

        assertTrue(result.isEmpty());
    }

    @Test
    @DisplayName("Copy To Stage Should Return Empty When Next Action References Unknown Source Action")
    void copyToStage_ShouldReturnEmpty_WhenNextActionReferencesUnknownSourceAction() {
        ElementDatabaseService elementDatabaseService = mock(ElementDatabaseService.class);
        ValueComputationInstructionCopyService instructionCopyService = new ValueComputationInstructionCopyService(
                List.of());
        ActionDetailsCopyService actionDetailsCopyService = new ActionDetailsCopyService(elementDatabaseService,
                instructionCopyService, List.of(new ExplicitWaitDetailsCopyVariant()));
        TestPlanPromotionService service = new TestPlanPromotionService(actionDetailsCopyService);

        TestPlanEntity source = new TestPlanEntity().setId(9L)
                                                    .setApplicationId(1L)
                                                    .setStageId(2L)
                                                    .setLabel("plan")
                                                    .setRetired(true)
                                                    .setTestSteps(List.of(new ActionEntity().setId(100L)
                                                                                            .setActionId(100L + 1)
                                                                                            .setLabel("action-" + 100L)
                                                                                            .setDetails(
                                                                                                    new ExplicitWaitDetailsEntity(
                                                                                                            100L))
                                                                                            .setPosition(
                                                                                                    new PositionEntity().setXCoordinatePixels(
                                                                                                            BigDecimal.ONE)
                                                                                                                        .setYCoordinatePixels(
                                                                                                                                BigDecimal.TEN))
                                                                                            .setNextActions(List.of())
                                                                                            .setNextActions(
                                                                                                    List.of(200L))));

        Optional<TestPlanCopy> result = service.copyToStage(source, 3L);

        assertTrue(result.isEmpty());
    }

    @Test
    @DisplayName("Should Reconnect Copied Actions when Their Order Changes After Copying")
    void shouldReconnectCopiedActions_whenTheirOrderChangesAfterCopying() {
        ElementDatabaseService elementDatabaseService = mock(ElementDatabaseService.class);
        ValueComputationInstructionCopyService instructionCopyService = new ValueComputationInstructionCopyService(
                List.of());
        ActionDetailsCopyService actionDetailsCopyService = new ActionDetailsCopyService(elementDatabaseService,
                instructionCopyService, List.of(new ExplicitWaitDetailsCopyVariant()));
        TestPlanPromotionService service = new TestPlanPromotionService(actionDetailsCopyService);

        ActionEntity firstSource = new ActionEntity().setId(100L)
                                                     .setActionId(100L + 1)
                                                     .setLabel("action-" + 100L)
                                                     .setDetails(new ExplicitWaitDetailsEntity(10L))
                                                     .setPosition(
                                                             new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                                                                                 .setYCoordinatePixels(BigDecimal.TEN))
                                                     .setNextActions(List.of())
                                                     .setNextActions(List.of(200L));
        ActionEntity secondSource = new ActionEntity().setId(200L)
                                                      .setActionId(200L + 1)
                                                      .setLabel("action-" + 200L)
                                                      .setDetails(new ExplicitWaitDetailsEntity(20L))
                                                      .setPosition(
                                                              new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                                                                                  .setYCoordinatePixels(BigDecimal.TEN))
                                                      .setNextActions(List.of());
        TestPlanEntity source = new TestPlanEntity().setId(9L)
                                                    .setApplicationId(1L)
                                                    .setStageId(2L)
                                                    .setLabel("plan")
                                                    .setRetired(true)
                                                    .setTestSteps(List.of(firstSource, secondSource));
        TestPlanCopy copy = service.copyToStage(source, 3L)
                                   .orElseThrow();
        TestPlanEntity copiedPlan = copy.entity();
        ActionEntity firstCopy = copiedPlan.getTestSteps()
                                           .get(0)
                                           .setId(101L);
        ActionEntity secondCopy = copiedPlan.getTestSteps()
                                            .get(1)
                                            .setId(201L);
        copiedPlan.setId(900L)
                  .setTestSteps(List.of(secondCopy, firstCopy));

        copy.resolveNextActions();

        org.assertj.core.api.Assertions.assertThat(firstCopy.getNextActions())
                                       .containsExactly(201L);
    }

    private static class UnknownDetailsEntity extends ActionDetailsEntity {

    }

    private static class UnknownInstructionEntity extends ValueComputationInstructionEntity {

    }

}

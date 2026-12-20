package io.github.yaforster.trails.adapter.mysql.result.run;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import io.github.yaforster.trails.core.persisted.PersistedTestRunStatistics;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

class TestRunStatisticsCalculatorTest {

    private final TestRunResultRepository repository = Mockito.mock(TestRunResultRepository.class);
    private final TestRunStatisticsCalculator calculator = new TestRunStatisticsCalculator(repository);

    @Test
    @DisplayName("Calculate Should Aggregate Run Counts By Status (application id)")
    void calculate_ShouldAggregateRunCountsByStatus_ApplicationId() {
        when(repository.countByApplicationIdAndStageIdAndTestPlanId(1L, 2L, 3L)).thenReturn(9L);
        when(repository.countByApplicationIdAndStageIdAndTestPlanIdAndStatus(1L, 2L, 3L, TestRunStatus.SUCCESS))
                .thenReturn(4L);
        when(repository.countByApplicationIdAndStageIdAndTestPlanIdAndStatus(1L, 2L, 3L, TestRunStatus.PARTIAL_SUCCESS))
                .thenReturn(3L);
        when(repository.countByApplicationIdAndStageIdAndTestPlanIdAndStatus(1L, 2L, 3L, TestRunStatus.FAILURE))
                .thenReturn(2L);

        PersistedTestRunStatistics result = calculator.calculate(1L, 2L, 3L);
        assertEquals(1L, result.applicationId());
    }

    @Test
    @DisplayName("Calculate Should Aggregate Run Counts By Status (stage id)")
    void calculate_ShouldAggregateRunCountsByStatus_StageId() {
        when(repository.countByApplicationIdAndStageIdAndTestPlanId(1L, 2L, 3L)).thenReturn(9L);
        when(repository.countByApplicationIdAndStageIdAndTestPlanIdAndStatus(1L, 2L, 3L, TestRunStatus.SUCCESS))
                .thenReturn(4L);
        when(repository.countByApplicationIdAndStageIdAndTestPlanIdAndStatus(1L, 2L, 3L, TestRunStatus.PARTIAL_SUCCESS))
                .thenReturn(3L);
        when(repository.countByApplicationIdAndStageIdAndTestPlanIdAndStatus(1L, 2L, 3L, TestRunStatus.FAILURE))
                .thenReturn(2L);

        PersistedTestRunStatistics result = calculator.calculate(1L, 2L, 3L);
        assertEquals(2L, result.stageId());
    }

    @Test
    @DisplayName("Calculate Should Aggregate Run Counts By Status (test plan id)")
    void calculate_ShouldAggregateRunCountsByStatus_TestPlanId() {
        when(repository.countByApplicationIdAndStageIdAndTestPlanId(1L, 2L, 3L)).thenReturn(9L);
        when(repository.countByApplicationIdAndStageIdAndTestPlanIdAndStatus(1L, 2L, 3L, TestRunStatus.SUCCESS))
                .thenReturn(4L);
        when(repository.countByApplicationIdAndStageIdAndTestPlanIdAndStatus(1L, 2L, 3L, TestRunStatus.PARTIAL_SUCCESS))
                .thenReturn(3L);
        when(repository.countByApplicationIdAndStageIdAndTestPlanIdAndStatus(1L, 2L, 3L, TestRunStatus.FAILURE))
                .thenReturn(2L);

        PersistedTestRunStatistics result = calculator.calculate(1L, 2L, 3L);
        assertEquals(3L, result.testPlanId());
    }

    @Test
    @DisplayName("Calculate Should Aggregate Run Counts By Status (total runs)")
    void calculate_ShouldAggregateRunCountsByStatus_TotalRuns() {
        when(repository.countByApplicationIdAndStageIdAndTestPlanId(1L, 2L, 3L)).thenReturn(9L);
        when(repository.countByApplicationIdAndStageIdAndTestPlanIdAndStatus(1L, 2L, 3L, TestRunStatus.SUCCESS))
                .thenReturn(4L);
        when(repository.countByApplicationIdAndStageIdAndTestPlanIdAndStatus(1L, 2L, 3L, TestRunStatus.PARTIAL_SUCCESS))
                .thenReturn(3L);
        when(repository.countByApplicationIdAndStageIdAndTestPlanIdAndStatus(1L, 2L, 3L, TestRunStatus.FAILURE))
                .thenReturn(2L);

        PersistedTestRunStatistics result = calculator.calculate(1L, 2L, 3L);
        assertEquals(9L, result.totalRuns());
    }

    @Test
    @DisplayName("Calculate Should Aggregate Run Counts By Status (successful runs)")
    void calculate_ShouldAggregateRunCountsByStatus_SuccessfulRuns() {
        when(repository.countByApplicationIdAndStageIdAndTestPlanId(1L, 2L, 3L)).thenReturn(9L);
        when(repository.countByApplicationIdAndStageIdAndTestPlanIdAndStatus(1L, 2L, 3L, TestRunStatus.SUCCESS))
                .thenReturn(4L);
        when(repository.countByApplicationIdAndStageIdAndTestPlanIdAndStatus(1L, 2L, 3L, TestRunStatus.PARTIAL_SUCCESS))
                .thenReturn(3L);
        when(repository.countByApplicationIdAndStageIdAndTestPlanIdAndStatus(1L, 2L, 3L, TestRunStatus.FAILURE))
                .thenReturn(2L);

        PersistedTestRunStatistics result = calculator.calculate(1L, 2L, 3L);
        assertEquals(4L, result.successfulRuns());
    }

    @Test
    @DisplayName("Calculate Should Aggregate Run Counts By Status (partial success runs)")
    void calculate_ShouldAggregateRunCountsByStatus_PartialSuccessRuns() {
        when(repository.countByApplicationIdAndStageIdAndTestPlanId(1L, 2L, 3L)).thenReturn(9L);
        when(repository.countByApplicationIdAndStageIdAndTestPlanIdAndStatus(1L, 2L, 3L, TestRunStatus.SUCCESS))
                .thenReturn(4L);
        when(repository.countByApplicationIdAndStageIdAndTestPlanIdAndStatus(1L, 2L, 3L, TestRunStatus.PARTIAL_SUCCESS))
                .thenReturn(3L);
        when(repository.countByApplicationIdAndStageIdAndTestPlanIdAndStatus(1L, 2L, 3L, TestRunStatus.FAILURE))
                .thenReturn(2L);

        PersistedTestRunStatistics result = calculator.calculate(1L, 2L, 3L);
        assertEquals(3L, result.partialSuccessRuns());
    }

    @Test
    @DisplayName("Calculate Should Aggregate Run Counts By Status (failed runs)")
    void calculate_ShouldAggregateRunCountsByStatus_FailedRuns() {
        when(repository.countByApplicationIdAndStageIdAndTestPlanId(1L, 2L, 3L)).thenReturn(9L);
        when(repository.countByApplicationIdAndStageIdAndTestPlanIdAndStatus(1L, 2L, 3L, TestRunStatus.SUCCESS))
                .thenReturn(4L);
        when(repository.countByApplicationIdAndStageIdAndTestPlanIdAndStatus(1L, 2L, 3L, TestRunStatus.PARTIAL_SUCCESS))
                .thenReturn(3L);
        when(repository.countByApplicationIdAndStageIdAndTestPlanIdAndStatus(1L, 2L, 3L, TestRunStatus.FAILURE))
                .thenReturn(2L);

        PersistedTestRunStatistics result = calculator.calculate(1L, 2L, 3L);
        assertEquals(2L, result.failedRuns());
    }

}

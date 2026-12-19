package io.github.yaforster.trails.adapter.mysql.result.run;

import io.github.yaforster.trails.core.data.ResultIndicator;
import io.github.yaforster.trails.core.persisted.PersistedTestRunResult;
import io.github.yaforster.trails.core.test.TestRunResult;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.sql.Timestamp;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.when;

class TestRunResultEntityMapperTest {

    private final ResultIndicatorMapper resultIndicatorMapper = Mockito.mock(ResultIndicatorMapper.class);
    private final TestRunResultEntityMapper mapper = new TestRunResultEntityMapper(resultIndicatorMapper);

    @Test
    @DisplayName("To Persisted Should Map Entity To Persisted Result (id)")
    void toPersisted_ShouldMapEntityToPersistedResult_Id() {
        Timestamp timestamp = Timestamp.valueOf("2026-01-02 03:04:05");
        TestRunResultEntity entity = new TestRunResultEntity(44L, 11L, 22L, 33L, timestamp, TestRunStatus.SUCCESS,
                "label", java.util.Set.of());
        when(resultIndicatorMapper.toResultIndicator(TestRunStatus.SUCCESS)).thenReturn(ResultIndicator.SUCCESS);

        PersistedTestRunResult result = mapper.toPersisted(entity);
        assertEquals(44L, result.id());
    }

    @Test
    @DisplayName("To Persisted Should Map Entity To Persisted Result (application id)")
    void toPersisted_ShouldMapEntityToPersistedResult_ApplicationId() {
        Timestamp timestamp = Timestamp.valueOf("2026-01-02 03:04:05");
        TestRunResultEntity entity = new TestRunResultEntity(44L, 11L, 22L, 33L, timestamp, TestRunStatus.SUCCESS,
                "label", java.util.Set.of());
        when(resultIndicatorMapper.toResultIndicator(TestRunStatus.SUCCESS)).thenReturn(ResultIndicator.SUCCESS);

        PersistedTestRunResult result = mapper.toPersisted(entity);
        assertEquals(11L, result.applicationId());
    }

    @Test
    @DisplayName("To Persisted Should Map Entity To Persisted Result (stage id)")
    void toPersisted_ShouldMapEntityToPersistedResult_StageId() {
        Timestamp timestamp = Timestamp.valueOf("2026-01-02 03:04:05");
        TestRunResultEntity entity = new TestRunResultEntity(44L, 11L, 22L, 33L, timestamp, TestRunStatus.SUCCESS,
                "label", java.util.Set.of());
        when(resultIndicatorMapper.toResultIndicator(TestRunStatus.SUCCESS)).thenReturn(ResultIndicator.SUCCESS);

        PersistedTestRunResult result = mapper.toPersisted(entity);
        assertEquals(22L, result.stageId());
    }

    @Test
    @DisplayName("To Persisted Should Map Entity To Persisted Result (test plan id)")
    void toPersisted_ShouldMapEntityToPersistedResult_TestPlanId() {
        Timestamp timestamp = Timestamp.valueOf("2026-01-02 03:04:05");
        TestRunResultEntity entity = new TestRunResultEntity(44L, 11L, 22L, 33L, timestamp, TestRunStatus.SUCCESS,
                "label", java.util.Set.of());
        when(resultIndicatorMapper.toResultIndicator(TestRunStatus.SUCCESS)).thenReturn(ResultIndicator.SUCCESS);

        PersistedTestRunResult result = mapper.toPersisted(entity);
        assertEquals(33L, result.testPlanId());
    }

    @Test
    @DisplayName("To Persisted Should Map Entity To Persisted Result (timestamp)")
    void toPersisted_ShouldMapEntityToPersistedResult_Timestamp() {
        Timestamp timestamp = Timestamp.valueOf("2026-01-02 03:04:05");
        TestRunResultEntity entity = new TestRunResultEntity(44L, 11L, 22L, 33L, timestamp, TestRunStatus.SUCCESS,
                "label", java.util.Set.of());
        when(resultIndicatorMapper.toResultIndicator(TestRunStatus.SUCCESS)).thenReturn(ResultIndicator.SUCCESS);

        PersistedTestRunResult result = mapper.toPersisted(entity);
        assertEquals(timestamp, result.timestamp());
    }

    @Test
    @DisplayName("To Persisted Should Map Entity To Persisted Result (status)")
    void toPersisted_ShouldMapEntityToPersistedResult_Status() {
        Timestamp timestamp = Timestamp.valueOf("2026-01-02 03:04:05");
        TestRunResultEntity entity = new TestRunResultEntity(44L, 11L, 22L, 33L, timestamp, TestRunStatus.SUCCESS,
                "label", java.util.Set.of());
        when(resultIndicatorMapper.toResultIndicator(TestRunStatus.SUCCESS)).thenReturn(ResultIndicator.SUCCESS);

        PersistedTestRunResult result = mapper.toPersisted(entity);
        assertEquals(ResultIndicator.SUCCESS, result.status());
    }

    @Test
    @DisplayName("To Persisted Should Map Entity To Persisted Result (label)")
    void toPersisted_ShouldMapEntityToPersistedResult_Label() {
        Timestamp timestamp = Timestamp.valueOf("2026-01-02 03:04:05");
        TestRunResultEntity entity = new TestRunResultEntity(44L, 11L, 22L, 33L, timestamp, TestRunStatus.SUCCESS,
                "label", java.util.Set.of());
        when(resultIndicatorMapper.toResultIndicator(TestRunStatus.SUCCESS)).thenReturn(ResultIndicator.SUCCESS);

        PersistedTestRunResult result = mapper.toPersisted(entity);
        assertEquals("label", result.label());
    }

    @Test
    @DisplayName("To Entity Should Map Test Run Result To Entity And Reset ID (id)")
    void toEntity_ShouldMapTestRunResultToEntityAndResetId_IdAbsent() {
        Timestamp timestamp = Timestamp.valueOf("2026-01-02 03:04:05");
        TestRunResult result = new TestRunResult(List.of(), timestamp, ResultIndicator.FAILURE, 101L, 202L, 303L,
                "label");
        when(resultIndicatorMapper.toTestRunStatus(ResultIndicator.FAILURE)).thenReturn(TestRunStatus.FAILURE);

        TestRunResultEntity entity = mapper.toEntity(result);
        assertNull(entity.getId());
    }

    @Test
    @DisplayName("To Entity Should Map Test Run Result To Entity And Reset ID (application id)")
    void toEntity_ShouldMapTestRunResultToEntityAndResetId_ApplicationId() {
        Timestamp timestamp = Timestamp.valueOf("2026-01-02 03:04:05");
        TestRunResult result = new TestRunResult(List.of(), timestamp, ResultIndicator.FAILURE, 101L, 202L, 303L,
                "label");
        when(resultIndicatorMapper.toTestRunStatus(ResultIndicator.FAILURE)).thenReturn(TestRunStatus.FAILURE);

        TestRunResultEntity entity = mapper.toEntity(result);
        assertEquals(101L, entity.getApplicationId());
    }

    @Test
    @DisplayName("To Entity Should Map Test Run Result To Entity And Reset ID (stage id)")
    void toEntity_ShouldMapTestRunResultToEntityAndResetId_StageId() {
        Timestamp timestamp = Timestamp.valueOf("2026-01-02 03:04:05");
        TestRunResult result = new TestRunResult(List.of(), timestamp, ResultIndicator.FAILURE, 101L, 202L, 303L,
                "label");
        when(resultIndicatorMapper.toTestRunStatus(ResultIndicator.FAILURE)).thenReturn(TestRunStatus.FAILURE);

        TestRunResultEntity entity = mapper.toEntity(result);
        assertEquals(202L, entity.getStageId());
    }

    @Test
    @DisplayName("To Entity Should Map Test Run Result To Entity And Reset ID (test plan id)")
    void toEntity_ShouldMapTestRunResultToEntityAndResetId_TestPlanId() {
        Timestamp timestamp = Timestamp.valueOf("2026-01-02 03:04:05");
        TestRunResult result = new TestRunResult(List.of(), timestamp, ResultIndicator.FAILURE, 101L, 202L, 303L,
                "label");
        when(resultIndicatorMapper.toTestRunStatus(ResultIndicator.FAILURE)).thenReturn(TestRunStatus.FAILURE);

        TestRunResultEntity entity = mapper.toEntity(result);
        assertEquals(303L, entity.getTestPlanId());
    }

    @Test
    @DisplayName("To Entity Should Map Test Run Result To Entity And Reset ID (timestamp)")
    void toEntity_ShouldMapTestRunResultToEntityAndResetId_Timestamp() {
        Timestamp timestamp = Timestamp.valueOf("2026-01-02 03:04:05");
        TestRunResult result = new TestRunResult(List.of(), timestamp, ResultIndicator.FAILURE, 101L, 202L, 303L,
                "label");
        when(resultIndicatorMapper.toTestRunStatus(ResultIndicator.FAILURE)).thenReturn(TestRunStatus.FAILURE);

        TestRunResultEntity entity = mapper.toEntity(result);
        assertEquals(timestamp, entity.getTimestamp());
    }

    @Test
    @DisplayName("To Entity Should Map Test Run Result To Entity And Reset ID (status)")
    void toEntity_ShouldMapTestRunResultToEntityAndResetId_Status() {
        Timestamp timestamp = Timestamp.valueOf("2026-01-02 03:04:05");
        TestRunResult result = new TestRunResult(List.of(), timestamp, ResultIndicator.FAILURE, 101L, 202L, 303L,
                "label");
        when(resultIndicatorMapper.toTestRunStatus(ResultIndicator.FAILURE)).thenReturn(TestRunStatus.FAILURE);

        TestRunResultEntity entity = mapper.toEntity(result);
        assertEquals(TestRunStatus.FAILURE, entity.getStatus());
    }

    @Test
    @DisplayName("To Entity Should Map Test Run Result To Entity And Reset ID (label)")
    void toEntity_ShouldMapTestRunResultToEntityAndResetId_Label() {
        Timestamp timestamp = Timestamp.valueOf("2026-01-02 03:04:05");
        TestRunResult result = new TestRunResult(List.of(), timestamp, ResultIndicator.FAILURE, 101L, 202L, 303L,
                "label");
        when(resultIndicatorMapper.toTestRunStatus(ResultIndicator.FAILURE)).thenReturn(TestRunStatus.FAILURE);

        TestRunResultEntity entity = mapper.toEntity(result);
        assertEquals("label", entity.getLabel());
    }

}

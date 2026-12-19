package io.github.yaforster.trails.adapter.mysql.result.testset;

import io.github.yaforster.trails.core.persisted.PersistedTestSetResult;
import io.github.yaforster.trails.core.test.Browser;
import io.github.yaforster.trails.core.test.TestCaseResult;
import io.github.yaforster.trails.core.test.TestSetResult;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.sql.Timestamp;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class TestSetResultEntityMapperTest {

    private final TestSetResultEntityMapper mapper = new TestSetResultEntityMapper();

    @Test
    @DisplayName("A test set without a test case is stored without a test case entity")
    void toEntity_WithoutTestCase_LeavesTestCaseAbsent() {
        TestSetResult result = new TestSetResult(null, 120, Browser.CHROME, "plan");

        TestSetResultEntity entity = mapper.toEntity(5L, result);

        assertNull(entity.getTestCaseResult());
    }

    @Test
    @DisplayName("A test case without a browser keeps its stored browser empty")
    void toEntity_WithoutTestedBrowser_LeavesBrowserAbsent() {
        Timestamp timestamp = Timestamp.valueOf("2026-01-02 03:04:05");
        TestCaseResult testCase = new TestCaseResult(timestamp, null, List.of());
        TestSetResult result = new TestSetResult(testCase, 120, Browser.CHROME, "plan");

        TestSetResultEntity entity = mapper.toEntity(5L, result);

        assertNull(entity.getTestCaseResult()
                         .getTestedInBrowser());
    }

    @Test
    @DisplayName("To Persisted Should Map All Fields (id)")
    void toPersisted_ShouldMapAllFields_Id() {
        Timestamp timestamp = Timestamp.valueOf("2026-01-02 03:04:05");
        TestCaseResultEntity testCaseResult = new TestCaseResultEntity().setTimestamp(timestamp)
                                                                        .setTestedInBrowser("FIREFOX");
        TestSetResultEntity entity = new TestSetResultEntity().setId(1L)
                                                              .setTestCaseResult(testCaseResult)
                                                              .setTotalRunTime(120)
                                                              .setTestRunId(200L)
                                                              .setBrowser("CHROME")
                                                              .setTestPlanLabel("plan-label");

        PersistedTestSetResult result = mapper.toPersisted(entity, 10L, 20L, 30L);
        assertEquals(1L, result.id());
    }

    @Test
    @DisplayName("To Persisted Should Map All Fields (test run id)")
    void toPersisted_ShouldMapAllFields_TestRunId() {
        Timestamp timestamp = Timestamp.valueOf("2026-01-02 03:04:05");
        TestCaseResultEntity testCaseResult = new TestCaseResultEntity().setTimestamp(timestamp)
                                                                        .setTestedInBrowser("FIREFOX");
        TestSetResultEntity entity = new TestSetResultEntity().setId(1L)
                                                              .setTestCaseResult(testCaseResult)
                                                              .setTotalRunTime(120)
                                                              .setTestRunId(200L)
                                                              .setBrowser("CHROME")
                                                              .setTestPlanLabel("plan-label");

        PersistedTestSetResult result = mapper.toPersisted(entity, 10L, 20L, 30L);
        assertEquals(30L, result.testRunId());
    }

    @Test
    @DisplayName("To Persisted Should Map All Fields (application id)")
    void toPersisted_ShouldMapAllFields_ApplicationId() {
        Timestamp timestamp = Timestamp.valueOf("2026-01-02 03:04:05");
        TestCaseResultEntity testCaseResult = new TestCaseResultEntity().setTimestamp(timestamp)
                                                                        .setTestedInBrowser("FIREFOX");
        TestSetResultEntity entity = new TestSetResultEntity().setId(1L)
                                                              .setTestCaseResult(testCaseResult)
                                                              .setTotalRunTime(120)
                                                              .setTestRunId(200L)
                                                              .setBrowser("CHROME")
                                                              .setTestPlanLabel("plan-label");

        PersistedTestSetResult result = mapper.toPersisted(entity, 10L, 20L, 30L);
        assertEquals(10L, result.applicationId());
    }

    @Test
    @DisplayName("To Persisted Should Map All Fields (stage id)")
    void toPersisted_ShouldMapAllFields_StageId() {
        Timestamp timestamp = Timestamp.valueOf("2026-01-02 03:04:05");
        TestCaseResultEntity testCaseResult = new TestCaseResultEntity().setTimestamp(timestamp)
                                                                        .setTestedInBrowser("FIREFOX");
        TestSetResultEntity entity = new TestSetResultEntity().setId(1L)
                                                              .setTestCaseResult(testCaseResult)
                                                              .setTotalRunTime(120)
                                                              .setTestRunId(200L)
                                                              .setBrowser("CHROME")
                                                              .setTestPlanLabel("plan-label");

        PersistedTestSetResult result = mapper.toPersisted(entity, 10L, 20L, 30L);
        assertEquals(20L, result.stageId());
    }

    @Test
    @DisplayName("To Persisted Should Map All Fields (total run time)")
    void toPersisted_ShouldMapAllFields_TotalRunTime() {
        Timestamp timestamp = Timestamp.valueOf("2026-01-02 03:04:05");
        TestCaseResultEntity testCaseResult = new TestCaseResultEntity().setTimestamp(timestamp)
                                                                        .setTestedInBrowser("FIREFOX");
        TestSetResultEntity entity = new TestSetResultEntity().setId(1L)
                                                              .setTestCaseResult(testCaseResult)
                                                              .setTotalRunTime(120)
                                                              .setTestRunId(200L)
                                                              .setBrowser("CHROME")
                                                              .setTestPlanLabel("plan-label");

        PersistedTestSetResult result = mapper.toPersisted(entity, 10L, 20L, 30L);
        assertEquals(120, result.totalRunTime());
    }

    @Test
    @DisplayName("To Persisted Should Map All Fields (browser to run in)")
    void toPersisted_ShouldMapAllFields_BrowserToRunIn() {
        Timestamp timestamp = Timestamp.valueOf("2026-01-02 03:04:05");
        TestCaseResultEntity testCaseResult = new TestCaseResultEntity().setTimestamp(timestamp)
                                                                        .setTestedInBrowser("FIREFOX");
        TestSetResultEntity entity = new TestSetResultEntity().setId(1L)
                                                              .setTestCaseResult(testCaseResult)
                                                              .setTotalRunTime(120)
                                                              .setTestRunId(200L)
                                                              .setBrowser("CHROME")
                                                              .setTestPlanLabel("plan-label");

        PersistedTestSetResult result = mapper.toPersisted(entity, 10L, 20L, 30L);
        assertEquals(Browser.CHROME, result.browserToRunIn());
    }

    @Test
    @DisplayName("To Persisted Should Map All Fields (test plan label)")
    void toPersisted_ShouldMapAllFields_TestPlanLabel() {
        Timestamp timestamp = Timestamp.valueOf("2026-01-02 03:04:05");
        TestCaseResultEntity testCaseResult = new TestCaseResultEntity().setTimestamp(timestamp)
                                                                        .setTestedInBrowser("FIREFOX");
        TestSetResultEntity entity = new TestSetResultEntity().setId(1L)
                                                              .setTestCaseResult(testCaseResult)
                                                              .setTotalRunTime(120)
                                                              .setTestRunId(200L)
                                                              .setBrowser("CHROME")
                                                              .setTestPlanLabel("plan-label");

        PersistedTestSetResult result = mapper.toPersisted(entity, 10L, 20L, 30L);
        assertEquals("plan-label", result.testPlanLabel());
    }

    @Test
    @DisplayName("To Persisted Should Map All Fields (test case timestamp)")
    void toPersisted_ShouldMapAllFields_TestCaseTimestamp() {
        Timestamp timestamp = Timestamp.valueOf("2026-01-02 03:04:05");
        TestCaseResultEntity testCaseResult = new TestCaseResultEntity().setTimestamp(timestamp)
                                                                        .setTestedInBrowser("FIREFOX");
        TestSetResultEntity entity = new TestSetResultEntity().setId(1L)
                                                              .setTestCaseResult(testCaseResult)
                                                              .setTotalRunTime(120)
                                                              .setTestRunId(200L)
                                                              .setBrowser("CHROME")
                                                              .setTestPlanLabel("plan-label");

        PersistedTestSetResult result = mapper.toPersisted(entity, 10L, 20L, 30L);
        assertEquals(timestamp.toInstant()
                              .atOffset(ZoneOffset.UTC),
                result.testCaseTimestamp());
    }

    @Test
    @DisplayName("To Persisted Should Map All Fields (tested in browser)")
    void toPersisted_ShouldMapAllFields_TestedInBrowser() {
        Timestamp timestamp = Timestamp.valueOf("2026-01-02 03:04:05");
        TestCaseResultEntity testCaseResult = new TestCaseResultEntity().setTimestamp(timestamp)
                                                                        .setTestedInBrowser("FIREFOX");
        TestSetResultEntity entity = new TestSetResultEntity().setId(1L)
                                                              .setTestCaseResult(testCaseResult)
                                                              .setTotalRunTime(120)
                                                              .setTestRunId(200L)
                                                              .setBrowser("CHROME")
                                                              .setTestPlanLabel("plan-label");

        PersistedTestSetResult result = mapper.toPersisted(entity, 10L, 20L, 30L);
        assertEquals(Browser.FIREFOX, result.testedInBrowser());
    }

    @Test
    @DisplayName("To Persisted Should Fallback Tested In Browser To Browser To Run In When Test Case Result Is Missing")
    void toPersisted_ShouldFallbackTestedInBrowserToBrowserToRunIn_WhenTestCaseResultIsMissing() {
        TestSetResultEntity entity = new TestSetResultEntity().setId(2L)
                                                              .setTestCaseResult(null)
                                                              .setTotalRunTime(90)
                                                              .setBrowser("EDGE")
                                                              .setTestPlanLabel("plan");

        PersistedTestSetResult result = mapper.toPersisted(entity, 11L, 21L, 31L);

        assertEquals(Browser.EDGE, result.browserToRunIn());
        assertEquals(Browser.EDGE, result.testedInBrowser());
        assertEquals(PersistedTestSetResult.NO_TEST_CASE_TIMESTAMP, result.testCaseTimestamp());
    }

    @Test
    @DisplayName("To Persisted Should Fallback Tested In Browser To Browser To Run In When Test Case Browser Is Blank")
    void toPersisted_ShouldFallbackTestedInBrowserToBrowserToRunIn_WhenTestCaseBrowserIsBlank() {
        Timestamp timestamp = Timestamp.valueOf("2026-05-06 07:08:09");
        TestCaseResultEntity testCaseResult = new TestCaseResultEntity().setTimestamp(timestamp)
                                                                        .setTestedInBrowser(" ");
        TestSetResultEntity entity = new TestSetResultEntity().setId(3L)
                                                              .setTestCaseResult(testCaseResult)
                                                              .setTotalRunTime(60)
                                                              .setBrowser("FIREFOX")
                                                              .setTestPlanLabel("plan");

        PersistedTestSetResult result = mapper.toPersisted(entity, 12L, 22L, 32L);

        assertEquals(Browser.FIREFOX, result.browserToRunIn());
        assertEquals(Browser.FIREFOX, result.testedInBrowser());
        assertEquals(OffsetDateTime.ofInstant(timestamp.toInstant(), ZoneOffset.UTC), result.testCaseTimestamp());
    }

    @Test
    @DisplayName("To Persisted Should Throw For Null Browser To Run In")
    void toPersisted_ShouldThrowForNullBrowserToRunIn() {
        TestSetResultEntity entity = new TestSetResultEntity().setBrowser(null);

        assertThrows(IllegalArgumentException.class, () -> mapper.toPersisted(entity, 1L, 2L, 3L));
    }

    @Test
    @DisplayName("To Persisted Should Throw For Unsupported Browser To Run In")
    void toPersisted_ShouldThrowForUnsupportedBrowserToRunIn() {
        TestSetResultEntity entity = new TestSetResultEntity().setBrowser("SAFARI");

        assertThrows(IllegalArgumentException.class, () -> mapper.toPersisted(entity, 1L, 2L, 3L));
    }

}

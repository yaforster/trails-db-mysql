package io.github.yaforster.trails.adapter.mysql.result.run;

import io.github.yaforster.trails.core.data.ResultIndicator;
import io.github.yaforster.trails.core.persisted.PersistedTestRunResult;
import io.github.yaforster.trails.core.test.TestRunResult;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;
import java.util.List;

@AllArgsConstructor
@Component
public class TestRunResultEntityMapper {

    private final ResultIndicatorMapper resultIndicatorMapper;

    public PersistedTestRunResult toPersisted(TestRunResultEntity entity) {
        ResultIndicator indicator = resultIndicatorMapper.toResultIndicator(entity.getStatus());
        return new PersistedTestRunResult(
                entity.getId(), entity.getApplicationId(), entity.getStageId(), entity.getTestPlanId(),
                entity.getTimestamp(), indicator, entity.getLabel(), entity.getTags()
                                                                           .stream()
                                                                           .map(tag -> tag.getId())
                                                                           .sorted()
                                                                           .toList());
    }

    public TestRunResultEntity toEntity(TestRunResult result) {
        TestRunStatus status = resultIndicatorMapper.toTestRunStatus(result.indicator());
        return new TestRunResultEntity().setApplicationId(result.applicationID())
                                        .setStageId(result.stageID())
                                        .setTestPlanId(result.testPlanID())
                                        .setTimestamp(result.timestamp())
                                        .setStatus(status)
                                        .setLabel(result.label());
    }

}

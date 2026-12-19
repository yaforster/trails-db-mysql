package io.github.yaforster.trails.adapter.mysql.result.action;

import io.github.yaforster.trails.adapter.mysql.result.action.variant.ResultEntityVariantMapper;
import io.github.yaforster.trails.core.test.Result;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@AllArgsConstructor
public class ResultEntityMapper {

    private final List<ResultEntityVariantMapper> variants;

    public ResultEntity toEntity(Long testPathResultId, int executionOrder, Result result) {
        Optional<ResultEntityVariantMapper> variant = variants.stream()
                                                              .filter(candidate -> candidate.supports(result))
                                                              .findFirst();
        ResultEntity entity = variant.map(candidate -> candidate.toEntity(result))
                                     .orElseGet(TechnicalFailureEntity::new);

        entity.setTestPathResultId(testPathResultId);
        entity.setExecutionOrder(executionOrder);
        entity.setActionId(result.getActionID());
        entity.setLabel(result.getLabel());
        entity.setMessage(result.getResultMessage());
        return entity;
    }

}

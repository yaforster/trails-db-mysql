package io.github.yaforster.trails.adapter.mysql.result.action;

import io.github.yaforster.trails.core.persisted.ActionResultType;
import io.github.yaforster.trails.core.persisted.PersistedActionResult;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class PersistedActionResultMapper {

    private static final String UNKNOWN_TECHNICAL_FAILURE_MESSAGE = "The cause of the error could not be identified.";
    private final ActionResultTypeMapper actionResultTypeMapper;

    public PersistedActionResult fromEntity(ResultEntity entity) {
        ActionResultType resultType = actionResultTypeMapper.fromEntity(entity);
        Optional<String> failureMessage = mapExceptionMessage(entity);
        String persistedFailureMessage = failureMessage.orElse(null);
        Long resultId = entity.getId();
        Long pathId = entity.getTestPathResultId();
        Long actionId = entity.getActionId();
        String label = entity.getLabel();
        String message = entity.getMessage();
        return new PersistedActionResult(resultId, pathId, actionId, label, message, resultType,
                persistedFailureMessage);
    }

    private Optional<String> mapExceptionMessage(ResultEntity entity) {
        if (entity instanceof TechnicalFailureEntity technicalFailure) {
            return Optional.of(getTechnicalFailureMessage(technicalFailure));
        }
        return Optional.empty();
    }

    private String getTechnicalFailureMessage(TechnicalFailureEntity technicalFailure) {
        String exceptionMessage = technicalFailure.getExceptionMessageFromAction();
        if (exceptionMessage == null || exceptionMessage.isBlank()) {
            return UNKNOWN_TECHNICAL_FAILURE_MESSAGE;
        }
        return exceptionMessage;
    }

}

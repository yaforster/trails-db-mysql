package io.github.yaforster.trails.adapter.mysql.result.action;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import io.github.yaforster.trails.core.persisted.ActionResultType;
import io.github.yaforster.trails.core.persisted.PersistedActionResult;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

class PersistedActionResultMapperTest {

    private final PersistedActionResultMapper mapper = new PersistedActionResultMapper(new ActionResultTypeMapper());

    @Test
    @DisplayName("From Entity Should Map Success Entity (id)")
    void fromEntity_ShouldMapSuccessEntity_Id() {
        SuccessEntity entity = new SuccessEntity();
        entity.setId(1L);
        entity.setTestPathResultId(2L);
        entity.setActionId(3L);
        entity.setLabel("label");
        entity.setMessage("ok");

        PersistedActionResult result = mapper.fromEntity(entity);
        assertEquals(entity.getId(), result.id());
    }

    @Test
    @DisplayName("From Entity Should Map Success Entity (test path result id)")
    void fromEntity_ShouldMapSuccessEntity_TestPathResultId() {
        SuccessEntity entity = new SuccessEntity();
        entity.setId(1L);
        entity.setTestPathResultId(2L);
        entity.setActionId(3L);
        entity.setLabel("label");
        entity.setMessage("ok");

        PersistedActionResult result = mapper.fromEntity(entity);
        assertEquals(entity.getTestPathResultId(), result.testPathResultId());
    }

    @Test
    @DisplayName("From Entity Should Map Success Entity (action id)")
    void fromEntity_ShouldMapSuccessEntity_ActionId() {
        SuccessEntity entity = new SuccessEntity();
        entity.setId(1L);
        entity.setTestPathResultId(2L);
        entity.setActionId(3L);
        entity.setLabel("label");
        entity.setMessage("ok");

        PersistedActionResult result = mapper.fromEntity(entity);
        assertEquals(entity.getActionId(), result.actionId());
    }

    @Test
    @DisplayName("From Entity Should Map Success Entity (label)")
    void fromEntity_ShouldMapSuccessEntity_Label() {
        SuccessEntity entity = new SuccessEntity();
        entity.setId(1L);
        entity.setTestPathResultId(2L);
        entity.setActionId(3L);
        entity.setLabel("label");
        entity.setMessage("ok");

        PersistedActionResult result = mapper.fromEntity(entity);
        assertEquals(entity.getLabel(), result.label());
    }

    @Test
    @DisplayName("From Entity Should Map Success Entity (message)")
    void fromEntity_ShouldMapSuccessEntity_Message() {
        SuccessEntity entity = new SuccessEntity();
        entity.setId(1L);
        entity.setTestPathResultId(2L);
        entity.setActionId(3L);
        entity.setLabel("label");
        entity.setMessage("ok");

        PersistedActionResult result = mapper.fromEntity(entity);
        assertEquals(entity.getMessage(), result.message());
    }

    @Test
    @DisplayName("From Entity Should Map Success Entity (result type)")
    void fromEntity_ShouldMapSuccessEntity_ResultType() {
        SuccessEntity entity = new SuccessEntity();
        entity.setId(1L);
        entity.setTestPathResultId(2L);
        entity.setActionId(3L);
        entity.setLabel("label");
        entity.setMessage("ok");

        PersistedActionResult result = mapper.fromEntity(entity);
        assertEquals(ActionResultType.SUCCESS, result.resultType());
    }

    @Test
    @DisplayName("From Entity Should Map Success Entity (exception message from action)")
    void fromEntity_ShouldMapSuccessEntity_ExceptionMessageFromActionAbsent() {
        SuccessEntity entity = new SuccessEntity();
        entity.setId(1L);
        entity.setTestPathResultId(2L);
        entity.setActionId(3L);
        entity.setLabel("label");
        entity.setMessage("ok");

        PersistedActionResult result = mapper.fromEntity(entity);
        assertNull(result.exceptionMessageFromAction());
    }

    @Test
    @DisplayName("From Entity Should Map Technical Failure With Exception Message")
    void fromEntity_ShouldMapTechnicalFailureWithExceptionMessage() {
        TechnicalFailureEntity entity = new TechnicalFailureEntity();
        entity.setId(11L);
        entity.setTestPathResultId(12L);
        entity.setActionId(13L);
        entity.setLabel("technical");
        entity.setMessage("failed");
        entity.setExceptionMessageFromAction("Stacktrace root cause");

        PersistedActionResult result = mapper.fromEntity(entity);

        assertEquals(ActionResultType.TECHNICAL_FAILURE, result.resultType());
        assertEquals("Stacktrace root cause", result.exceptionMessageFromAction());
    }

    @Test
    @DisplayName("From Entity Should Use Fallback Message When Technical Failure Exception Is Missing")
    void fromEntity_ShouldUseFallbackMessageWhenTechnicalFailureExceptionIsMissing() {
        TechnicalFailureEntity entity = new TechnicalFailureEntity();
        entity.setExceptionMessageFromAction(null);

        PersistedActionResult result = mapper.fromEntity(entity);

        assertEquals("The cause of the error could not be identified.", result.exceptionMessageFromAction());
    }

    @Test
    @DisplayName("From Entity Should Use Fallback Message When Technical Failure Exception Is Blank")
    void fromEntity_ShouldUseFallbackMessageWhenTechnicalFailureExceptionIsBlank() {
        TechnicalFailureEntity entity = new TechnicalFailureEntity();
        entity.setExceptionMessageFromAction("  ");

        PersistedActionResult result = mapper.fromEntity(entity);

        assertEquals("The cause of the error could not be identified.", result.exceptionMessageFromAction());
    }

    @Test
    @DisplayName("From Entity Should Throw For Unknown Result Entity Type")
    void fromEntity_ShouldThrowForUnknownResultEntityType() {
        ResultEntity entity = Mockito.mock(ResultEntity.class);
        assertThrows(IllegalStateException.class, () -> mapper.fromEntity(entity));
    }

}

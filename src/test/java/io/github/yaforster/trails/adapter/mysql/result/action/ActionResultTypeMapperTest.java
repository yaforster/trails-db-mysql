package io.github.yaforster.trails.adapter.mysql.result.action;

import io.github.yaforster.trails.core.persisted.ActionResultType;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ActionResultTypeMapperTest {

    private final ActionResultTypeMapper mapper = new ActionResultTypeMapper();

    @Test
    @DisplayName("From Entity Should Map Success Entity")
    void fromEntity_ShouldMapSuccessEntity() {
        assertEquals(ActionResultType.SUCCESS, mapper.fromEntity(new SuccessEntity()));
    }

    @Test
    @DisplayName("From Entity Should Map Skipped Result Entity")
    void fromEntity_ShouldMapSkippedResultEntity() {
        assertEquals(ActionResultType.SKIPPED, mapper.fromEntity(new SkippedResultEntity()));
    }

    @Test
    @DisplayName("From Entity Should Map Validation Failure Entity")
    void fromEntity_ShouldMapValidationFailureEntity() {
        assertEquals(ActionResultType.VALIDATION_FAILURE, mapper.fromEntity(new ValidationFailureEntity()));
    }

    @Test
    @DisplayName("From Entity Should Map Technical Failure Entity")
    void fromEntity_ShouldMapTechnicalFailureEntity() {
        assertEquals(ActionResultType.TECHNICAL_FAILURE, mapper.fromEntity(new TechnicalFailureEntity()));
    }

    @Test
    @DisplayName("From Entity Should Throw For Unknown Result Entity Type")
    void fromEntity_ShouldThrowForUnknownResultEntityType() {
        ResultEntity entity = Mockito.mock(ResultEntity.class);
        assertThrows(IllegalStateException.class, () -> mapper.fromEntity(entity));
    }

}

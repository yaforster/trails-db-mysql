package io.github.yaforster.trails.adapter.mysql.testplan.mapper.detail;

import io.github.yaforster.trails.adapter.mysql.testplan.entity.ActionDetailsEntity;
import io.github.yaforster.trails.adapter.mysql.testplan.entity.ActionEntity;
import io.github.yaforster.trails.adapter.mysql.testplan.entity.details.ClickActionDetailsEntity;
import io.github.yaforster.trails.adapter.mysql.testplan.entity.details.TypingDetailsEntity;
import io.github.yaforster.trails.adapter.mysql.testplan.mapper.detail.variant.ActionEntityVariantMapper;
import io.github.yaforster.trails.core.MappingException;
import io.github.yaforster.trails.core.test.Action;
import io.github.yaforster.trails.core.test.action.element.ClickAction;
import io.github.yaforster.trails.core.test.action.element.TypingAction;
import io.github.yaforster.trails.core.test.action.value.ValueComputationInstruction;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.function.UnaryOperator;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ActionEntityMapperRegistryTest {

    @Test
    @DisplayName("Should Prefer Exact Details Type when Base Type Is Also Registered")
    void shouldPreferExactDetailsType_whenBaseTypeIsAlsoRegistered() {
        ActionEntityVariantMapper base = new RegisteredTypes(ClickAction.class, ActionDetailsEntity.class);
        ActionEntityVariantMapper exact = new RegisteredTypes(TypingAction.class, TypingDetailsEntity.class);
        ActionEntityMapperRegistry registry = new ActionEntityMapperRegistry(List.of(base, exact));

        ActionEntityVariantMapper selected = registry.forDetails(TypingDetailsEntity.class);

        assertThat(selected).isSameAs(exact);
    }

    @Test
    @DisplayName("Should Use Base Details Mapper when Runtime Type Is A Subclass")
    void shouldUseBaseDetailsMapper_whenRuntimeTypeIsASubclass() {
        ActionEntityVariantMapper base = new RegisteredTypes(ClickAction.class, ClickActionDetailsEntity.class);
        ActionEntityMapperRegistry registry = new ActionEntityMapperRegistry(List.of(base));

        ActionEntityVariantMapper selected = registry.forDetails(ClickDetailsProxy.class);

        assertThat(selected).isSameAs(base);
    }

    @Test
    @DisplayName("Should Prefer Exact Action Type when Base Type Is Also Registered")
    void shouldPreferExactActionType_whenBaseTypeIsAlsoRegistered() {
        ActionEntityVariantMapper base = new RegisteredTypes(Action.class, TypingDetailsEntity.class);
        ActionEntityVariantMapper exact = new RegisteredTypes(ClickAction.class, ClickActionDetailsEntity.class);
        ActionEntityMapperRegistry registry = new ActionEntityMapperRegistry(List.of(base, exact));

        ActionEntityVariantMapper selected = registry.forAction(ClickAction.class);

        assertThat(selected).isSameAs(exact);
    }

    @Test
    @DisplayName("Should Use Base Action Mapper when Only Base Type Is Registered")
    void shouldUseBaseActionMapper_whenOnlyBaseTypeIsRegistered() {
        ActionEntityVariantMapper base = new RegisteredTypes(Action.class, ClickActionDetailsEntity.class);
        ActionEntityMapperRegistry registry = new ActionEntityMapperRegistry(List.of(base));

        ActionEntityVariantMapper selected = registry.forAction(ClickAction.class);

        assertThat(selected).isSameAs(base);
    }

    @Test
    @DisplayName("Should Reject Duplicate Action Types when Registering Mappers")
    void shouldRejectDuplicateActionTypes_whenRegisteringMappers() {
        ActionEntityVariantMapper first = new RegisteredTypes(ClickAction.class, ClickActionDetailsEntity.class);
        ActionEntityVariantMapper second = new RegisteredTypes(ClickAction.class, TypingDetailsEntity.class);
        List<ActionEntityVariantMapper> variants = List.of(first, second);

        assertThatThrownBy(() -> new ActionEntityMapperRegistry(variants)).isInstanceOf(IllegalStateException.class)
                                                                          .hasMessage(
                                                                                  "Multiple action entity mappers registered for action type "
                                                                                          + ClickAction.class.getName());
    }

    @Test
    @DisplayName("Should Reject Duplicate Details Types when Registering Mappers")
    void shouldRejectDuplicateDetailsTypes_whenRegisteringMappers() {
        ActionEntityVariantMapper first = new RegisteredTypes(ClickAction.class, ClickActionDetailsEntity.class);
        ActionEntityVariantMapper second = new RegisteredTypes(TypingAction.class, ClickActionDetailsEntity.class);
        List<ActionEntityVariantMapper> variants = List.of(first, second);

        assertThatThrownBy(() -> new ActionEntityMapperRegistry(variants)).isInstanceOf(IllegalStateException.class)
                                                                          .hasMessage(
                                                                                  "Multiple action entity mappers registered for details type "
                                                                                          + ClickActionDetailsEntity.class.getName());
    }

    @Test
    @DisplayName("Should Reject Unknown Action when No Mapper Matches")
    void shouldRejectUnknownAction_whenNoMapperMatches() {
        ActionEntityMapperRegistry registry = new ActionEntityMapperRegistry(List.of());

        assertThatThrownBy(() -> registry.forAction(ClickAction.class)).isInstanceOf(MappingException.class)
                                                                       .hasMessage("Unhandled action type: "
                                                                               + ClickAction.class.getName());
    }

    @Test
    @DisplayName("Should Reject Unknown Details when No Mapper Matches")
    void shouldRejectUnknownDetails_whenNoMapperMatches() {
        ActionEntityMapperRegistry registry = new ActionEntityMapperRegistry(List.of());

        assertThatThrownBy(() -> registry.forDetails(
                ClickActionDetailsEntity.class)).isInstanceOf(MappingException.class)
                                                .hasMessage("Unhandled ActionDetailsEntity type: "
                                                        + ClickActionDetailsEntity.class.getName());
    }

    private static class ClickDetailsProxy extends ClickActionDetailsEntity {}

    private record RegisteredTypes(Class<? extends Action> actionType,
            Class<? extends ActionDetailsEntity> detailsType) implements ActionEntityVariantMapper {

        @Override
        public ActionDetailsEntity toEntity(Action action, Long applicationId, Long stageId) {
            throw new AssertionError("Registry lookup must not perform mapping");
        }

        @Override
        public Action fromEntity(ActionEntity entity, ActionDetailsEntity details,
                UnaryOperator<ValueComputationInstruction> instructionResolver) {
            throw new AssertionError("Registry lookup must not perform mapping");
        }
    }
}

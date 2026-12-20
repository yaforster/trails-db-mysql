package io.github.yaforster.trails.adapter.mysql.testplan.promotion;

import io.github.yaforster.trails.adapter.mysql.testplan.entity.ActionDetailsEntity;
import io.github.yaforster.trails.adapter.mysql.testplan.entity.details.CheckExistenceActionDetailsEntity;
import java.util.Optional;
import org.springframework.stereotype.Component;

@Component
class CheckExistenceDetailsCopyVariant extends AbstractActionDetailsCopyVariant<CheckExistenceActionDetailsEntity> {

    CheckExistenceDetailsCopyVariant() {
        super(CheckExistenceActionDetailsEntity.class);
    }

    @Override
    protected Optional<ActionDetailsEntity> copyDetails(CheckExistenceActionDetailsEntity details,
            ActionDetailsCopyContext context) {
        return context.targetElementId(details.getElementID()).map(CheckExistenceActionDetailsEntity::new);
    }

}

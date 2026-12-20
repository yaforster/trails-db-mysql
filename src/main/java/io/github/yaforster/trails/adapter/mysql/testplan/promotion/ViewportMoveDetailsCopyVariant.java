package io.github.yaforster.trails.adapter.mysql.testplan.promotion;

import io.github.yaforster.trails.adapter.mysql.testplan.entity.ActionDetailsEntity;
import io.github.yaforster.trails.adapter.mysql.testplan.entity.details.ViewportMoveDetailsEntity;
import java.util.Optional;
import org.springframework.stereotype.Component;

@Component
class ViewportMoveDetailsCopyVariant extends AbstractActionDetailsCopyVariant<ViewportMoveDetailsEntity> {

    ViewportMoveDetailsCopyVariant() {
        super(ViewportMoveDetailsEntity.class);
    }

    @Override
    protected Optional<ActionDetailsEntity> copyDetails(ViewportMoveDetailsEntity details,
            ActionDetailsCopyContext context) {
        return Optional.of(new ViewportMoveDetailsEntity(details.getMovement(), details.getDirection(),
                details.getAmount(), details.getUnit(), details.getDelayAfterMoveMillis()));
    }

}

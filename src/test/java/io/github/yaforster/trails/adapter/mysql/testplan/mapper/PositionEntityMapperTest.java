package io.github.yaforster.trails.adapter.mysql.testplan.mapper;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import io.github.yaforster.trails.adapter.mysql.testplan.entity.PositionEntity;
import io.github.yaforster.trails.core.test.Position;
import java.math.BigDecimal;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class PositionEntityMapperTest {

    private final PositionEntityMapper mapper = new PositionEntityMapper();

    @Test
    @DisplayName("From Entity Should Map Position Entity To Position")
    void fromEntity_ShouldMapPositionEntityToPosition() {
        PositionEntity entity = new PositionEntity().setXCoordinatePixels(BigDecimal.ONE)
                .setYCoordinatePixels(BigDecimal.TEN);

        Position result = mapper.fromEntity(entity);

        assertNotNull(result);
        assertEquals(entity.getXCoordinatePixels(), result.xCoordinatePixels());
        assertEquals(entity.getYCoordinatePixels(), result.yCoordinatePixels());
    }

    @Test
    @DisplayName("To Entity Should Map Position To Position Entity And Reset ID (result)")
    void toEntity_ShouldMapPositionToPositionEntityAndResetId_ResultPresent() {
        Position position = new Position(BigDecimal.ONE, BigDecimal.TEN);

        PositionEntity result = mapper.toEntity(position);
        assertNotNull(result);
    }

    @Test
    @DisplayName("To Entity Should Map Position To Position Entity And Reset ID (id)")
    void toEntity_ShouldMapPositionToPositionEntityAndResetId_IdAbsent() {
        Position position = new Position(BigDecimal.ONE, BigDecimal.TEN);

        PositionEntity result = mapper.toEntity(position);
        assertNull(result.getId());
    }

    @Test
    @DisplayName("To Entity Should Map Position To Position Entity And Reset ID (x coordinate pixels)")
    void toEntity_ShouldMapPositionToPositionEntityAndResetId_XCoordinatePixels() {
        Position position = new Position(BigDecimal.ONE, BigDecimal.TEN);

        PositionEntity result = mapper.toEntity(position);
        assertEquals(position.xCoordinatePixels(), result.getXCoordinatePixels());
    }

    @Test
    @DisplayName("To Entity Should Map Position To Position Entity And Reset ID (y coordinate pixels)")
    void toEntity_ShouldMapPositionToPositionEntityAndResetId_YCoordinatePixels() {
        Position position = new Position(BigDecimal.ONE, BigDecimal.TEN);

        PositionEntity result = mapper.toEntity(position);
        assertEquals(position.yCoordinatePixels(), result.getYCoordinatePixels());
    }

}

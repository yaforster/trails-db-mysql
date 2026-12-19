package io.github.yaforster.trails.adapter.mysql.testplan.mapper.detail.field;

import io.github.yaforster.trails.adapter.mysql.testplan.entity.ActionEntity;
import io.github.yaforster.trails.adapter.mysql.testplan.entity.PositionEntity;
import io.github.yaforster.trails.adapter.mysql.testplan.entity.details.DownloadedFileCheckDetailsEntity;
import io.github.yaforster.trails.adapter.mysql.testplan.mapper.PositionEntityMapper;
import io.github.yaforster.trails.core.test.Position;
import io.github.yaforster.trails.core.test.action.download.CheckDownloadedFileAction;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class DownloadedFileCheckDetailsMapperTest {

    private final PositionEntityMapper positionMapper = mock(PositionEntityMapper.class);
    private final DownloadedFileCheckDetailsMapper mapper = new DownloadedFileCheckDetailsMapper(positionMapper);

    @Test
    @DisplayName("To Entity Should Map File Name")
    void toEntity_ShouldMapFileName() {
        CheckDownloadedFileAction action = CheckDownloadedFileAction.builder()
                                                                    .fileName("report.pdf")
                                                                    .build();

        DownloadedFileCheckDetailsEntity entity = mapper.toEntity(action);

        assertEquals("report.pdf", entity.getFileName());
    }

    @Test
    @DisplayName("From Entity Should Map Action (action id)")
    void fromEntity_ShouldMapAction_ActionID() {
        PositionEntity positionEntity = new PositionEntity();
        Position position = new Position(BigDecimal.ONE, BigDecimal.TEN);
        ActionEntity entity = new ActionEntity().setId(1L)
                                                .setLabel("download check")
                                                .setNextActions(List.of(2L))
                                                .setPosition(positionEntity);
        DownloadedFileCheckDetailsEntity details = new DownloadedFileCheckDetailsEntity("report.pdf");
        when(positionMapper.fromEntity(positionEntity)).thenReturn(position);

        CheckDownloadedFileAction action = mapper.fromEntity(entity, details);
        assertEquals(1L, action.getActionID());
    }

    @Test
    @DisplayName("From Entity Should Map Action (label)")
    void fromEntity_ShouldMapAction_Label() {
        PositionEntity positionEntity = new PositionEntity();
        Position position = new Position(BigDecimal.ONE, BigDecimal.TEN);
        ActionEntity entity = new ActionEntity().setId(1L)
                                                .setLabel("download check")
                                                .setNextActions(List.of(2L))
                                                .setPosition(positionEntity);
        DownloadedFileCheckDetailsEntity details = new DownloadedFileCheckDetailsEntity("report.pdf");
        when(positionMapper.fromEntity(positionEntity)).thenReturn(position);

        CheckDownloadedFileAction action = mapper.fromEntity(entity, details);
        assertEquals("download check", action.getLabel());
    }

    @Test
    @DisplayName("From Entity Should Map Action (next actions)")
    void fromEntity_ShouldMapAction_NextActions() {
        PositionEntity positionEntity = new PositionEntity();
        Position position = new Position(BigDecimal.ONE, BigDecimal.TEN);
        ActionEntity entity = new ActionEntity().setId(1L)
                                                .setLabel("download check")
                                                .setNextActions(List.of(2L))
                                                .setPosition(positionEntity);
        DownloadedFileCheckDetailsEntity details = new DownloadedFileCheckDetailsEntity("report.pdf");
        when(positionMapper.fromEntity(positionEntity)).thenReturn(position);

        CheckDownloadedFileAction action = mapper.fromEntity(entity, details);
        assertEquals(List.of(2L), action.getNextActions());
    }

    @Test
    @DisplayName("From Entity Should Map Action (file name)")
    void fromEntity_ShouldMapAction_FileName() {
        PositionEntity positionEntity = new PositionEntity();
        Position position = new Position(BigDecimal.ONE, BigDecimal.TEN);
        ActionEntity entity = new ActionEntity().setId(1L)
                                                .setLabel("download check")
                                                .setNextActions(List.of(2L))
                                                .setPosition(positionEntity);
        DownloadedFileCheckDetailsEntity details = new DownloadedFileCheckDetailsEntity("report.pdf");
        when(positionMapper.fromEntity(positionEntity)).thenReturn(position);

        CheckDownloadedFileAction action = mapper.fromEntity(entity, details);
        assertEquals("report.pdf", action.getFileName());
    }

    @Test
    @DisplayName("From Entity Should Map Action (position)")
    void fromEntity_ShouldMapAction_Position() {
        PositionEntity positionEntity = new PositionEntity();
        Position position = new Position(BigDecimal.ONE, BigDecimal.TEN);
        ActionEntity entity = new ActionEntity().setId(1L)
                                                .setLabel("download check")
                                                .setNextActions(List.of(2L))
                                                .setPosition(positionEntity);
        DownloadedFileCheckDetailsEntity details = new DownloadedFileCheckDetailsEntity("report.pdf");
        when(positionMapper.fromEntity(positionEntity)).thenReturn(position);

        CheckDownloadedFileAction action = mapper.fromEntity(entity, details);
        assertEquals(position, action.getPosition());
    }

}

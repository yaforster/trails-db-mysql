package io.github.yaforster.trails.adapter.mysql.testplan.mapper.detail.field;

import io.github.yaforster.trails.adapter.mysql.testplan.entity.ActionEntity;
import io.github.yaforster.trails.adapter.mysql.testplan.entity.PositionEntity;
import io.github.yaforster.trails.adapter.mysql.testplan.entity.details.DownloadedDocumentTextCheckDetailsEntity;
import io.github.yaforster.trails.adapter.mysql.testplan.mapper.PositionEntityMapper;
import io.github.yaforster.trails.core.test.Position;
import io.github.yaforster.trails.core.test.action.document.CheckDownloadedDocumentTextAction;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.mockito.Mockito.when;

class DownloadedExtractedDocumentContentCheckDetailsMapperTest {

    private final PositionEntityMapper positionMapper = Mockito.mock(PositionEntityMapper.class);
    private final DownloadedDocumentTextCheckDetailsMapper mapper = new DownloadedDocumentTextCheckDetailsMapper(
            positionMapper);

    @Test
    @DisplayName("To Entity Maps Fields")
    void toEntity_MapsFields() {
        CheckDownloadedDocumentTextAction action = CheckDownloadedDocumentTextAction.builder()
                                                                                    .fileName("report.pdf")
                                                                                    .expectedText("approved")
                                                                                    .caseSensitive(true)
                                                                                    .build();

        DownloadedDocumentTextCheckDetailsEntity entity = mapper.toEntity(action);

        assertEquals("report.pdf", entity.getFileName());
        assertEquals("approved", entity.getExpectedText());
        assertEquals(true, entity.getCaseSensitive());
    }

    @Test
    @DisplayName("From Entity Maps Fields (action id)")
    void fromEntity_MapsFields_ActionID() {
        PositionEntity positionEntity = new PositionEntity(1L, BigDecimal.ONE, BigDecimal.TEN);
        Position position = new Position(BigDecimal.ONE, BigDecimal.TEN);
        ActionEntity actionEntity = new ActionEntity();
        actionEntity.setId(10L);
        actionEntity.setLabel("document check");
        actionEntity.setNextActions(List.of(11L));
        actionEntity.setPosition(positionEntity);
        DownloadedDocumentTextCheckDetailsEntity details = new DownloadedDocumentTextCheckDetailsEntity("report.pdf",
                "approved", null);
        when(positionMapper.fromEntity(positionEntity)).thenReturn(position);

        CheckDownloadedDocumentTextAction action = mapper.fromEntity(actionEntity, details);
        assertEquals(10L, action.getActionID());
    }

    @Test
    @DisplayName("From Entity Maps Fields (label)")
    void fromEntity_MapsFields_Label() {
        PositionEntity positionEntity = new PositionEntity(1L, BigDecimal.ONE, BigDecimal.TEN);
        Position position = new Position(BigDecimal.ONE, BigDecimal.TEN);
        ActionEntity actionEntity = new ActionEntity();
        actionEntity.setId(10L);
        actionEntity.setLabel("document check");
        actionEntity.setNextActions(List.of(11L));
        actionEntity.setPosition(positionEntity);
        DownloadedDocumentTextCheckDetailsEntity details = new DownloadedDocumentTextCheckDetailsEntity("report.pdf",
                "approved", null);
        when(positionMapper.fromEntity(positionEntity)).thenReturn(position);

        CheckDownloadedDocumentTextAction action = mapper.fromEntity(actionEntity, details);
        assertEquals("document check", action.getLabel());
    }

    @Test
    @DisplayName("From Entity Maps Fields (next actions)")
    void fromEntity_MapsFields_NextActions() {
        PositionEntity positionEntity = new PositionEntity(1L, BigDecimal.ONE, BigDecimal.TEN);
        Position position = new Position(BigDecimal.ONE, BigDecimal.TEN);
        ActionEntity actionEntity = new ActionEntity();
        actionEntity.setId(10L);
        actionEntity.setLabel("document check");
        actionEntity.setNextActions(List.of(11L));
        actionEntity.setPosition(positionEntity);
        DownloadedDocumentTextCheckDetailsEntity details = new DownloadedDocumentTextCheckDetailsEntity("report.pdf",
                "approved", null);
        when(positionMapper.fromEntity(positionEntity)).thenReturn(position);

        CheckDownloadedDocumentTextAction action = mapper.fromEntity(actionEntity, details);
        assertEquals(List.of(11L), action.getNextActions());
    }

    @Test
    @DisplayName("From Entity Maps Fields (file name)")
    void fromEntity_MapsFields_FileName() {
        PositionEntity positionEntity = new PositionEntity(1L, BigDecimal.ONE, BigDecimal.TEN);
        Position position = new Position(BigDecimal.ONE, BigDecimal.TEN);
        ActionEntity actionEntity = new ActionEntity();
        actionEntity.setId(10L);
        actionEntity.setLabel("document check");
        actionEntity.setNextActions(List.of(11L));
        actionEntity.setPosition(positionEntity);
        DownloadedDocumentTextCheckDetailsEntity details = new DownloadedDocumentTextCheckDetailsEntity("report.pdf",
                "approved", null);
        when(positionMapper.fromEntity(positionEntity)).thenReturn(position);

        CheckDownloadedDocumentTextAction action = mapper.fromEntity(actionEntity, details);
        assertEquals("report.pdf", action.getFileName());
    }

    @Test
    @DisplayName("From Entity Maps Fields (expected text)")
    void fromEntity_MapsFields_ExpectedText() {
        PositionEntity positionEntity = new PositionEntity(1L, BigDecimal.ONE, BigDecimal.TEN);
        Position position = new Position(BigDecimal.ONE, BigDecimal.TEN);
        ActionEntity actionEntity = new ActionEntity();
        actionEntity.setId(10L);
        actionEntity.setLabel("document check");
        actionEntity.setNextActions(List.of(11L));
        actionEntity.setPosition(positionEntity);
        DownloadedDocumentTextCheckDetailsEntity details = new DownloadedDocumentTextCheckDetailsEntity("report.pdf",
                "approved", null);
        when(positionMapper.fromEntity(positionEntity)).thenReturn(position);

        CheckDownloadedDocumentTextAction action = mapper.fromEntity(actionEntity, details);
        assertEquals("approved", action.getExpectedText());
    }

    @Test
    @DisplayName("From Entity Maps Fields (case sensitive)")
    void fromEntity_MapsFields_CaseSensitive() {
        PositionEntity positionEntity = new PositionEntity(1L, BigDecimal.ONE, BigDecimal.TEN);
        Position position = new Position(BigDecimal.ONE, BigDecimal.TEN);
        ActionEntity actionEntity = new ActionEntity();
        actionEntity.setId(10L);
        actionEntity.setLabel("document check");
        actionEntity.setNextActions(List.of(11L));
        actionEntity.setPosition(positionEntity);
        DownloadedDocumentTextCheckDetailsEntity details = new DownloadedDocumentTextCheckDetailsEntity("report.pdf",
                "approved", null);
        when(positionMapper.fromEntity(positionEntity)).thenReturn(position);

        CheckDownloadedDocumentTextAction action = mapper.fromEntity(actionEntity, details);
        assertFalse(action.isCaseSensitive());
    }

    @Test
    @DisplayName("From Entity Maps Fields (position)")
    void fromEntity_MapsFields_Position() {
        PositionEntity positionEntity = new PositionEntity(1L, BigDecimal.ONE, BigDecimal.TEN);
        Position position = new Position(BigDecimal.ONE, BigDecimal.TEN);
        ActionEntity actionEntity = new ActionEntity();
        actionEntity.setId(10L);
        actionEntity.setLabel("document check");
        actionEntity.setNextActions(List.of(11L));
        actionEntity.setPosition(positionEntity);
        DownloadedDocumentTextCheckDetailsEntity details = new DownloadedDocumentTextCheckDetailsEntity("report.pdf",
                "approved", null);
        when(positionMapper.fromEntity(positionEntity)).thenReturn(position);

        CheckDownloadedDocumentTextAction action = mapper.fromEntity(actionEntity, details);
        assertEquals(position, action.getPosition());
    }

}

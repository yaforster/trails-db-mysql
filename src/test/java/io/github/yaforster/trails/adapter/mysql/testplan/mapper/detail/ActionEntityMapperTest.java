package io.github.yaforster.trails.adapter.mysql.testplan.mapper.detail;

import io.github.yaforster.trails.adapter.mysql.testplan.entity.ActionDetailsEntity;
import io.github.yaforster.trails.adapter.mysql.testplan.entity.ActionEntity;
import io.github.yaforster.trails.adapter.mysql.testplan.entity.PositionEntity;
import io.github.yaforster.trails.adapter.mysql.testplan.entity.details.*;
import io.github.yaforster.trails.adapter.mysql.testplan.mapper.PositionEntityMapper;
import io.github.yaforster.trails.adapter.mysql.testplan.mapper.detail.variant.ActionEntityVariantMapper;
import io.github.yaforster.trails.core.MappingException;
import io.github.yaforster.trails.core.test.Action;
import io.github.yaforster.trails.core.test.Position;
import io.github.yaforster.trails.core.test.action.browser.*;
import io.github.yaforster.trails.core.test.action.browser.storage.*;
import io.github.yaforster.trails.core.test.action.browser.viewport.MoveViewportAction;
import io.github.yaforster.trails.core.test.action.document.CheckDownloadedDocumentTextAction;
import io.github.yaforster.trails.core.test.action.download.CheckDownloadedFileAction;
import io.github.yaforster.trails.core.test.action.element.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class ActionEntityMapperTest {

    @Test
    @DisplayName("Mapping an action preserves its identity")
    void toEntity_preservesActionId() {
        TypingAction action = mock(TypingAction.class);
        when(action.getActionID()).thenReturn(1L);
        ActionEntityVariantMapper variant = mock(ActionEntityVariantMapper.class);
        doReturn(TypingAction.class).when(variant)
                                    .actionType();
        doReturn(TypingDetailsEntity.class).when(variant)
                                           .detailsType();
        ActionEntityMapper mapper = new ActionEntityMapper(mock(PositionEntityMapper.class), List.of(variant));

        ActionEntity entity = mapper.toEntity(action, 1L, 2L);

        assertEquals(1L, entity.getActionId());
    }

    @Test
    @DisplayName("Mapping an action preserves its label")
    void toEntity_preservesLabel() {
        TypingAction action = mock(TypingAction.class);
        when(action.getLabel()).thenReturn("typing");
        ActionEntityVariantMapper variant = mock(ActionEntityVariantMapper.class);
        doReturn(TypingAction.class).when(variant)
                                    .actionType();
        doReturn(TypingDetailsEntity.class).when(variant)
                                           .detailsType();
        ActionEntityMapper mapper = new ActionEntityMapper(mock(PositionEntityMapper.class), List.of(variant));

        ActionEntity entity = mapper.toEntity(action, 1L, 2L);

        assertEquals("typing", entity.getLabel());
    }

    @Test
    @DisplayName("Mapping an action preserves its outgoing references")
    void toEntity_preservesNextActions() {
        TypingAction action = mock(TypingAction.class);
        when(action.getNextActions()).thenReturn(List.of(2L, 3L));
        ActionEntityVariantMapper variant = mock(ActionEntityVariantMapper.class);
        doReturn(TypingAction.class).when(variant)
                                    .actionType();
        doReturn(TypingDetailsEntity.class).when(variant)
                                           .detailsType();
        ActionEntityMapper mapper = new ActionEntityMapper(mock(PositionEntityMapper.class), List.of(variant));

        ActionEntity entity = mapper.toEntity(action, 1L, 2L);

        assertEquals(List.of(2L, 3L), entity.getNextActions());
    }

    @Test
    @DisplayName("Mapping an action preserves its position")
    void toEntity_preservesPosition() {
        TypingAction action = mock(TypingAction.class);
        Position position = mock(Position.class);
        PositionEntity positionEntity = new PositionEntity();
        when(action.getPosition()).thenReturn(position);
        PositionEntityMapper positionMapper = mock(PositionEntityMapper.class);
        when(positionMapper.toEntity(position)).thenReturn(positionEntity);
        ActionEntityVariantMapper variant = mock(ActionEntityVariantMapper.class);
        doReturn(TypingAction.class).when(variant)
                                    .actionType();
        doReturn(TypingDetailsEntity.class).when(variant)
                                           .detailsType();
        ActionEntityMapper mapper = new ActionEntityMapper(positionMapper, List.of(variant));

        ActionEntity entity = mapper.toEntity(action, 1L, 2L);

        assertSame(positionEntity, entity.getPosition());
    }

    @Test
    @DisplayName("typing actions use their registered persistence mapper")
    void toEntity_mapsTypingDetails() {
        TypingAction action = mock(TypingAction.class);
        TypingDetailsEntity details = new TypingDetailsEntity();
        ActionEntityVariantMapper variant = mock(ActionEntityVariantMapper.class);
        doReturn(TypingAction.class).when(variant)
                                    .actionType();
        doReturn(TypingDetailsEntity.class).when(variant)
                                           .detailsType();
        when(variant.toEntity(action, 1L, 2L)).thenReturn(details);
        ActionEntityMapper mapper = new ActionEntityMapper(mock(PositionEntityMapper.class), List.of(variant));

        ActionEntity entity = mapper.toEntity(action, 1L, 2L);

        assertSame(details, entity.getDetails());
    }

    @Test
    @DisplayName("typing details use their registered domain mapper")
    void fromEntity_mapsTypingAction() {
        TypingAction action = mock(TypingAction.class);
        TypingDetailsEntity details = new TypingDetailsEntity();
        ActionEntity entity = new ActionEntity().setDetails(details);
        ActionEntityVariantMapper variant = mock(ActionEntityVariantMapper.class);
        doReturn(TypingAction.class).when(variant)
                                    .actionType();
        doReturn(TypingDetailsEntity.class).when(variant)
                                           .detailsType();
        when(variant.fromEntity(any(ActionEntity.class), eq(details), any())).thenReturn(action);
        ActionEntityMapper mapper = new ActionEntityMapper(mock(PositionEntityMapper.class), List.of(variant));

        Action mapped = mapper.fromEntity(entity);

        assertSame(action, mapped);
    }

    @Test
    @DisplayName("click actions use their registered persistence mapper")
    void toEntity_mapsClickDetails() {
        ClickAction action = mock(ClickAction.class);
        ClickActionDetailsEntity details = new ClickActionDetailsEntity();
        ActionEntityVariantMapper variant = mock(ActionEntityVariantMapper.class);
        doReturn(ClickAction.class).when(variant)
                                   .actionType();
        doReturn(ClickActionDetailsEntity.class).when(variant)
                                                .detailsType();
        when(variant.toEntity(action, 1L, 2L)).thenReturn(details);
        ActionEntityMapper mapper = new ActionEntityMapper(mock(PositionEntityMapper.class), List.of(variant));

        ActionEntity entity = mapper.toEntity(action, 1L, 2L);

        assertSame(details, entity.getDetails());
    }

    @Test
    @DisplayName("click details use their registered domain mapper")
    void fromEntity_mapsClickAction() {
        ClickAction action = mock(ClickAction.class);
        ClickActionDetailsEntity details = new ClickActionDetailsEntity();
        ActionEntity entity = new ActionEntity().setDetails(details);
        ActionEntityVariantMapper variant = mock(ActionEntityVariantMapper.class);
        doReturn(ClickAction.class).when(variant)
                                   .actionType();
        doReturn(ClickActionDetailsEntity.class).when(variant)
                                                .detailsType();
        when(variant.fromEntity(any(ActionEntity.class), eq(details), any())).thenReturn(action);
        ActionEntityMapper mapper = new ActionEntityMapper(mock(PositionEntityMapper.class), List.of(variant));

        Action mapped = mapper.fromEntity(entity);

        assertSame(action, mapped);
    }

    @Test
    @DisplayName("coordinate click actions use their registered persistence mapper")
    void toEntity_mapsCoordinateClickDetails() {
        CoordinateClickAction action = mock(CoordinateClickAction.class);
        CoordinateClickDetailsEntity details = new CoordinateClickDetailsEntity();
        ActionEntityVariantMapper variant = mock(ActionEntityVariantMapper.class);
        doReturn(CoordinateClickAction.class).when(variant)
                                             .actionType();
        doReturn(CoordinateClickDetailsEntity.class).when(variant)
                                                    .detailsType();
        when(variant.toEntity(action, 1L, 2L)).thenReturn(details);
        ActionEntityMapper mapper = new ActionEntityMapper(mock(PositionEntityMapper.class), List.of(variant));

        ActionEntity entity = mapper.toEntity(action, 1L, 2L);

        assertSame(details, entity.getDetails());
    }

    @Test
    @DisplayName("coordinate click details use their registered domain mapper")
    void fromEntity_mapsCoordinateClickAction() {
        CoordinateClickAction action = mock(CoordinateClickAction.class);
        CoordinateClickDetailsEntity details = new CoordinateClickDetailsEntity();
        ActionEntity entity = new ActionEntity().setDetails(details);
        ActionEntityVariantMapper variant = mock(ActionEntityVariantMapper.class);
        doReturn(CoordinateClickAction.class).when(variant)
                                             .actionType();
        doReturn(CoordinateClickDetailsEntity.class).when(variant)
                                                    .detailsType();
        when(variant.fromEntity(any(ActionEntity.class), eq(details), any())).thenReturn(action);
        ActionEntityMapper mapper = new ActionEntityMapper(mock(PositionEntityMapper.class), List.of(variant));

        Action mapped = mapper.fromEntity(entity);

        assertSame(action, mapped);
    }

    @Test
    @DisplayName("resize viewport actions use their registered persistence mapper")
    void toEntity_mapsResizeViewportDetails() {
        ResizeViewportAction action = mock(ResizeViewportAction.class);
        ResizeViewportDetailsEntity details = new ResizeViewportDetailsEntity();
        ActionEntityVariantMapper variant = mock(ActionEntityVariantMapper.class);
        doReturn(ResizeViewportAction.class).when(variant)
                                            .actionType();
        doReturn(ResizeViewportDetailsEntity.class).when(variant)
                                                   .detailsType();
        when(variant.toEntity(action, 1L, 2L)).thenReturn(details);
        ActionEntityMapper mapper = new ActionEntityMapper(mock(PositionEntityMapper.class), List.of(variant));

        ActionEntity entity = mapper.toEntity(action, 1L, 2L);

        assertSame(details, entity.getDetails());
    }

    @Test
    @DisplayName("resize viewport details use their registered domain mapper")
    void fromEntity_mapsResizeViewportAction() {
        ResizeViewportAction action = mock(ResizeViewportAction.class);
        ResizeViewportDetailsEntity details = new ResizeViewportDetailsEntity();
        ActionEntity entity = new ActionEntity().setDetails(details);
        ActionEntityVariantMapper variant = mock(ActionEntityVariantMapper.class);
        doReturn(ResizeViewportAction.class).when(variant)
                                            .actionType();
        doReturn(ResizeViewportDetailsEntity.class).when(variant)
                                                   .detailsType();
        when(variant.fromEntity(any(ActionEntity.class), eq(details), any())).thenReturn(action);
        ActionEntityMapper mapper = new ActionEntityMapper(mock(PositionEntityMapper.class), List.of(variant));

        Action mapped = mapper.fromEntity(entity);

        assertSame(action, mapped);
    }

    @Test
    @DisplayName("check existence actions use their registered persistence mapper")
    void toEntity_mapsCheckExistenceDetails() {
        CheckExistenceAction action = mock(CheckExistenceAction.class);
        CheckExistenceActionDetailsEntity details = new CheckExistenceActionDetailsEntity();
        ActionEntityVariantMapper variant = mock(ActionEntityVariantMapper.class);
        doReturn(CheckExistenceAction.class).when(variant)
                                            .actionType();
        doReturn(CheckExistenceActionDetailsEntity.class).when(variant)
                                                         .detailsType();
        when(variant.toEntity(action, 1L, 2L)).thenReturn(details);
        ActionEntityMapper mapper = new ActionEntityMapper(mock(PositionEntityMapper.class), List.of(variant));

        ActionEntity entity = mapper.toEntity(action, 1L, 2L);

        assertSame(details, entity.getDetails());
    }

    @Test
    @DisplayName("check existence details use their registered domain mapper")
    void fromEntity_mapsCheckExistenceAction() {
        CheckExistenceAction action = mock(CheckExistenceAction.class);
        CheckExistenceActionDetailsEntity details = new CheckExistenceActionDetailsEntity();
        ActionEntity entity = new ActionEntity().setDetails(details);
        ActionEntityVariantMapper variant = mock(ActionEntityVariantMapper.class);
        doReturn(CheckExistenceAction.class).when(variant)
                                            .actionType();
        doReturn(CheckExistenceActionDetailsEntity.class).when(variant)
                                                         .detailsType();
        when(variant.fromEntity(any(ActionEntity.class), eq(details), any())).thenReturn(action);
        ActionEntityMapper mapper = new ActionEntityMapper(mock(PositionEntityMapper.class), List.of(variant));

        Action mapped = mapper.fromEntity(entity);

        assertSame(action, mapped);
    }

    @Test
    @DisplayName("select actions use their registered persistence mapper")
    void toEntity_mapsSelectDetails() {
        SelectAction action = mock(SelectAction.class);
        SelectionDetailsEntity details = new SelectionDetailsEntity();
        ActionEntityVariantMapper variant = mock(ActionEntityVariantMapper.class);
        doReturn(SelectAction.class).when(variant)
                                    .actionType();
        doReturn(SelectionDetailsEntity.class).when(variant)
                                              .detailsType();
        when(variant.toEntity(action, 1L, 2L)).thenReturn(details);
        ActionEntityMapper mapper = new ActionEntityMapper(mock(PositionEntityMapper.class), List.of(variant));

        ActionEntity entity = mapper.toEntity(action, 1L, 2L);

        assertSame(details, entity.getDetails());
    }

    @Test
    @DisplayName("select details use their registered domain mapper")
    void fromEntity_mapsSelectAction() {
        SelectAction action = mock(SelectAction.class);
        SelectionDetailsEntity details = new SelectionDetailsEntity();
        ActionEntity entity = new ActionEntity().setDetails(details);
        ActionEntityVariantMapper variant = mock(ActionEntityVariantMapper.class);
        doReturn(SelectAction.class).when(variant)
                                    .actionType();
        doReturn(SelectionDetailsEntity.class).when(variant)
                                              .detailsType();
        when(variant.fromEntity(any(ActionEntity.class), eq(details), any())).thenReturn(action);
        ActionEntityMapper mapper = new ActionEntityMapper(mock(PositionEntityMapper.class), List.of(variant));

        Action mapped = mapper.fromEntity(entity);

        assertSame(action, mapped);
    }

    @Test
    @DisplayName("check text actions use their registered persistence mapper")
    void toEntity_mapsCheckTextDetails() {
        TextCheckAction action = mock(TextCheckAction.class);
        TextCheckDetailsEntity details = new TextCheckDetailsEntity();
        ActionEntityVariantMapper variant = mock(ActionEntityVariantMapper.class);
        doReturn(TextCheckAction.class).when(variant)
                                       .actionType();
        doReturn(TextCheckDetailsEntity.class).when(variant)
                                              .detailsType();
        when(variant.toEntity(action, 1L, 2L)).thenReturn(details);
        ActionEntityMapper mapper = new ActionEntityMapper(mock(PositionEntityMapper.class), List.of(variant));

        ActionEntity entity = mapper.toEntity(action, 1L, 2L);

        assertSame(details, entity.getDetails());
    }

    @Test
    @DisplayName("check text details use their registered domain mapper")
    void fromEntity_mapsCheckTextAction() {
        TextCheckAction action = mock(TextCheckAction.class);
        TextCheckDetailsEntity details = new TextCheckDetailsEntity();
        ActionEntity entity = new ActionEntity().setDetails(details);
        ActionEntityVariantMapper variant = mock(ActionEntityVariantMapper.class);
        doReturn(TextCheckAction.class).when(variant)
                                       .actionType();
        doReturn(TextCheckDetailsEntity.class).when(variant)
                                              .detailsType();
        when(variant.fromEntity(any(ActionEntity.class), eq(details), any())).thenReturn(action);
        ActionEntityMapper mapper = new ActionEntityMapper(mock(PositionEntityMapper.class), List.of(variant));

        Action mapped = mapper.fromEntity(entity);

        assertSame(action, mapped);
    }

    @Test
    @DisplayName("check cookie actions use their registered persistence mapper")
    void toEntity_mapsCheckCookieDetails() {
        CheckCookieAction action = mock(CheckCookieAction.class);
        CookieSearchDetailsEntity details = new CookieSearchDetailsEntity();
        ActionEntityVariantMapper variant = mock(ActionEntityVariantMapper.class);
        doReturn(CheckCookieAction.class).when(variant)
                                         .actionType();
        doReturn(CookieSearchDetailsEntity.class).when(variant)
                                                 .detailsType();
        when(variant.toEntity(action, 1L, 2L)).thenReturn(details);
        ActionEntityMapper mapper = new ActionEntityMapper(mock(PositionEntityMapper.class), List.of(variant));

        ActionEntity entity = mapper.toEntity(action, 1L, 2L);

        assertSame(details, entity.getDetails());
    }

    @Test
    @DisplayName("check cookie details use their registered domain mapper")
    void fromEntity_mapsCheckCookieAction() {
        CheckCookieAction action = mock(CheckCookieAction.class);
        CookieSearchDetailsEntity details = new CookieSearchDetailsEntity();
        ActionEntity entity = new ActionEntity().setDetails(details);
        ActionEntityVariantMapper variant = mock(ActionEntityVariantMapper.class);
        doReturn(CheckCookieAction.class).when(variant)
                                         .actionType();
        doReturn(CookieSearchDetailsEntity.class).when(variant)
                                                 .detailsType();
        when(variant.fromEntity(any(ActionEntity.class), eq(details), any())).thenReturn(action);
        ActionEntityMapper mapper = new ActionEntityMapper(mock(PositionEntityMapper.class), List.of(variant));

        Action mapped = mapper.fromEntity(entity);

        assertSame(action, mapped);
    }

    @Test
    @DisplayName("check session storage actions use their registered persistence mapper")
    void toEntity_mapsCheckSessionStorageDetails() {
        CheckSessionStorageAction action = mock(CheckSessionStorageAction.class);
        SessionStorageSearchDetailsEntity details = new SessionStorageSearchDetailsEntity();
        ActionEntityVariantMapper variant = mock(ActionEntityVariantMapper.class);
        doReturn(CheckSessionStorageAction.class).when(variant)
                                                 .actionType();
        doReturn(SessionStorageSearchDetailsEntity.class).when(variant)
                                                         .detailsType();
        when(variant.toEntity(action, 1L, 2L)).thenReturn(details);
        ActionEntityMapper mapper = new ActionEntityMapper(mock(PositionEntityMapper.class), List.of(variant));

        ActionEntity entity = mapper.toEntity(action, 1L, 2L);

        assertSame(details, entity.getDetails());
    }

    @Test
    @DisplayName("check session storage details use their registered domain mapper")
    void fromEntity_mapsCheckSessionStorageAction() {
        CheckSessionStorageAction action = mock(CheckSessionStorageAction.class);
        SessionStorageSearchDetailsEntity details = new SessionStorageSearchDetailsEntity();
        ActionEntity entity = new ActionEntity().setDetails(details);
        ActionEntityVariantMapper variant = mock(ActionEntityVariantMapper.class);
        doReturn(CheckSessionStorageAction.class).when(variant)
                                                 .actionType();
        doReturn(SessionStorageSearchDetailsEntity.class).when(variant)
                                                         .detailsType();
        when(variant.fromEntity(any(ActionEntity.class), eq(details), any())).thenReturn(action);
        ActionEntityMapper mapper = new ActionEntityMapper(mock(PositionEntityMapper.class), List.of(variant));

        Action mapped = mapper.fromEntity(entity);

        assertSame(action, mapped);
    }

    @Test
    @DisplayName("check local storage actions use their registered persistence mapper")
    void toEntity_mapsCheckLocalStorageDetails() {
        CheckLocalStorageAction action = mock(CheckLocalStorageAction.class);
        LocalStorageSearchDetailsEntity details = new LocalStorageSearchDetailsEntity();
        ActionEntityVariantMapper variant = mock(ActionEntityVariantMapper.class);
        doReturn(CheckLocalStorageAction.class).when(variant)
                                               .actionType();
        doReturn(LocalStorageSearchDetailsEntity.class).when(variant)
                                                       .detailsType();
        when(variant.toEntity(action, 1L, 2L)).thenReturn(details);
        ActionEntityMapper mapper = new ActionEntityMapper(mock(PositionEntityMapper.class), List.of(variant));

        ActionEntity entity = mapper.toEntity(action, 1L, 2L);

        assertSame(details, entity.getDetails());
    }

    @Test
    @DisplayName("check local storage details use their registered domain mapper")
    void fromEntity_mapsCheckLocalStorageAction() {
        CheckLocalStorageAction action = mock(CheckLocalStorageAction.class);
        LocalStorageSearchDetailsEntity details = new LocalStorageSearchDetailsEntity();
        ActionEntity entity = new ActionEntity().setDetails(details);
        ActionEntityVariantMapper variant = mock(ActionEntityVariantMapper.class);
        doReturn(CheckLocalStorageAction.class).when(variant)
                                               .actionType();
        doReturn(LocalStorageSearchDetailsEntity.class).when(variant)
                                                       .detailsType();
        when(variant.fromEntity(any(ActionEntity.class), eq(details), any())).thenReturn(action);
        ActionEntityMapper mapper = new ActionEntityMapper(mock(PositionEntityMapper.class), List.of(variant));

        Action mapped = mapper.fromEntity(entity);

        assertSame(action, mapped);
    }

    @Test
    @DisplayName("switch website actions use their registered persistence mapper")
    void toEntity_mapsSwitchWebsiteDetails() {
        SwitchWebsiteAction action = mock(SwitchWebsiteAction.class);
        SwitchWebsiteDetailsEntity details = new SwitchWebsiteDetailsEntity();
        ActionEntityVariantMapper variant = mock(ActionEntityVariantMapper.class);
        doReturn(SwitchWebsiteAction.class).when(variant)
                                           .actionType();
        doReturn(SwitchWebsiteDetailsEntity.class).when(variant)
                                                  .detailsType();
        when(variant.toEntity(action, 1L, 2L)).thenReturn(details);
        ActionEntityMapper mapper = new ActionEntityMapper(mock(PositionEntityMapper.class), List.of(variant));

        ActionEntity entity = mapper.toEntity(action, 1L, 2L);

        assertSame(details, entity.getDetails());
    }

    @Test
    @DisplayName("switch website details use their registered domain mapper")
    void fromEntity_mapsSwitchWebsiteAction() {
        SwitchWebsiteAction action = mock(SwitchWebsiteAction.class);
        SwitchWebsiteDetailsEntity details = new SwitchWebsiteDetailsEntity();
        ActionEntity entity = new ActionEntity().setDetails(details);
        ActionEntityVariantMapper variant = mock(ActionEntityVariantMapper.class);
        doReturn(SwitchWebsiteAction.class).when(variant)
                                           .actionType();
        doReturn(SwitchWebsiteDetailsEntity.class).when(variant)
                                                  .detailsType();
        when(variant.fromEntity(any(ActionEntity.class), eq(details), any())).thenReturn(action);
        ActionEntityMapper mapper = new ActionEntityMapper(mock(PositionEntityMapper.class), List.of(variant));

        Action mapped = mapper.fromEntity(entity);

        assertSame(action, mapped);
    }

    @Test
    @DisplayName("wait actions use their registered persistence mapper")
    void toEntity_mapsWaitDetails() {
        ExplicitWaitAction action = mock(ExplicitWaitAction.class);
        ExplicitWaitDetailsEntity details = new ExplicitWaitDetailsEntity();
        ActionEntityVariantMapper variant = mock(ActionEntityVariantMapper.class);
        doReturn(ExplicitWaitAction.class).when(variant)
                                          .actionType();
        doReturn(ExplicitWaitDetailsEntity.class).when(variant)
                                                 .detailsType();
        when(variant.toEntity(action, 1L, 2L)).thenReturn(details);
        ActionEntityMapper mapper = new ActionEntityMapper(mock(PositionEntityMapper.class), List.of(variant));

        ActionEntity entity = mapper.toEntity(action, 1L, 2L);

        assertSame(details, entity.getDetails());
    }

    @Test
    @DisplayName("wait details use their registered domain mapper")
    void fromEntity_mapsWaitAction() {
        ExplicitWaitAction action = mock(ExplicitWaitAction.class);
        ExplicitWaitDetailsEntity details = new ExplicitWaitDetailsEntity();
        ActionEntity entity = new ActionEntity().setDetails(details);
        ActionEntityVariantMapper variant = mock(ActionEntityVariantMapper.class);
        doReturn(ExplicitWaitAction.class).when(variant)
                                          .actionType();
        doReturn(ExplicitWaitDetailsEntity.class).when(variant)
                                                 .detailsType();
        when(variant.fromEntity(any(ActionEntity.class), eq(details), any())).thenReturn(action);
        ActionEntityMapper mapper = new ActionEntityMapper(mock(PositionEntityMapper.class), List.of(variant));

        Action mapped = mapper.fromEntity(entity);

        assertSame(action, mapped);
    }

    @Test
    @DisplayName("check element value actions use their registered persistence mapper")
    void toEntity_mapsCheckElementValueDetails() {
        ElementValueCheckAction action = mock(ElementValueCheckAction.class);
        ElementValueCheckDetailsEntity details = new ElementValueCheckDetailsEntity();
        ActionEntityVariantMapper variant = mock(ActionEntityVariantMapper.class);
        doReturn(ElementValueCheckAction.class).when(variant)
                                               .actionType();
        doReturn(ElementValueCheckDetailsEntity.class).when(variant)
                                                      .detailsType();
        when(variant.toEntity(action, 1L, 2L)).thenReturn(details);
        ActionEntityMapper mapper = new ActionEntityMapper(mock(PositionEntityMapper.class), List.of(variant));

        ActionEntity entity = mapper.toEntity(action, 1L, 2L);

        assertSame(details, entity.getDetails());
    }

    @Test
    @DisplayName("check element value details use their registered domain mapper")
    void fromEntity_mapsCheckElementValueAction() {
        ElementValueCheckAction action = mock(ElementValueCheckAction.class);
        ElementValueCheckDetailsEntity details = new ElementValueCheckDetailsEntity();
        ActionEntity entity = new ActionEntity().setDetails(details);
        ActionEntityVariantMapper variant = mock(ActionEntityVariantMapper.class);
        doReturn(ElementValueCheckAction.class).when(variant)
                                               .actionType();
        doReturn(ElementValueCheckDetailsEntity.class).when(variant)
                                                      .detailsType();
        when(variant.fromEntity(any(ActionEntity.class), eq(details), any())).thenReturn(action);
        ActionEntityMapper mapper = new ActionEntityMapper(mock(PositionEntityMapper.class), List.of(variant));

        Action mapped = mapper.fromEntity(entity);

        assertSame(action, mapped);
    }

    @Test
    @DisplayName("check downloaded file actions use their registered persistence mapper")
    void toEntity_mapsCheckDownloadedFileDetails() {
        CheckDownloadedFileAction action = mock(CheckDownloadedFileAction.class);
        DownloadedFileCheckDetailsEntity details = new DownloadedFileCheckDetailsEntity();
        ActionEntityVariantMapper variant = mock(ActionEntityVariantMapper.class);
        doReturn(CheckDownloadedFileAction.class).when(variant)
                                                 .actionType();
        doReturn(DownloadedFileCheckDetailsEntity.class).when(variant)
                                                        .detailsType();
        when(variant.toEntity(action, 1L, 2L)).thenReturn(details);
        ActionEntityMapper mapper = new ActionEntityMapper(mock(PositionEntityMapper.class), List.of(variant));

        ActionEntity entity = mapper.toEntity(action, 1L, 2L);

        assertSame(details, entity.getDetails());
    }

    @Test
    @DisplayName("check downloaded file details use their registered domain mapper")
    void fromEntity_mapsCheckDownloadedFileAction() {
        CheckDownloadedFileAction action = mock(CheckDownloadedFileAction.class);
        DownloadedFileCheckDetailsEntity details = new DownloadedFileCheckDetailsEntity();
        ActionEntity entity = new ActionEntity().setDetails(details);
        ActionEntityVariantMapper variant = mock(ActionEntityVariantMapper.class);
        doReturn(CheckDownloadedFileAction.class).when(variant)
                                                 .actionType();
        doReturn(DownloadedFileCheckDetailsEntity.class).when(variant)
                                                        .detailsType();
        when(variant.fromEntity(any(ActionEntity.class), eq(details), any())).thenReturn(action);
        ActionEntityMapper mapper = new ActionEntityMapper(mock(PositionEntityMapper.class), List.of(variant));

        Action mapped = mapper.fromEntity(entity);

        assertSame(action, mapped);
    }

    @Test
    @DisplayName("check downloaded document text actions use their registered persistence mapper")
    void toEntity_mapsCheckDownloadedDocumentTextDetails() {
        CheckDownloadedDocumentTextAction action = mock(CheckDownloadedDocumentTextAction.class);
        DownloadedDocumentTextCheckDetailsEntity details = new DownloadedDocumentTextCheckDetailsEntity();
        ActionEntityVariantMapper variant = mock(ActionEntityVariantMapper.class);
        doReturn(CheckDownloadedDocumentTextAction.class).when(variant)
                                                         .actionType();
        doReturn(DownloadedDocumentTextCheckDetailsEntity.class).when(variant)
                                                                .detailsType();
        when(variant.toEntity(action, 1L, 2L)).thenReturn(details);
        ActionEntityMapper mapper = new ActionEntityMapper(mock(PositionEntityMapper.class), List.of(variant));

        ActionEntity entity = mapper.toEntity(action, 1L, 2L);

        assertSame(details, entity.getDetails());
    }

    @Test
    @DisplayName("check downloaded document text details use their registered domain mapper")
    void fromEntity_mapsCheckDownloadedDocumentTextAction() {
        CheckDownloadedDocumentTextAction action = mock(CheckDownloadedDocumentTextAction.class);
        DownloadedDocumentTextCheckDetailsEntity details = new DownloadedDocumentTextCheckDetailsEntity();
        ActionEntity entity = new ActionEntity().setDetails(details);
        ActionEntityVariantMapper variant = mock(ActionEntityVariantMapper.class);
        doReturn(CheckDownloadedDocumentTextAction.class).when(variant)
                                                         .actionType();
        doReturn(DownloadedDocumentTextCheckDetailsEntity.class).when(variant)
                                                                .detailsType();
        when(variant.fromEntity(any(ActionEntity.class), eq(details), any())).thenReturn(action);
        ActionEntityMapper mapper = new ActionEntityMapper(mock(PositionEntityMapper.class), List.of(variant));

        Action mapped = mapper.fromEntity(entity);

        assertSame(action, mapped);
    }

    @Test
    @DisplayName("move viewport actions use their registered persistence mapper")
    void toEntity_mapsMoveViewportDetails() {
        MoveViewportAction action = mock(MoveViewportAction.class);
        ViewportMoveDetailsEntity details = new ViewportMoveDetailsEntity();
        ActionEntityVariantMapper variant = mock(ActionEntityVariantMapper.class);
        doReturn(MoveViewportAction.class).when(variant)
                                          .actionType();
        doReturn(ViewportMoveDetailsEntity.class).when(variant)
                                                 .detailsType();
        when(variant.toEntity(action, 1L, 2L)).thenReturn(details);
        ActionEntityMapper mapper = new ActionEntityMapper(mock(PositionEntityMapper.class), List.of(variant));

        ActionEntity entity = mapper.toEntity(action, 1L, 2L);

        assertSame(details, entity.getDetails());
    }

    @Test
    @DisplayName("move viewport details use their registered domain mapper")
    void fromEntity_mapsMoveViewportAction() {
        MoveViewportAction action = mock(MoveViewportAction.class);
        ViewportMoveDetailsEntity details = new ViewportMoveDetailsEntity();
        ActionEntity entity = new ActionEntity().setDetails(details);
        ActionEntityVariantMapper variant = mock(ActionEntityVariantMapper.class);
        doReturn(MoveViewportAction.class).when(variant)
                                          .actionType();
        doReturn(ViewportMoveDetailsEntity.class).when(variant)
                                                 .detailsType();
        when(variant.fromEntity(any(ActionEntity.class), eq(details), any())).thenReturn(action);
        ActionEntityMapper mapper = new ActionEntityMapper(mock(PositionEntityMapper.class), List.of(variant));

        Action mapped = mapper.fromEntity(entity);

        assertSame(action, mapped);
    }

    @Test
    @DisplayName("An unregistered action cannot be persisted")
    void toEntity_rejectsUnregisteredAction() {
        Action action = mock(Action.class);
        ActionEntityMapper mapper = new ActionEntityMapper(mock(PositionEntityMapper.class), List.of());

        assertThrows(MappingException.class, () -> mapper.toEntity(action, 1L, 2L));
    }

    @Test
    @DisplayName("Unregistered details cannot be mapped to a domain action")
    void fromEntity_rejectsUnregisteredDetails() {
        ActionEntity entity = new ActionEntity().setDetails(new UnsupportedDetailsEntity());
        ActionEntityMapper mapper = new ActionEntityMapper(mock(PositionEntityMapper.class), List.of());

        assertThrows(MappingException.class, () -> mapper.fromEntity(entity));
    }

    private static class UnsupportedDetailsEntity extends ActionDetailsEntity {}

}

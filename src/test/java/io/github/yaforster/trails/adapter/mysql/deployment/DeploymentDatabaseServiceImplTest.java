package io.github.yaforster.trails.adapter.mysql.deployment;

import io.github.yaforster.trails.app.services.DeploymentDatabaseService.StageDeployment;
import io.github.yaforster.trails.app.services.StageDatabaseService;
import io.github.yaforster.trails.app.services.StageDatabaseService.StageDetails;
import io.github.yaforster.trails.core.definition.DeploymentDefinition;
import io.github.yaforster.trails.core.persisted.PersistedDeployment;
import io.github.yaforster.trails.core.persisted.PersistedStage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.time.Instant;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class DeploymentDatabaseServiceImplTest {

    private final DeploymentRepository deploymentRepository = mock(DeploymentRepository.class);
    private final StageDatabaseService stageDatabaseService = mock(StageDatabaseService.class);
    private final DeploymentDatabaseServiceImpl service = new DeploymentDatabaseServiceImpl(deploymentRepository,
            stageDatabaseService, new DeploymentEntityMapper());

    @Test
    @DisplayName("Store Deployment should Return Empty when Stage Does Not Belong To Application")
    void storeDeployment_shouldReturnEmpty_whenStageDoesNotBelongToApplication() {
        when(stageDatabaseService.getStage(new StageDetails(7L, 9L, true))).thenReturn(Optional.empty());
        DeploymentDefinition definition = new DeploymentDefinition("1.2.3", Instant.now());

        Optional<PersistedDeployment> result = service.storeDeployment(new StageDeployment(7L, 9L, definition));

        assertTrue(result.isEmpty());
        verify(deploymentRepository, never()).save(org.mockito.ArgumentMatchers.any());
    }

    @Test
    @DisplayName("Store Deployment should Persist Deployment For Application Stage — Present")
    void storeDeployment_shouldPersistDeploymentForApplicationStage_Present() {
        Instant deployedAt = Instant.parse("2026-05-24T12:15:30Z");
        when(stageDatabaseService.getStage(new StageDetails(7L, 9L, true))).thenReturn(
                Optional.of(new PersistedStage(9L, 7L, "stage", "https://example.org", false)));
        when(deploymentRepository.save(org.mockito.ArgumentMatchers.any(DeploymentEntity.class))).thenAnswer(
                invocation -> invocation.<DeploymentEntity>getArgument(0)
                                        .setId(55L));

        Optional<PersistedDeployment> result = service.storeDeployment(
                new StageDeployment(7L, 9L, new DeploymentDefinition("1.2.3", deployedAt)));

        assertTrue(result.isPresent());

        ArgumentCaptor<DeploymentEntity> captor = ArgumentCaptor.forClass(DeploymentEntity.class);
        verify(deploymentRepository).save(captor.capture());
    }

    @Test
    @DisplayName("Store Deployment should Persist Deployment For Application Stage — Equals")
    void storeDeployment_shouldPersistDeploymentForApplicationStage_Equals() {
        Instant deployedAt = Instant.parse("2026-05-24T12:15:30Z");
        when(stageDatabaseService.getStage(new StageDetails(7L, 9L, true))).thenReturn(
                Optional.of(new PersistedStage(9L, 7L, "stage", "https://example.org", false)));
        when(deploymentRepository.save(org.mockito.ArgumentMatchers.any(DeploymentEntity.class))).thenAnswer(
                invocation -> invocation.<DeploymentEntity>getArgument(0)
                                        .setId(55L));

        Optional<PersistedDeployment> result = service.storeDeployment(
                new StageDeployment(7L, 9L, new DeploymentDefinition("1.2.3", deployedAt)));

        assertEquals(55L, result.get()
                                .id());

        ArgumentCaptor<DeploymentEntity> captor = ArgumentCaptor.forClass(DeploymentEntity.class);
        verify(deploymentRepository).save(captor.capture());
    }

    @Test
    @DisplayName("Store Deployment should Persist Deployment For Application Stage — Equals3")
    void storeDeployment_shouldPersistDeploymentForApplicationStage_Equals3() {
        Instant deployedAt = Instant.parse("2026-05-24T12:15:30Z");
        when(stageDatabaseService.getStage(new StageDetails(7L, 9L, true))).thenReturn(
                Optional.of(new PersistedStage(9L, 7L, "stage", "https://example.org", false)));
        when(deploymentRepository.save(org.mockito.ArgumentMatchers.any(DeploymentEntity.class))).thenAnswer(
                invocation -> invocation.<DeploymentEntity>getArgument(0)
                                        .setId(55L));

        Optional<PersistedDeployment> result = service.storeDeployment(
                new StageDeployment(7L, 9L, new DeploymentDefinition("1.2.3", deployedAt)));

        assertEquals(7L, result.get()
                               .applicationId());

        ArgumentCaptor<DeploymentEntity> captor = ArgumentCaptor.forClass(DeploymentEntity.class);
        verify(deploymentRepository).save(captor.capture());
    }

    @Test
    @DisplayName("Store Deployment should Persist Deployment For Application Stage — Equals4")
    void storeDeployment_shouldPersistDeploymentForApplicationStage_Equals4() {
        Instant deployedAt = Instant.parse("2026-05-24T12:15:30Z");
        when(stageDatabaseService.getStage(new StageDetails(7L, 9L, true))).thenReturn(
                Optional.of(new PersistedStage(9L, 7L, "stage", "https://example.org", false)));
        when(deploymentRepository.save(org.mockito.ArgumentMatchers.any(DeploymentEntity.class))).thenAnswer(
                invocation -> invocation.<DeploymentEntity>getArgument(0)
                                        .setId(55L));

        Optional<PersistedDeployment> result = service.storeDeployment(
                new StageDeployment(7L, 9L, new DeploymentDefinition("1.2.3", deployedAt)));

        assertEquals(9L, result.get()
                               .stageId());

        ArgumentCaptor<DeploymentEntity> captor = ArgumentCaptor.forClass(DeploymentEntity.class);
        verify(deploymentRepository).save(captor.capture());
    }

    @Test
    @DisplayName("Store Deployment should Persist Deployment For Application Stage — Equals5")
    void storeDeployment_shouldPersistDeploymentForApplicationStage_Equals5() {
        Instant deployedAt = Instant.parse("2026-05-24T12:15:30Z");
        when(stageDatabaseService.getStage(new StageDetails(7L, 9L, true))).thenReturn(
                Optional.of(new PersistedStage(9L, 7L, "stage", "https://example.org", false)));
        when(deploymentRepository.save(org.mockito.ArgumentMatchers.any(DeploymentEntity.class))).thenAnswer(
                invocation -> invocation.<DeploymentEntity>getArgument(0)
                                        .setId(55L));

        Optional<PersistedDeployment> result = service.storeDeployment(
                new StageDeployment(7L, 9L, new DeploymentDefinition("1.2.3", deployedAt)));

        assertEquals("1.2.3", result.get()
                                    .version());

        ArgumentCaptor<DeploymentEntity> captor = ArgumentCaptor.forClass(DeploymentEntity.class);
        verify(deploymentRepository).save(captor.capture());
    }

    @Test
    @DisplayName("Store Deployment should Persist Deployment For Application Stage — Equals6")
    void storeDeployment_shouldPersistDeploymentForApplicationStage_Equals6() {
        Instant deployedAt = Instant.parse("2026-05-24T12:15:30Z");
        when(stageDatabaseService.getStage(new StageDetails(7L, 9L, true))).thenReturn(
                Optional.of(new PersistedStage(9L, 7L, "stage", "https://example.org", false)));
        when(deploymentRepository.save(org.mockito.ArgumentMatchers.any(DeploymentEntity.class))).thenAnswer(
                invocation -> invocation.<DeploymentEntity>getArgument(0)
                                        .setId(55L));

        Optional<PersistedDeployment> result = service.storeDeployment(
                new StageDeployment(7L, 9L, new DeploymentDefinition("1.2.3", deployedAt)));

        assertEquals(deployedAt, result.get()
                                       .deployedAt());

        ArgumentCaptor<DeploymentEntity> captor = ArgumentCaptor.forClass(DeploymentEntity.class);
        verify(deploymentRepository).save(captor.capture());
    }

    @Test
    @DisplayName("Store Deployment should Persist Deployment For Application Stage — Value Application Id")
    void storeDeployment_shouldPersistDeploymentForApplicationStage_ValueApplicationId() {
        Instant deployedAt = Instant.parse("2026-05-24T12:15:30Z");
        when(stageDatabaseService.getStage(new StageDetails(7L, 9L, true))).thenReturn(
                Optional.of(new PersistedStage(9L, 7L, "stage", "https://example.org", false)));
        when(deploymentRepository.save(org.mockito.ArgumentMatchers.any(DeploymentEntity.class))).thenAnswer(
                invocation -> invocation.<DeploymentEntity>getArgument(0)
                                        .setId(55L));

        Optional<PersistedDeployment> result = service.storeDeployment(
                new StageDeployment(7L, 9L, new DeploymentDefinition("1.2.3", deployedAt)));

        ArgumentCaptor<DeploymentEntity> captor = ArgumentCaptor.forClass(DeploymentEntity.class);
        verify(deploymentRepository).save(captor.capture());
        assertEquals(7L, captor.getValue()
                               .getApplicationId());
    }

    @Test
    @DisplayName("Store Deployment should Persist Deployment For Application Stage — Value Stage Id")
    void storeDeployment_shouldPersistDeploymentForApplicationStage_ValueStageId() {
        Instant deployedAt = Instant.parse("2026-05-24T12:15:30Z");
        when(stageDatabaseService.getStage(new StageDetails(7L, 9L, true))).thenReturn(
                Optional.of(new PersistedStage(9L, 7L, "stage", "https://example.org", false)));
        when(deploymentRepository.save(org.mockito.ArgumentMatchers.any(DeploymentEntity.class))).thenAnswer(
                invocation -> invocation.<DeploymentEntity>getArgument(0)
                                        .setId(55L));

        Optional<PersistedDeployment> result = service.storeDeployment(
                new StageDeployment(7L, 9L, new DeploymentDefinition("1.2.3", deployedAt)));

        ArgumentCaptor<DeploymentEntity> captor = ArgumentCaptor.forClass(DeploymentEntity.class);
        verify(deploymentRepository).save(captor.capture());
        assertEquals(9L, captor.getValue()
                               .getStageId());
    }

    @Test
    @DisplayName("Store Deployment should Persist Deployment For Application Stage — Value Version")
    void storeDeployment_shouldPersistDeploymentForApplicationStage_ValueVersion() {
        Instant deployedAt = Instant.parse("2026-05-24T12:15:30Z");
        when(stageDatabaseService.getStage(new StageDetails(7L, 9L, true))).thenReturn(
                Optional.of(new PersistedStage(9L, 7L, "stage", "https://example.org", false)));
        when(deploymentRepository.save(org.mockito.ArgumentMatchers.any(DeploymentEntity.class))).thenAnswer(
                invocation -> invocation.<DeploymentEntity>getArgument(0)
                                        .setId(55L));

        Optional<PersistedDeployment> result = service.storeDeployment(
                new StageDeployment(7L, 9L, new DeploymentDefinition("1.2.3", deployedAt)));

        ArgumentCaptor<DeploymentEntity> captor = ArgumentCaptor.forClass(DeploymentEntity.class);
        verify(deploymentRepository).save(captor.capture());
        assertEquals("1.2.3", captor.getValue()
                                    .getVersion());
    }

    @Test
    @DisplayName("Store Deployment should Persist Deployment For Application Stage — Value Deployed At")
    void storeDeployment_shouldPersistDeploymentForApplicationStage_ValueDeployedAt() {
        Instant deployedAt = Instant.parse("2026-05-24T12:15:30Z");
        when(stageDatabaseService.getStage(new StageDetails(7L, 9L, true))).thenReturn(
                Optional.of(new PersistedStage(9L, 7L, "stage", "https://example.org", false)));
        when(deploymentRepository.save(org.mockito.ArgumentMatchers.any(DeploymentEntity.class))).thenAnswer(
                invocation -> invocation.<DeploymentEntity>getArgument(0)
                                        .setId(55L));

        Optional<PersistedDeployment> result = service.storeDeployment(
                new StageDeployment(7L, 9L, new DeploymentDefinition("1.2.3", deployedAt)));

        ArgumentCaptor<DeploymentEntity> captor = ArgumentCaptor.forClass(DeploymentEntity.class);
        verify(deploymentRepository).save(captor.capture());
        assertEquals(deployedAt, captor.getValue()
                                       .getDeployedAt()
                                       .toInstant());
    }

}

package io.github.yaforster.trails.adapter.mysql.artifact;

import io.github.yaforster.trails.core.ArtifactType;
import io.github.yaforster.trails.core.persisted.PersistedArtifact;
import io.github.yaforster.trails.core.persisted.PersistedArtifactFile;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DownloadedFileEntityMapperTest {

    private final DownloadedFileEntityMapper mapper = new DownloadedFileEntityMapper();

    @Test
    @DisplayName("To Persisted Artifact Should Map File Entity With Content (id)")
    void toPersistedArtifact_ShouldMapFileEntityWithContent_Id() {
        DownloadedFileEntity file = new DownloadedFileEntity().setId(4L)
                                                              .setTestPathResultId(5L)
                                                              .setFileName("report.txt")
                                                              .setContent(new byte[]{1, 2, 3});

        PersistedArtifact result = mapper.toPersistedArtifact(file);
        assertEquals(4L, result.id());
    }

    @Test
    @DisplayName("To Persisted Artifact Should Map File Entity With Content (action result id)")
    void toPersistedArtifact_ShouldMapFileEntityWithContent_ActionResultId() {
        DownloadedFileEntity file = new DownloadedFileEntity().setId(4L)
                                                              .setTestPathResultId(5L)
                                                              .setFileName("report.txt")
                                                              .setContent(new byte[]{1, 2, 3});

        PersistedArtifact result = mapper.toPersistedArtifact(file);
        assertEquals(5L, result.actionResultId());
    }

    @Test
    @DisplayName("To Persisted Artifact Should Map File Entity With Content (type)")
    void toPersistedArtifact_ShouldMapFileEntityWithContent_Type() {
        DownloadedFileEntity file = new DownloadedFileEntity().setId(4L)
                                                              .setTestPathResultId(5L)
                                                              .setFileName("report.txt")
                                                              .setContent(new byte[]{1, 2, 3});

        PersistedArtifact result = mapper.toPersistedArtifact(file);
        assertEquals(ArtifactType.FILE, result.type());
    }

    @Test
    @DisplayName("To Persisted Artifact Should Map File Entity With Content (filename)")
    void toPersistedArtifact_ShouldMapFileEntityWithContent_Filename() {
        DownloadedFileEntity file = new DownloadedFileEntity().setId(4L)
                                                              .setTestPathResultId(5L)
                                                              .setFileName("report.txt")
                                                              .setContent(new byte[]{1, 2, 3});

        PersistedArtifact result = mapper.toPersistedArtifact(file);
        assertEquals("report.txt", result.filename());
    }

    @Test
    @DisplayName("To Persisted Artifact Should Map File Entity With Content (content type)")
    void toPersistedArtifact_ShouldMapFileEntityWithContent_ContentTypeAbsent() {
        DownloadedFileEntity file = new DownloadedFileEntity().setId(4L)
                                                              .setTestPathResultId(5L)
                                                              .setFileName("report.txt")
                                                              .setContent(new byte[]{1, 2, 3});

        PersistedArtifact result = mapper.toPersistedArtifact(file);
        assertNull(result.contentType());
    }

    @Test
    @DisplayName("To Persisted Artifact Should Map File Entity With Content (size)")
    void toPersistedArtifact_ShouldMapFileEntityWithContent_Size() {
        DownloadedFileEntity file = new DownloadedFileEntity().setId(4L)
                                                              .setTestPathResultId(5L)
                                                              .setFileName("report.txt")
                                                              .setContent(new byte[]{1, 2, 3});

        PersistedArtifact result = mapper.toPersistedArtifact(file);
        assertEquals(3L, result.size());
    }

    @Test
    @DisplayName("To Persisted Artifact Should Map File Entity With Content (storage key)")
    void toPersistedArtifact_ShouldMapFileEntityWithContent_StorageKeyAbsent() {
        DownloadedFileEntity file = new DownloadedFileEntity().setId(4L)
                                                              .setTestPathResultId(5L)
                                                              .setFileName("report.txt")
                                                              .setContent(new byte[]{1, 2, 3});

        PersistedArtifact result = mapper.toPersistedArtifact(file);
        assertNull(result.storageKey());
    }

    @Test
    @DisplayName("To Persisted Artifact Should Map Zero Size For Null Content")
    void toPersistedArtifact_ShouldMapZeroSizeForNullContent() {
        DownloadedFileEntity file = new DownloadedFileEntity().setId(6L)
                                                              .setTestPathResultId(7L)
                                                              .setFileName("empty.txt")
                                                              .setContent(null);

        PersistedArtifact result = mapper.toPersistedArtifact(file);

        assertEquals(0L, result.size());
    }

    @Test
    @DisplayName("To Persisted Artifact File Should Map File Entity")
    void toPersistedArtifactFile_ShouldMapFileEntity() {
        byte[] content = new byte[]{7, 8, 9};
        DownloadedFileEntity file = new DownloadedFileEntity().setId(8L)
                                                              .setFileName("artifact.bin")
                                                              .setContent(content);

        PersistedArtifactFile result = mapper.toPersistedArtifactFile(file);

        assertEquals(8L, result.id());
        assertEquals("artifact.bin", result.fileName());
        assertNull(result.contentType());
        assertArrayEquals(content, result.content());
    }

}

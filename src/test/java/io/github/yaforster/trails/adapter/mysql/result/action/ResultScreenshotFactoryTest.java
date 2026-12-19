package io.github.yaforster.trails.adapter.mysql.result.action;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.assertj.core.api.Assertions.assertThat;

class ResultScreenshotFactoryTest {

    @Test
    @DisplayName("A data URI produces a screenshot")
    void shouldCreateScreenshot_whenDataUriIsValid() {
        ResultScreenshotFactory factory = new ResultScreenshotFactory();

        Optional<ResultScreenshotEntity> result = factory.fromBase64(7L, "data:image/png;base64,AQID");

        assertThat(result).isPresent();
    }

    @Test
    @DisplayName("A screenshot retains the action result ID")
    void shouldRetainResultId_whenDataUriIsValid() {
        ResultScreenshotFactory factory = new ResultScreenshotFactory();

        ResultScreenshotEntity result = factory.fromBase64(7L, "data:image/png;base64,AQID")
                                               .orElseThrow();

        assertThat(result.getResultId()).isEqualTo(7L);
    }

    @Test
    @DisplayName("A screenshot retains the content type from the data URI")
    void shouldRetainContentType_whenDataUriIsValid() {
        ResultScreenshotFactory factory = new ResultScreenshotFactory();

        ResultScreenshotEntity result = factory.fromBase64(7L, "data:image/png;base64,AQID")
                                               .orElseThrow();

        assertThat(result.getContentType()).isEqualTo("image/png");
    }

    @Test
    @DisplayName("A screenshot filename includes the action result ID and extension")
    void shouldNameScreenshot_whenDataUriIsValid() {
        ResultScreenshotFactory factory = new ResultScreenshotFactory();

        ResultScreenshotEntity result = factory.fromBase64(7L, "data:image/png;base64,AQID")
                                               .orElseThrow();

        assertThat(result.getFileName()).isEqualTo("action-result-7.png");
    }

    @Test
    @DisplayName("A screenshot contains the decoded bytes")
    void shouldDecodeScreenshotBytes_whenDataUriIsValid() {
        ResultScreenshotFactory factory = new ResultScreenshotFactory();

        ResultScreenshotEntity result = factory.fromBase64(7L, "data:image/png;base64,AQID")
                                               .orElseThrow();

        assertThat(result.getContent()).containsExactly(new byte[]{1, 2, 3});
    }
    @Test
    @DisplayName("Invalid Base64 does not produce a screenshot")
    void fromBase64_shouldReturnEmpty_whenInputInvalid() {
        ResultScreenshotFactory factory = new ResultScreenshotFactory();

        Optional<ResultScreenshotEntity> result = factory.fromBase64(7L, "%%%");

        assertTrue(result.isEmpty());
    }

    @ParameterizedTest
    @DisplayName("Missing or invalid content does not produce a screenshot")
    @NullAndEmptySource
    @ValueSource(strings = {"  ", "%%%", "data:image/png;base64,", "data:image/png;base64,%%%"})
    void shouldOmitScreenshot_whenContentIsAbsentOrUndecodable(String encoded) {
        ResultScreenshotFactory factory = new ResultScreenshotFactory();

        Optional<ResultScreenshotEntity> result = factory.fromBase64(7L, encoded);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @DisplayName("Screenshot filenames use the extension for their MIME type")
    @CsvSource({"image/png,.png", "image/jpeg,.jpg", "image/jpg,.jpg", "image/webp,.webp", "image/gif,.gif",
            "image/JPEG,.jpg", "application/octet-stream,.png"})
    void shouldRetainMimeTypeAndChooseExtension_whenReadingDataUri(String contentType, String extension) {
        ResultScreenshotFactory factory = new ResultScreenshotFactory();
        String encoded = "data:" + contentType + ";base64,AQID";

        ResultScreenshotEntity result = factory.fromBase64(7L, encoded)
                                               .orElseThrow();

        assertThat(result)
                          .extracting(ResultScreenshotEntity::getResultId, ResultScreenshotEntity::getContentType,
                                  ResultScreenshotEntity::getFileName)
                          .containsExactly(7L, contentType, "action-result-7" + extension);
    }

    @ParameterizedTest
    @DisplayName("Screenshots default to PNG when the MIME type is absent")
    @ValueSource(strings = {"AQID", "  AQID  ", "data:;base64,AQID", "data:,AQID"})
    void shouldDefaultToPng_whenMimeTypeIsAbsent(String encoded) {
        ResultScreenshotFactory factory = new ResultScreenshotFactory();

        ResultScreenshotEntity result = factory.fromBase64(7L, encoded)
                                               .orElseThrow();

        assertThat(result).extracting(ResultScreenshotEntity::getContentType, ResultScreenshotEntity::getFileName)
                          .containsExactly("image/png", "action-result-7.png");
    }

}

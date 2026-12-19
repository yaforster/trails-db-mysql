package io.github.yaforster.trails.adapter.mysql.result.action;

import jakarta.persistence.EntityManager;
import org.hibernate.SessionFactory;
import org.hibernate.stat.Statistics;
import org.springframework.jdbc.core.JdbcTemplate;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;
import org.springframework.transaction.annotation.Transactional;
import static org.assertj.core.api.Assertions.*;

@SpringBootTest
@TestPropertySource(properties = {
        "spring.datasource.url=jdbc:h2:mem:screenshot-inventory;MODE=MySQL;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE",
        "spring.datasource.driver-class-name=org.h2.Driver", "spring.datasource.username=sa",
        "spring.datasource.password=", "spring.jpa.hibernate.ddl-auto=none",
        "spring.jpa.properties.hibernate.generate_statistics=true"})
@Transactional
class ScreenshotInventoryTest {
    @Autowired
    private JdbcTemplate database;
    @Autowired
    private ResultScreenshotRepository screenshots;
    @Autowired
    private EntityManager entities;

    @Test
    @DisplayName("Should Return Only Screenshot IDs In Requested Path without Loading Entities")
    void shouldReturnOnlyScreenshotIdsInRequestedPath_withoutLoadingEntities() {
        String insertResult = "insert into result_entity (id, dtype, success, test_path_result_id) values (?, '2', true, ?)";
        database.update(insertResult, 101L, 7L);
        database.update(insertResult, 102L, 8L);
        database.update(insertResult, 103L, 7L);
        screenshots.save(new ResultScreenshotEntity().setResultId(101L)
                                                     .setFileName("result.png")
                                                     .setContentType("image/png")
                                                     .setContent(new byte[]{1, 2, 3}));
        screenshots.save(new ResultScreenshotEntity().setResultId(102L)
                                                     .setFileName("result.png")
                                                     .setContentType("image/png")
                                                     .setContent(new byte[]{1, 2, 3}));
        entities.flush();
        entities.clear();
        Statistics statistics = entities.getEntityManagerFactory()
                                        .unwrap(SessionFactory.class)
                                        .getStatistics();
        statistics.clear();

        assertThat(screenshots.findActionResultIdsInPath(7L)).containsExactly(101L);
        assertThat(statistics.getEntityLoadCount()).isZero();
    }

}

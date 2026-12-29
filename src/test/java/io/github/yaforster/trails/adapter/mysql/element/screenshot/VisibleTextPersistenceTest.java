package io.github.yaforster.trails.adapter.mysql.element.screenshot;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.yaforster.trails.core.data.ElementType;
import io.github.yaforster.trails.core.test.action.element.LocatorType;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
@TestPropertySource(properties = {
        "spring.datasource.url=jdbc:h2:mem:visible-text-mysql;MODE=MySQL;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE",
        "spring.datasource.driver-class-name=org.h2.Driver", "spring.datasource.username=sa",
        "spring.datasource.password=", "spring.jpa.hibernate.ddl-auto=none"})
@Transactional
class VisibleTextPersistenceTest {

    @Autowired
    private ElementRepository elements;
    @Autowired
    private EntityManager entityManager;

    @Test
    void shouldReloadAllLocatorTypesWithoutChangingExistingOrdinals() {
        for (LocatorType type : LocatorType.values()) {
            ElementEntity element = new ElementEntity().setApplicationId(1L)
                    .setStageId(2L)
                    .setLabel("Continue")
                    .setType(ElementType.BUTTON)
                    .setLocator("Weiter")
                    .setLocatorType(type);
            Long id = elements.save(element).getId();
            entityManager.flush();
            entityManager.clear();

            ElementEntity reloaded = elements.findById(id).orElseThrow();
            assertThat(reloaded.getLocatorType()).isEqualTo(type);
            assertThat(reloaded.getLocator()).isEqualTo("Weiter");
        }
        assertThat(LocatorType.CSS.ordinal()).isZero();
        assertThat(LocatorType.XPATH.ordinal()).isEqualTo(1);
    }
}

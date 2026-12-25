package io.github.yaforster.trails.adapter.mysql.testplan;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.yaforster.trails.adapter.mysql.tag.TagEntity;
import io.github.yaforster.trails.adapter.mysql.tag.TagRepository;
import io.github.yaforster.trails.adapter.mysql.testplan.entity.TestPlanEntity;
import io.github.yaforster.trails.adapter.mysql.testplan.repo.TestPlanRepository;
import io.github.yaforster.trails.app.services.TestPlanDatabaseService.TestPlanTags;
import jakarta.persistence.EntityManager;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
@TestPropertySource(properties = {
        "spring.datasource.url=jdbc:h2:mem:plan-tags;MODE=MySQL;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE",
        "spring.datasource.driver-class-name=org.h2.Driver", "spring.datasource.username=sa",
        "spring.datasource.password=", "spring.jpa.hibernate.ddl-auto=none"})
@Transactional
class TestPlanTagAssignmentPersistenceTest {

    private final TestPlanDatabaseServiceImpl service;
    private final TestPlanRepository plans;
    private final TagRepository tags;
    private final EntityManager entityManager;

    @Autowired
    TestPlanTagAssignmentPersistenceTest(TestPlanDatabaseServiceImpl service, TestPlanRepository plans,
            TagRepository tags, EntityManager entityManager) {
        this.service = service;
        this.plans = plans;
        this.tags = tags;
        this.entityManager = entityManager;
    }

    @Test
    void shouldPersistRemovalOfTheLastTag() {
        TagEntity tag = tags.save(new TagEntity().setLabel("Release").setNormalizedLabel("release"));
        TestPlanEntity plan = plans.save(new TestPlanEntity().setApplicationId(1L).setStageId(2L).setLabel("Plan"));
        Long planId = plan.getId();
        service.replaceTags(new TestPlanTags(1L, 2L, planId, List.of(tag.getId()))).orElseThrow();
        entityManager.flush();
        entityManager.clear();

        service.replaceTags(new TestPlanTags(1L, 2L, planId, List.of())).orElseThrow();
        entityManager.flush();
        entityManager.clear();

        assertThat(plans.findById(planId).orElseThrow().getTags()).isEmpty();
    }
}

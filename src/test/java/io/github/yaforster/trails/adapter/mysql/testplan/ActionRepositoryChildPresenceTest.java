package io.github.yaforster.trails.adapter.mysql.testplan;

import io.github.yaforster.trails.adapter.mysql.testplan.entity.ActionEntity;
import io.github.yaforster.trails.adapter.mysql.testplan.entity.PositionEntity;
import io.github.yaforster.trails.adapter.mysql.testplan.entity.TestPlanEntity;
import io.github.yaforster.trails.adapter.mysql.testplan.entity.details.ExplicitWaitDetailsEntity;
import io.github.yaforster.trails.adapter.mysql.testplan.repo.ActionRepository;
import io.github.yaforster.trails.adapter.mysql.testplan.repo.TestPlanRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@TestPropertySource(properties = {
        "spring.datasource.url=jdbc:h2:mem:bulk-child-presence;MODE=MySQL;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE",
        "spring.datasource.driver-class-name=org.h2.Driver", "spring.datasource.username=sa",
        "spring.datasource.password=", "spring.jpa.hibernate.ddl-auto=none"})
@Transactional
class ActionRepositoryChildPresenceTest {

    @Autowired
    private TestPlanRepository testPlanRepository;
    @Autowired
    private ActionRepository actionRepository;

    @Test
    @DisplayName("Should Exclude Actions From Other Application And Stage")
    void shouldExcludeActionsFromOtherApplicationAndStage() {
        TestPlanEntity matchingPlan = testPlanRepository.save(new TestPlanEntity().setApplicationId(1L)
                                                                                  .setStageId(2L)
                                                                                  .setLabel("matching")
                                                                                  .setTestSteps(List.of())
                                                                                  .setGroups(List.of()));
        TestPlanEntity otherApplicationPlan = testPlanRepository.save(new TestPlanEntity().setApplicationId(3L)
                                                                                          .setStageId(2L)
                                                                                          .setLabel("other application")
                                                                                          .setTestSteps(List.of())
                                                                                          .setGroups(List.of()));
        TestPlanEntity otherStagePlan = testPlanRepository.save(new TestPlanEntity().setApplicationId(1L)
                                                                                    .setStageId(4L)
                                                                                    .setLabel("other stage")
                                                                                    .setTestSteps(List.of())
                                                                                    .setGroups(List.of()));
        actionRepository.save(new ActionEntity().setTestPlanId(matchingPlan.getId())
                                                .setLabel("action")
                                                .setDetails(new ExplicitWaitDetailsEntity(1L))
                                                .setPosition(new PositionEntity()));
        actionRepository.save(new ActionEntity().setTestPlanId(otherApplicationPlan.getId())
                                                .setLabel("action")
                                                .setDetails(new ExplicitWaitDetailsEntity(1L))
                                                .setPosition(new PositionEntity()));
        actionRepository.save(new ActionEntity().setTestPlanId(otherStagePlan.getId())
                                                .setLabel("action")
                                                .setDetails(new ExplicitWaitDetailsEntity(1L))
                                                .setPosition(new PositionEntity()));

        Set<Long> testPlanIds = actionRepository.findTestPlanIdsWithActions(1L, 2L,
                List.of(matchingPlan.getId(), otherApplicationPlan.getId(), otherStagePlan.getId()));

        assertThat(testPlanIds).containsExactly(matchingPlan.getId());
    }

}

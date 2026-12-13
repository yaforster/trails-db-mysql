package io.github.yaforster.trails.adapter.mysql.testplan;

import io.github.yaforster.trails.adapter.mysql.testplan.entity.TestPlanEntity;
import io.github.yaforster.trails.app.services.TestPlanDatabaseService.TestPlanPage;
import io.github.yaforster.trails.core.data.TagFilter;
import io.github.yaforster.trails.core.data.TagMatchMode;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Component;

@Component
public class TagFilteredTestPlanQuery {

    private static final String MATCHED_PLANS = "select matched.id from TestPlanEntity matched join matched.tags tag "
            + "where matched.id = plan.id and tag.id in :tagIds";
    private final EntityManager entityManager;

    public TagFilteredTestPlanQuery(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    public Page<TestPlanEntity> find(TestPlanPage filter, PageRequest pageRequest) {
        String condition = filter.tagFilter()
                                 .matchMode() == TagMatchMode.ALL
                                         ? "(select count(distinct tag.id) from TestPlanEntity matched join matched.tags tag "
                                                 + "where matched.id = plan.id and tag.id in :tagIds) = :tagCount"
                                         : "plan.id in (" + MATCHED_PLANS + ")";
        String scope = "plan.applicationId = :applicationId and plan.stageId = :stageId "
                + "and (:includeRetired = true or plan.retired = false) and " + condition;
        List<TestPlanEntity> plans = selectPlans(scope, filter, pageRequest);
        long total = countPlans(scope, filter);
        return new PageImpl<>(plans, pageRequest, total);
    }

    private List<TestPlanEntity> selectPlans(String scope, TestPlanPage filter, PageRequest pageRequest) {
        TypedQuery<TestPlanEntity> query = entityManager.createQuery(
                "select plan from TestPlanEntity plan where " + scope + " order by plan.id", TestPlanEntity.class);
        applyParameters(query, filter);
        return query.setFirstResult(Math.toIntExact(pageRequest.getOffset()))
                    .setMaxResults(pageRequest.getPageSize())
                    .getResultList();
    }

    private long countPlans(String scope, TestPlanPage filter) {
        TypedQuery<Long> query = entityManager.createQuery("select count(plan) from TestPlanEntity plan where " + scope,
                Long.class);
        applyParameters(query, filter);
        return query.getSingleResult();
    }

    private void applyParameters(TypedQuery<?> query, TestPlanPage filter) {
        TagFilter tagFilter = filter.tagFilter();
        query.setParameter("applicationId", filter.applicationId())
             .setParameter("stageId", filter.stageId())
             .setParameter("includeRetired", filter.includeRetired())
             .setParameter("tagIds", tagFilter.tagIds());
        if (tagFilter.matchMode() == TagMatchMode.ALL) {
            query.setParameter("tagCount", tagFilter.tagIds()
                                                    .size());
        }
    }
}

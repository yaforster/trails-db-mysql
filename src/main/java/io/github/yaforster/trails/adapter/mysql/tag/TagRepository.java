package io.github.yaforster.trails.adapter.mysql.tag;

import java.util.List;
import java.util.Optional;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import io.github.yaforster.trails.core.persisted.TagAffectedTestPlan;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface TagRepository extends JpaRepository<TagEntity, Long>, JpaSpecificationExecutor<TagEntity> {

    boolean existsByNormalizedLabel(String normalizedLabel);

    Optional<TagEntity> findByNormalizedLabel(String normalizedLabel);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select tag from TagEntity tag where tag.id = :tagId")
    Optional<TagEntity> findByIdForUpdate(@Param("tagId") Long tagId);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select tag from TagEntity tag where tag.id in :tagIds order by tag.id")
    List<TagEntity> findAllByIdForUpdate(@Param("tagIds") List<Long> tagIds);

    @Query(value = "select new io.github.yaforster.trails.core.persisted.TagAffectedTestPlan(plan.id, plan.label, "
            + "application.id, application.label, stage.id, stage.label, plan.retired) "
            + "from TestPlanEntity plan join plan.tags tag, ApplicationEntity application, StageEntity stage "
            + "where tag.id = :tagId and application.id = plan.applicationId "
            + "and stage.id = plan.stageId and stage.applicationId = plan.applicationId order by plan.id", countQuery = "select count(plan) from TestPlanEntity plan join plan.tags tag, "
                    + "ApplicationEntity application, StageEntity stage where tag.id = :tagId "
                    + "and application.id = plan.applicationId and stage.id = plan.stageId "
                    + "and stage.applicationId = plan.applicationId")
    Page<TagAffectedTestPlan> findAssignedPlans(@Param("tagId") Long tagId, Pageable pageable);

    @Modifying
    @Query(value = "delete from test_plan_tag where tag_id = :tagId", nativeQuery = true)
    int removePlanAssignments(@Param("tagId") Long tagId);
}

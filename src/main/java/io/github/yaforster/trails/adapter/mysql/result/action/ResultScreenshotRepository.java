package io.github.yaforster.trails.adapter.mysql.result.action;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ResultScreenshotRepository extends JpaRepository<ResultScreenshotEntity, Long> {
    @Query("select screenshot.resultId from ResultScreenshotEntity screenshot where screenshot.resultId in "
            + "(select result.id from ResultEntity result where result.testPathResultId = :pathResultId)")
    Set<Long> findActionResultIdsInPath(@Param("pathResultId") Long pathResultId);

    Optional<ResultScreenshotEntity> findByResultId(Long resultId);

    List<ResultScreenshotEntity> findByResultIdIn(Collection<Long> resultIds);

}

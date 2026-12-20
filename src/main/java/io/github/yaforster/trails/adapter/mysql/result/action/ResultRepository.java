package io.github.yaforster.trails.adapter.mysql.result.action;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ResultRepository extends JpaRepository<ResultEntity, Long> {

    List<ResultEntity> findByTestPathResultIdOrderByExecutionOrderAscIdAsc(Long pathId);

    List<ResultEntity> findByTestPathResultIdInOrderByTestPathResultIdAscExecutionOrderAscIdAsc(
            Collection<Long> pathIds);

    Optional<ResultEntity> findByIdAndTestPathResultId(Long id, Long testPathResultId);

}

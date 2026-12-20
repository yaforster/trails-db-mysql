package io.github.yaforster.trails.adapter.mysql.testdata;

import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TestDataRepository extends JpaRepository<TestDataSetEntity, Long> {

    Optional<TestDataSetEntity> findByIdAndRetiredFalse(Long id);

    Page<TestDataSetEntity> findAllByRetiredFalse(Pageable pageable);

}

package io.github.yaforster.trails.adapter.mysql.result.run;

import jakarta.persistence.*;
import io.github.yaforster.trails.adapter.mysql.tag.TagEntity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.sql.Timestamp;
import java.util.LinkedHashSet;
import java.util.Set;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class TestRunResultEntity {

    @Id
    @GeneratedValue
    private Long id;
    private Long applicationId;
    private Long stageId;
    private Long testPlanId;
    private Timestamp timestamp;
    @Enumerated(EnumType.STRING)
    private TestRunStatus status;
    private String label;
    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(name = "test_run_result_tag", joinColumns = @JoinColumn(name = "test_run_result_id"), inverseJoinColumns = @JoinColumn(name = "tag_id"))
    private Set<TagEntity> tags = new LinkedHashSet<>();

}

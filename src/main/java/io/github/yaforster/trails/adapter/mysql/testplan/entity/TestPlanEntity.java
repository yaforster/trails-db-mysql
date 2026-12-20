package io.github.yaforster.trails.adapter.mysql.testplan.entity;

import io.github.yaforster.trails.adapter.mysql.tag.TagEntity;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import java.sql.Types;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.hibernate.annotations.JdbcTypeCode;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class TestPlanEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long applicationId;
    private Long stageId;
    private String label;
    @JdbcTypeCode(Types.TINYINT)
    private boolean retired;
    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ActionEntity> testSteps;
    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    @JoinColumn(name = "test_plan_id", nullable = false)
    private List<TestPlanGroupEntity> groups;
    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(name = "test_plan_tag", joinColumns = @JoinColumn(name = "test_plan_id"), inverseJoinColumns = @JoinColumn(name = "tag_id"))
    private Set<TagEntity> tags = new LinkedHashSet<>();

}

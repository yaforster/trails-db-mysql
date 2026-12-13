package io.github.yaforster.trails.adapter.mysql.tag;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.hibernate.annotations.JdbcTypeCode;
import java.sql.Types;

@Entity
@Table(name = "tag_entity", uniqueConstraints = @UniqueConstraint(name = "uq_tag_entity_normalized_label", columnNames = "normalized_label"))
@Getter
@Setter
@NoArgsConstructor
@Accessors(chain = true)
public class TagEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 255)
    private String label;
    @Column(name = "normalized_label", nullable = false, length = 255)
    private String normalizedLabel;
    @Column(length = 2000)
    private String description;
    @JdbcTypeCode(Types.TINYINT)
    @Column(nullable = false)
    private boolean retired;
}

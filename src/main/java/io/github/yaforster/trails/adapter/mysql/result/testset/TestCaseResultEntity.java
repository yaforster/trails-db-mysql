package io.github.yaforster.trails.adapter.mysql.result.testset;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.sql.Timestamp;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class TestCaseResultEntity {

    private Timestamp timestamp;
    private String testedInBrowser;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

}

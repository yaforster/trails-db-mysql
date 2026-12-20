package io.github.yaforster.trails.adapter.mysql.testplan.mapper;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;

import io.github.yaforster.trails.adapter.mysql.testplan.entity.instruction.EnvInstructionEntity;
import io.github.yaforster.trails.adapter.mysql.testplan.entity.instruction.FixedValueEntity;
import io.github.yaforster.trails.adapter.mysql.testplan.entity.instruction.RandomValueInstructionEntity;
import io.github.yaforster.trails.adapter.mysql.testplan.entity.instruction.RelativeDateInstructionEntity;
import io.github.yaforster.trails.adapter.mysql.testplan.entity.instruction.TestDataValueInstructionEntity;
import io.github.yaforster.trails.adapter.mysql.testplan.entity.instruction.TimeStampInstructionEntity;
import io.github.yaforster.trails.adapter.mysql.testplan.entity.instruction.ValueComputationInstructionEntity;
import io.github.yaforster.trails.core.test.action.value.EnvInstruction;
import io.github.yaforster.trails.core.test.action.value.FixedValueInstruction;
import io.github.yaforster.trails.core.test.action.value.RandomValueInstruction;
import io.github.yaforster.trails.core.test.action.value.RelativeDateInstruction;
import io.github.yaforster.trails.core.test.action.value.TestDataValueInstruction;
import io.github.yaforster.trails.core.test.action.value.TimeStampInstruction;
import io.github.yaforster.trails.core.test.action.value.ValueComputationInstruction;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ValueComputationInstructionEntityMapperTest {

    private final ValueComputationInstructionEntityMapper mapper = new ValueComputationInstructionEntityMapper();

    @Test
    @DisplayName("To Entity Fixed Value Instruction Maps To Fixed Value Entity")
    void toEntity_FixedValueInstruction_MapsToFixedValueEntity() {
        FixedValueInstruction instruction = new FixedValueInstruction("fixed");

        ValueComputationInstructionEntity entity = mapper.toEntity(instruction);

        assertInstanceOf(FixedValueEntity.class, entity);
        assertEquals("fixed", ((FixedValueEntity) entity).getValue());
    }

    @Test
    @DisplayName("To Entity Relative Date Instruction Maps To Relative Date Instruction Entity")
    void toEntity_RelativeDateInstruction_MapsToRelativeDateInstructionEntity() {
        RelativeDateInstruction instruction = new RelativeDateInstruction(3, "yyyy-MM-dd");

        ValueComputationInstructionEntity entity = mapper.toEntity(instruction);

        assertInstanceOf(RelativeDateInstructionEntity.class, entity);
        RelativeDateInstructionEntity mapped = (RelativeDateInstructionEntity) entity;
        assertEquals(3, mapped.getOffsetDays());
        assertEquals("yyyy-MM-dd", mapped.getFormatPattern());
    }

    @Test
    @DisplayName("To Entity Random Value Instruction Maps To Random Value Instruction Entity — Instance Of")
    void toEntity_RandomValueInstruction_MapsToRandomValueInstructionEntity_InstanceOf() {
        RandomValueInstruction instruction = new RandomValueInstruction("pre-", "-suf", "abc", 5);

        ValueComputationInstructionEntity entity = mapper.toEntity(instruction);

        assertInstanceOf(RandomValueInstructionEntity.class, entity);
        RandomValueInstructionEntity mapped = (RandomValueInstructionEntity) entity;
    }

    @Test
    @DisplayName("To Entity Random Value Instruction Maps To Random Value Instruction Entity — Prefix")
    void toEntity_RandomValueInstruction_MapsToRandomValueInstructionEntity_Prefix() {
        RandomValueInstruction instruction = new RandomValueInstruction("pre-", "-suf", "abc", 5);

        ValueComputationInstructionEntity entity = mapper.toEntity(instruction);

        RandomValueInstructionEntity mapped = (RandomValueInstructionEntity) entity;
        assertEquals("pre-", mapped.getPrefix());
    }

    @Test
    @DisplayName("To Entity Random Value Instruction Maps To Random Value Instruction Entity — Suffix")
    void toEntity_RandomValueInstruction_MapsToRandomValueInstructionEntity_Suffix() {
        RandomValueInstruction instruction = new RandomValueInstruction("pre-", "-suf", "abc", 5);

        ValueComputationInstructionEntity entity = mapper.toEntity(instruction);

        RandomValueInstructionEntity mapped = (RandomValueInstructionEntity) entity;
        assertEquals("-suf", mapped.getSuffix());
    }

    @Test
    @DisplayName("To Entity Random Value Instruction Maps To Random Value Instruction Entity — Char Pool")
    void toEntity_RandomValueInstruction_MapsToRandomValueInstructionEntity_CharPool() {
        RandomValueInstruction instruction = new RandomValueInstruction("pre-", "-suf", "abc", 5);

        ValueComputationInstructionEntity entity = mapper.toEntity(instruction);

        RandomValueInstructionEntity mapped = (RandomValueInstructionEntity) entity;
        assertEquals("abc", mapped.getCharPool());
    }

    @Test
    @DisplayName("To Entity Random Value Instruction Maps To Random Value Instruction Entity — Random String Length")
    void toEntity_RandomValueInstruction_MapsToRandomValueInstructionEntity_RandomStringLength() {
        RandomValueInstruction instruction = new RandomValueInstruction("pre-", "-suf", "abc", 5);

        ValueComputationInstructionEntity entity = mapper.toEntity(instruction);

        RandomValueInstructionEntity mapped = (RandomValueInstructionEntity) entity;
        assertEquals(5, mapped.getRandomStringLength());
    }

    @Test
    @DisplayName("To Entity Env Instruction Maps To Env Instruction Entity")
    void toEntity_EnvInstruction_MapsToEnvInstructionEntity() {
        EnvInstruction instruction = new EnvInstruction("TOKEN", "fallback");

        ValueComputationInstructionEntity entity = mapper.toEntity(instruction);

        assertInstanceOf(EnvInstructionEntity.class, entity);
        EnvInstructionEntity mapped = (EnvInstructionEntity) entity;
        assertEquals("TOKEN", mapped.getVariableName());
        assertEquals("fallback", mapped.getDefaultValue());
    }

    @Test
    @DisplayName("To Entity Time Stamp Instruction Maps To Time Stamp Instruction Entity")
    void toEntity_TimeStampInstruction_MapsToTimeStampInstructionEntity() {
        TimeStampInstruction instruction = new TimeStampInstruction("HH:mm:ss");

        ValueComputationInstructionEntity entity = mapper.toEntity(instruction);

        assertInstanceOf(TimeStampInstructionEntity.class, entity);
        assertEquals("HH:mm:ss", ((TimeStampInstructionEntity) entity).getFormatPattern());
    }

    @Test
    @DisplayName("To Entity Test Data Value Instruction Maps To Test Data Value Instruction Entity")
    void toEntity_TestDataValueInstruction_MapsToTestDataValueInstructionEntity() {
        TestDataValueInstruction instruction = new TestDataValueInstruction(12L, "email");

        ValueComputationInstructionEntity entity = mapper.toEntity(instruction);

        assertInstanceOf(TestDataValueInstructionEntity.class, entity);
        TestDataValueInstructionEntity mapped = (TestDataValueInstructionEntity) entity;
        assertEquals(12L, mapped.getTestDataId());
        assertEquals("email", mapped.getTestDataKey());
    }

    @Test
    @DisplayName("From Entity Fixed Value Entity Maps To Fixed Value Instruction")
    void fromEntity_FixedValueEntity_MapsToFixedValueInstruction() {
        FixedValueEntity entity = new FixedValueEntity("fixed");

        ValueComputationInstruction instruction = mapper.fromEntity(entity);

        assertInstanceOf(FixedValueInstruction.class, instruction);
        assertEquals("fixed", ((FixedValueInstruction) instruction).value());
    }

    @Test
    @DisplayName("From Entity Relative Date Instruction Entity Maps To Relative Date Instruction")
    void fromEntity_RelativeDateInstructionEntity_MapsToRelativeDateInstruction() {
        RelativeDateInstructionEntity entity = new RelativeDateInstructionEntity(10, "dd.MM.yyyy");

        ValueComputationInstruction instruction = mapper.fromEntity(entity);

        assertInstanceOf(RelativeDateInstruction.class, instruction);
        RelativeDateInstruction mapped = (RelativeDateInstruction) instruction;
        assertEquals(10, mapped.offsetDays());
        assertEquals("dd.MM.yyyy", mapped.formatPattern());
    }

    @Test
    @DisplayName("From Entity Random Value Instruction Entity Maps To Random Value Instruction — Instance Of")
    void fromEntity_RandomValueInstructionEntity_MapsToRandomValueInstruction_InstanceOf() {
        RandomValueInstructionEntity entity = new RandomValueInstructionEntity("pre", 7, "xyz", "suf");

        ValueComputationInstruction instruction = mapper.fromEntity(entity);

        assertInstanceOf(RandomValueInstruction.class, instruction);
        RandomValueInstruction mapped = (RandomValueInstruction) instruction;
    }

    @Test
    @DisplayName("From Entity Random Value Instruction Entity Maps To Random Value Instruction — Equals")
    void fromEntity_RandomValueInstructionEntity_MapsToRandomValueInstruction_Equals() {
        RandomValueInstructionEntity entity = new RandomValueInstructionEntity("pre", 7, "xyz", "suf");

        ValueComputationInstruction instruction = mapper.fromEntity(entity);

        RandomValueInstruction mapped = (RandomValueInstruction) instruction;
        assertEquals("pre", mapped.prefix());
    }

    @Test
    @DisplayName("From Entity Random Value Instruction Entity Maps To Random Value Instruction — Equals3")
    void fromEntity_RandomValueInstructionEntity_MapsToRandomValueInstruction_Equals3() {
        RandomValueInstructionEntity entity = new RandomValueInstructionEntity("pre", 7, "xyz", "suf");

        ValueComputationInstruction instruction = mapper.fromEntity(entity);

        RandomValueInstruction mapped = (RandomValueInstruction) instruction;
        assertEquals("suf", mapped.suffix());
    }

    @Test
    @DisplayName("From Entity Random Value Instruction Entity Maps To Random Value Instruction — Equals4")
    void fromEntity_RandomValueInstructionEntity_MapsToRandomValueInstruction_Equals4() {
        RandomValueInstructionEntity entity = new RandomValueInstructionEntity("pre", 7, "xyz", "suf");

        ValueComputationInstruction instruction = mapper.fromEntity(entity);

        RandomValueInstruction mapped = (RandomValueInstruction) instruction;
        assertEquals("xyz", mapped.charPool());
    }

    @Test
    @DisplayName("From Entity Random Value Instruction Entity Maps To Random Value Instruction — Equals5")
    void fromEntity_RandomValueInstructionEntity_MapsToRandomValueInstruction_Equals5() {
        RandomValueInstructionEntity entity = new RandomValueInstructionEntity("pre", 7, "xyz", "suf");

        ValueComputationInstruction instruction = mapper.fromEntity(entity);

        RandomValueInstruction mapped = (RandomValueInstruction) instruction;
        assertEquals(7, mapped.randomStringLength());
    }

    @Test
    @DisplayName("From Entity Env Instruction Entity Maps To Env Instruction")
    void fromEntity_EnvInstructionEntity_MapsToEnvInstruction() {
        EnvInstructionEntity entity = new EnvInstructionEntity("ENV_NAME", "default");

        ValueComputationInstruction instruction = mapper.fromEntity(entity);

        assertInstanceOf(EnvInstruction.class, instruction);
        EnvInstruction mapped = (EnvInstruction) instruction;
        assertEquals("ENV_NAME", mapped.variableName());
        assertEquals("default", mapped.defaultValue());
    }

    @Test
    @DisplayName("From Entity Time Stamp Instruction Entity Maps To Time Stamp Instruction")
    void fromEntity_TimeStampInstructionEntity_MapsToTimeStampInstruction() {
        TimeStampInstructionEntity entity = new TimeStampInstructionEntity("yyyy/MM/dd HH:mm");

        ValueComputationInstruction instruction = mapper.fromEntity(entity);

        assertInstanceOf(TimeStampInstruction.class, instruction);
        assertEquals("yyyy/MM/dd HH:mm", ((TimeStampInstruction) instruction).formatPattern());
    }

    @Test
    @DisplayName("From Entity Test Data Value Instruction Entity Maps To Test Data Value Instruction")
    void fromEntity_TestDataValueInstructionEntity_MapsToTestDataValueInstruction() {
        TestDataValueInstructionEntity entity = new TestDataValueInstructionEntity(15L, "email");

        ValueComputationInstruction instruction = mapper.fromEntity(entity);

        assertInstanceOf(TestDataValueInstruction.class, instruction);
        TestDataValueInstruction mapped = (TestDataValueInstruction) instruction;
        assertEquals(15L, mapped.testDataId());
        assertEquals("email", mapped.key());
    }

    @Test
    @DisplayName("From Entity Unknown Entity Type Throws Illegal Argument Exception")
    void fromEntity_UnknownEntityType_ThrowsIllegalArgumentException() {
        ValueComputationInstructionEntity unsupportedEntity = new ValueComputationInstructionEntity() {
        };

        assertThrows(IllegalArgumentException.class, () -> mapper.fromEntity(unsupportedEntity));
    }

}

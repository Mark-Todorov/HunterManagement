package at.rupymark.huntermanagement.persistence;

import at.rupymark.huntermanagement.domain.Person;
import at.rupymark.huntermanagement.domain.Skill;
import at.rupymark.huntermanagement.domain.enums.RankEnum;
import at.rupymark.huntermanagement.domain.enums.SkillCategoryEnum;
import at.rupymark.huntermanagement.domain.richtypes.common.Description;
import at.rupymark.huntermanagement.domain.richtypes.common.Name;
import at.rupymark.huntermanagement.domain.richtypes.person.FirstName;
import at.rupymark.huntermanagement.domain.richtypes.person.LastName;
import jakarta.validation.ConstraintViolationException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@DataJpaTest(showSql = false)
class SkillRepositoryTest {

    private @Autowired SkillRepository repository;

    @Test
    void canSaveAndReRead() {
        var skill = Skill.builder()
                .name(new Name("Fireball"))
                .category(SkillCategoryEnum.ATTACK)
                .rank(RankEnum.E)
                .description(new Description("A ball of flaming fire, turns all enemies to ash."))
                .build();

        var saved = repository.saveAndFlush(skill);
        var read = repository.findById(saved.getId());

        assertThat(saved).isSameAs(skill);
        assertThat(saved.getId()).isNotNull();
        assertThat(read).contains(skill);
    }

    @Test
    void can_find_all_by_name_like() {
        var skill = repository.save(Skill.builder()
                .name(new Name("Fireball"))
                .category(SkillCategoryEnum.ATTACK)
                .rank(RankEnum.E)
                .description(new Description("A ball of flaming fire, turns all enemies to ash."))
                .build());

        var readLikes = repository.findAllByNameLike(new Name("Fire%"));

        assertThat(readLikes).containsExactly(skill);
    }

    @Test
    void cannot_save_with_null_name() {
        var skill = Skill.builder()
                .category(SkillCategoryEnum.ATTACK)
                .rank(RankEnum.E)
                .description(new Description("A ball of flaming fire, turns all enemies to ash."))
                .build();

        assertThatThrownBy(() -> repository.saveAndFlush(skill))
                .isInstanceOf(ConstraintViolationException.class);
    }

    @Test
    void cannot_save_with_null_category() {
        var skill = Skill.builder()
                .name(new Name("Fireball"))
                .rank(RankEnum.E)
                .description(new Description("A ball of flaming fire, turns all enemies to ash."))
                .build();

        assertThatThrownBy(() -> repository.saveAndFlush(skill))
                .isInstanceOf(ConstraintViolationException.class);
    }

    @Test
    void cannot_save_with_null_rank() {
        var skill = Skill.builder()
                .name(new Name("Fireball"))
                .category(SkillCategoryEnum.ATTACK)
                .description(new Description("A ball of flaming fire, turns all enemies to ash."))
                .build();

        assertThatThrownBy(() -> repository.saveAndFlush(skill))
            .isInstanceOf(ConstraintViolationException.class);
    }

    @Test
    void can_save_with_null_description() {
        var skill = Skill.builder()
                .name(new Name("Fireball"))
                .category(SkillCategoryEnum.ATTACK)
                .rank(RankEnum.E)
                .build();

        var saved = repository.saveAndFlush(skill);

        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getDescription()).isNull();
    }
}
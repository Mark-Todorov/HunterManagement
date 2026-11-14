package at.rupymark.huntermanagement.persistence;

import at.rupymark.huntermanagement.domain.Monster;
import at.rupymark.huntermanagement.domain.Skill;
import at.rupymark.huntermanagement.domain.enums.RankEnum;
import at.rupymark.huntermanagement.domain.enums.SkillCategoryEnum;
import at.rupymark.huntermanagement.domain.richtypes.common.Description;
import at.rupymark.huntermanagement.domain.richtypes.common.Name;
import jakarta.validation.ConstraintViolationException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@DataJpaTest(showSql = false)
class MonsterRepositoryTest {

    private @Autowired MonsterRepository repository;

    @Test
    void canSaveAndReRead() {
        var monster = Monster.builder()
                .name(new Name("Name 1"))
                .description(new Description("A small goblin"))
                .rank(RankEnum.F)
                .build();

        var saved = repository.saveAndFlush(monster);
        var read = repository.findById(saved.getId());

        assertThat(saved).isSameAs(monster);
        assertThat(saved.getId()).isNotNull();
        assertThat(read).contains(monster);
    }

    @Test
    void can_find_all_by_name_like() {
        var monster = repository.save(Monster.builder()
                .name(new Name("Name 1"))
                .description(new Description("A small goblin"))
                .rank(RankEnum.F)
                .build());

        var readLikes = repository.findAllByNameLike(new Name("Name%"));

        assertThat(readLikes).containsExactly(monster);
    }

    @Test
    void cannot_save_with_null_name() {
        var monster = Monster.builder()
                .description(new Description("A small goblin"))
                .rank(RankEnum.F)
                .build();

        assertThatThrownBy(() -> repository.saveAndFlush(monster))
                .isInstanceOf(ConstraintViolationException.class);
    }

    @Test
    void cannot_save_with_null_rank() {
        var monster = Monster.builder()
                .name(new Name("Name 1"))
                .description(new Description("A small goblin"))
                .build();

        assertThatThrownBy(() -> repository.saveAndFlush(monster))
                .isInstanceOf(ConstraintViolationException.class);
    }

    @Test
    void can_save_with_null_description() {
        var monster = Monster.builder()
                .name(new Name("Name 1"))
                .rank(RankEnum.F)
                .build();

        var saved = repository.saveAndFlush(monster);

        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getDescription()).isNull();
    }
}
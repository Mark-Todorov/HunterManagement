package at.rupymark.huntermanagement.domain;
import at.rupymark.huntermanagement.domain.enums.RankEnum;
import at.rupymark.huntermanagement.domain.enums.SkillCategoryEnum;
import at. rupymark.huntermanagement.domain.richtypes.*;
import at.rupymark.huntermanagement.domain.richtypes.common.Description;
import at.rupymark.huntermanagement.domain.richtypes.common.Name;
import at.rupymark.huntermanagement.persistence.converters.RankEnumConverter;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Setter
@Getter

@Entity
@Table(name = "skills")
public class Skill {

    @Id
    @GeneratedValue
    private Long id;

    @NotNull
    @Column(name = "skill_name", nullable = false, length = Name.MAX_LENGTH)
    private Name name;

    @NotNull
    @Column(name = "skill_category", nullable = false)
    private SkillCategoryEnum category;

    @NotNull
    @Column(name = "skill_rank", nullable = false)
    private RankEnum rank;


    @Column(name = "skill_description", nullable = true, length = Description.MAX_LENGTH)
    private Description description;
}

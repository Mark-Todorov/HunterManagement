package at.rupymark.huntermanagement.domain;

import at.rupymark.huntermanagement.domain.enums.RankEnum;
import at.rupymark.huntermanagement.domain.richtypes.common.Description;
import at.rupymark.huntermanagement.domain.richtypes.common.Name;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Setter
@Getter

@Entity
@Table(name = "monsters")
public class Monster {

    @Id @GeneratedValue
    private Long id;

    @NotNull
    @Column(name = "monster_name", nullable = false, length = Name.MAX_LENGTH)
    private Name name;

    @NotNull
    @Column(name = "monster_description", nullable = false, length = Description.MAX_LENGTH)
    private Description description;

    @NotNull
    @Column(name = "monster_rank", nullable = false)
    private RankEnum rank;

}

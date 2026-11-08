package at.rupymark.huntermanagement.domain;

import at.rupymark.huntermanagement.domain.enums.RankEnum;
import at.rupymark.huntermanagement.domain.richtypes.MonsterDescription;
import at.rupymark.huntermanagement.domain.richtypes.MonsterName;
import at.rupymark.huntermanagement.persistance.converters.MonsterDescriptionConverter;
import at.rupymark.huntermanagement.persistance.converters.MonsterNameConverter;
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
    private Long Id;

    @NotNull
    @Column(name = "monster_name", nullable = false, length = MonsterName.MAX_LENGHT)
    private MonsterName name;

    @NotNull
    @Column(name = "monster_description", nullable = false, length = MonsterDescription.MAX_LENGHT)
    private MonsterDescription description;

    @NotNull
    @Column(name = "monster_rank", nullable = false)
    private RankEnum rank;


}

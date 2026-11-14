package at.rupymark.huntermanagement.persistence;


import at.rupymark.huntermanagement.domain.Person;
import at.rupymark.huntermanagement.domain.Skill;
import at.rupymark.huntermanagement.domain.richtypes.common.Name;
import at.rupymark.huntermanagement.domain.richtypes.person.FirstName;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SkillRepository extends JpaRepository<Skill, Long> {

    List<Skill> findAllByNameLike(Name name);

}


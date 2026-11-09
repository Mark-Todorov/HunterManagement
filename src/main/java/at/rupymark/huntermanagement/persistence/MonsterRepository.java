package at.rupymark.huntermanagement.persistence;

import at.rupymark.huntermanagement.domain.Monster;
import at.rupymark.huntermanagement.domain.richtypes.MonsterName;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MonsterRepository extends JpaRepository<Monster, Long> {

    List<Monster> findAllByNameLike(MonsterName name);
}

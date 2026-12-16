package com.devconnect.DevConnect.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.devconnect.DevConnect.model.Skill;
import java.util.Optional;

public interface SkillRepository extends JpaRepository<Skill, Long> {

    Optional<Skill> findByNameIgnoreCase(String name);
}

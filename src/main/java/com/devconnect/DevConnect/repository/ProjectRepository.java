package com.devconnect.DevConnect.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import com.devconnect.DevConnect.model.Project;

public interface ProjectRepository extends JpaRepository<Project, Long> {

    boolean existsByOwnerDeveloperIdAndTitleIgnoreCase(Long developerId, String title);

    boolean existsByOwnerDeveloperIdAndTitleIgnoreCaseAndProjectIdNot(Long developerId, String title, Long projectId);

    // Projects the developer owns or is a member of
    @Query("SELECT DISTINCT p FROM Project p LEFT JOIN p.members m "
            + "WHERE p.owner.developerId = :developerId OR m.developer.developerId = :developerId")
    List<Project> findByDeveloperId(@Param("developerId") Long developerId);

    // Project has no skills of its own, so match the skills of its owner or members
    @Query("SELECT DISTINCT p FROM Project p JOIN p.owner o LEFT JOIN o.skills os "
            + "LEFT JOIN p.members m LEFT JOIN m.developer d LEFT JOIN d.skills ms "
            + "WHERE LOWER(os.name) = LOWER(:skill) OR LOWER(ms.name) = LOWER(:skill)")
    List<Project> findBySkill(@Param("skill") String skill);
}

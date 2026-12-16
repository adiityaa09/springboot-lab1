package com.devconnect.DevConnect.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import com.devconnect.DevConnect.model.Developer;
import java.util.Optional;

public interface DeveloperRepository extends JpaRepository<Developer, Long> {

    Optional<Developer> findByEmail(String email);

    Optional<Developer> findByPhoneNumber(String phoneNumber);

    Optional<Developer> findByGithubInURL(String githubInURL);

    Optional<Developer> findByLinkedInURL(String linkedInURL);

    @Query("SELECT DISTINCT d FROM Developer d JOIN d.skills s WHERE LOWER(s.name) = LOWER(:skill)")
    List<Developer> findDevelopersBySkill(@Param("skill") String skill);
}

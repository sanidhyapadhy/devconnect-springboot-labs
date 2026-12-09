package com.devconnect.DevConnect.repository;

import com.devconnect.DevConnect.model.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ProjectRepository extends JpaRepository<Project, Long> {

    @Query("SELECT DISTINCT p FROM Project p JOIN p.skills s WHERE LOWER(s) = LOWER(:skill)")
    List<Project> getProjectBySkill(@Param("skill") String skill);

    @Query("SELECT DISTINCT p FROM Project p WHERE p.projectOwnerId = :developerId OR :developerId MEMBER OF p.memberIds")
    List<Project> getProjectsByDeveloperId(@Param("developerId") Long developerId);

    boolean existsByProjectTitleIgnoreCase(String projectTitle);

    boolean existsByProjectTitleIgnoreCaseAndProjectIdNot(String projectTitle, Long projectId);
}

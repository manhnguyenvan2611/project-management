package com.projectManagement.projectManagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.projectManagement.projectManagement.entity.Project;

@Repository
public interface ProjectManagementRepository extends JpaRepository<Project, Integer> {

}

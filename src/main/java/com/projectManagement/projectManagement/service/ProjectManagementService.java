package com.projectManagement.projectManagement.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.projectManagement.projectManagement.entity.Project;
import com.projectManagement.projectManagement.repository.ProjectManagementRepository;

@Service
public class ProjectManagementService {
	@Autowired
	private ProjectManagementRepository pRepo;
	
	public void save(Project project) {
		pRepo.save(project);
	}
	
	public List<Project> getAllProject() {
		return pRepo.findAll();
	}
	
	public void deleteById(int id) {
		pRepo.deleteById(id);
	}
	
	public Project getProjectById(int id) {
		return pRepo.findById(id).get();
	}
}

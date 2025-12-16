package com.projectManagement.projectManagement.controller;

import java.util.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import com.projectManagement.projectManagement.entity.Project;
import com.projectManagement.projectManagement.service.ProjectManagementService;

@Controller
public class ProjectManagementController {
	@Autowired
	private ProjectManagementService pService;
	
	@GetMapping("/")
	public ModelAndView home() {
		List<Project> list = pService.getAllProject();

		return new ModelAndView("index", "project", list);
	}
	
	@GetMapping("/create_project")
	public String createProject() {
		return "create";
	}
	
	@GetMapping("/edit_project")
	public String editProject() {
		return "edit";
	}
	
	@GetMapping("/read_project")
	public String readProject() {
		return "read";
	}
	
	@PostMapping("/save") 
	public String addProject(@ModelAttribute Project project) {
		pService.save(project);

		return "redirect:/";
	}
	
	@RequestMapping(value="/deleteMyProject/{id}", method=RequestMethod.GET)
	public String deleteMyProject(@PathVariable("id") int id) {
		pService.deleteById(id);

		return "redirect:/";
	}
	
	@RequestMapping(value="/editMyProject/{id}", method=RequestMethod.GET)
	public String editMyProject(@PathVariable("id") int id, Model model) {
		Project p = pService.getProjectById(id);
		model.addAttribute("project", p);

		return "edit";
	}
	
	@RequestMapping(value="/readMyProject/{id}", method=RequestMethod.GET)
	public String readMyProject(@PathVariable("id") int id, Model model) {
		Project p = pService.getProjectById(id);
		model.addAttribute("project", p);
		
		return "read";
	}
}

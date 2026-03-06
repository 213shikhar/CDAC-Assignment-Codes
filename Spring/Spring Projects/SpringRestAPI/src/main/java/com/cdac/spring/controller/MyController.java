package com.cdac.spring.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cdac.spring.model.Project;
import com.cdac.spring.service.ProjectService;

@RestController
@RequestMapping("/proj")
public class MyController {
	
	@Autowired
	ProjectService projectservice;
	
	@GetMapping("/")
	public List<Project> getdata() {
		// return "Response of the rest api project";
		return projectservice.getList();
	}
	
	@PostMapping("/")
	public Project insertdata(@RequestBody Project project) {
		// return "Response of the rest api project";
		return projectservice.saveProject(project);
	}
	
	@PutMapping("/")
	public Project updatedata(@RequestBody Project project) {
		return projectservice.UpdateProject(project);
	}

	@DeleteMapping("/{id}")
	public String deletedata(@PathVariable("id")int id) {
		projectservice.delProject(id);
		return "Successfully deleted";
	}
	
	@GetMapping("/data")
	public String data() {
		return "This is a project api";
	}
}

package com.cdac.spring.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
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
public class ProjectController {
	
	@Autowired
	ProjectService projectService;
	
	@GetMapping("/")
		public ResponseEntity<List<Project>> getdata()
	{
		//return "This is response of rest api Project";
		return ResponseEntity.ok(projectService.getList());
	}
	
	
	@PostMapping("/")
	public ResponseEntity<Project> insertdata(@RequestBody Project project)
{
	//return "This is response of rest api Project";
	return ResponseEntity.ok(projectService.saveProject(project));
}

	@PutMapping("/")
	public Project updatedata(@RequestBody Project project)
{
	//return "This is response of rest api Project";
	return projectService.updateProject(project);
}
	
	@DeleteMapping("/{id}")
	public String remove(@PathVariable("id")int id)
	{
		projectService.delProject(id);
		return "project successfully deleted";
	}
	
	@GetMapping("/data")
	public String data()
	{
		return "this is project api available for admin";
	}
}

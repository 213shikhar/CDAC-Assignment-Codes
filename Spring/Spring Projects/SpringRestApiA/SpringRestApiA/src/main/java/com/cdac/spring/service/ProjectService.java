package com.cdac.spring.service;

import java.util.List;

import com.cdac.spring.model.Project;



public interface ProjectService {
	
	public List<Project> getList();
	public Project saveProject(Project project);
	public Project findProjectById(int id);
	public Project updateProject(Project project);
	public void delProject(int id);
}

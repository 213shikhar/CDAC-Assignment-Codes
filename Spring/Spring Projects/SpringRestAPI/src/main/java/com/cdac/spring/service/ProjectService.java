package com.cdac.spring.service;

import java.util.List;

import com.cdac.spring.model.Project;

public interface ProjectService {
	public List<Project> getList();
	public Project saveProject(Project project);
	public Project findProjectBy(int id);
	public Project UpdateProject(Project project);
	public void delProject(int id);
}

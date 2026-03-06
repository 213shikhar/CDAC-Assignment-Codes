package com.cdac.spring.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cdac.spring.dao.ProjectRepository;
import com.cdac.spring.model.Project;

@Service
public class ProjectServiceImplement implements ProjectService{

	@Autowired
	ProjectRepository projectrepository;

	@Override
	public List<Project> getList() {
		return projectrepository.findAll();
	}

	@Override
	public Project saveProject(Project project) {
		return projectrepository.save(project);
	}

	@Override
	public Project findProjectBy(int id) {
		return projectrepository.findById(id).get();
	}

	@Override
	public Project UpdateProject(Project project) {
		Project dbproject = projectrepository.findById(project.getId()).get();
		dbproject.setDepartment(null);
		dbproject.setName(project.getName());
		dbproject.setTechnology(project.getTechnology());
		dbproject.setManager(project.getManager());
		return projectrepository.save(dbproject);
	}

	@Override
	public void delProject(int id) {}
}

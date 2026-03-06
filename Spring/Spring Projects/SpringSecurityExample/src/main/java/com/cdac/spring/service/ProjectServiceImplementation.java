package com.cdac.spring.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cdac.spring.dao.ProjectRepository;
import com.cdac.spring.model.Project;

@Service
public class ProjectServiceImplementation implements ProjectService{
	@Autowired
	ProjectRepository projectRepository;
	@Override
	public List<Project> getList() {
		// TODO Auto-generated method stub
		return projectRepository.findAll();
	}

	@Override
	public Project saveProject(Project project) {
		// TODO Auto-generated method stub
		return projectRepository.save(project);
	}

	@Override
	public Project findProjectById(int id) {
		// TODO Auto-generated method stub
		return projectRepository.findById(id).get();
	}

	@Override
	public Project updateProject(Project project) {
		Project dbproject=projectRepository.findById(project.getId()).get();
		dbproject.setDepartment(project.getDepartment());
		dbproject.setName(project.getName());
		dbproject.setTechnology(project.getTechnology());
		dbproject.setManager(project.getManager());
		return projectRepository.save(dbproject);
	}

	@Override
	public void delProject(int id) {
		projectRepository.deleteById(id);
		
	}

}

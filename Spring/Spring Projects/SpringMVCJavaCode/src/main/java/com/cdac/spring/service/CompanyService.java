package com.cdac.spring.service;

import java.util.List;

import com.cdac.spring.model.Company;

public interface CompanyService {
	
	public Company save(Company company);
	public Company getcompany(Company company);
	
	public List<Company> getAll();
	
	public Company update(Company company);
	public void delete(Company company);
}

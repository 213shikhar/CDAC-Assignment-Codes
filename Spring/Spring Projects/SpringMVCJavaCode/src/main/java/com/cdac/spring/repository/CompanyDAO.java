package com.cdac.spring.repository;
import java.util.List;
import com.cdac.spring.model.Company;

public interface CompanyDAO {

	public Company save(Company company);
	public Company getcompany(Company company);
	
	public List<Company> getAll();
	
	public Company update(Company company);
	public void delete(Company company);
}

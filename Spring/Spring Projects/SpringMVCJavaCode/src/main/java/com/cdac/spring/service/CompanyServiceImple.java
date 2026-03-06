package com.cdac.spring.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.cdac.spring.model.Company;
import com.cdac.spring.repository.CompanyDAO;

@Service
public class CompanyServiceImple implements CompanyService{
	
	@Autowired
	CompanyDAO companyDAO;

	@Override
	public Company save(Company company) {
		
		return companyDAO.save(company);
	}

	@Override
	public Company getcompany(Company company) {
		// TODO Auto-generated method stub
		return companyDAO.getcompany(company);
	}

	@Override
	public List<Company> getAll() {
		// TODO Auto-generated method stub
		return companyDAO.getAll();
	}

	@Override
	public Company update(Company company) {
		// TODO Auto-generated method stub
		return companyDAO.update(company);
	}

	@Override
	public void delete(Company company) {
		// TODO Auto-generated method stub
		companyDAO.delete(company);
		
	}

}

package com.cdac.spring.repository;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Repository;
import com.cdac.spring.model.Company;

@Repository
public class CompanyDAOImple  implements CompanyDAO
{
	ArrayList<Company> list;

	public CompanyDAOImple() {
		list=new ArrayList<Company>();
	}
	@Override
	public Company save(Company company) {
		
		list.add(company);
		return company;
	}

	@Override
	public Company getcompany(Company company) {
		
		
		return list.getLast();
	}

	@Override
	public List<Company> getAll() {
		// TODO Auto-generated method stub
		System.out.println(list);
		return list;
	}

	@Override
	public Company update(Company company) {
		// TODO Auto-generated method stub
		
		return null;
	}

	@Override
	public void delete(Company company) {
		// TODO Auto-generated method stub
		list.remove(company);
	}

}

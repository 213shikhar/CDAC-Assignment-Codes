package com.cdac.spring.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.view.InternalResourceViewResolver;

import com.cdac.spring.model.Company;
import com.cdac.spring.service.CompanyService;

import jakarta.servlet.http.HttpServletRequest;

@Controller
public class Mycontroller {
	
	@Autowired
	CompanyService companyService;
	
	@RequestMapping("/home")
	public String first(Model m)
	{
		m.addAttribute("name", "CdacNoida");
		Company c=new Company("BMW",1229374475,"gs1232","Noida");
		m.addAttribute("comp", c);
		return "hello";
	}
	
	@RequestMapping("/welcome")
	public String welcome(ModelMap m)
	{
		m.addAttribute("name", "CdacNoida");
		Company c=new Company("BMW",1229374475,"gs1232","Noida");
		m.addAttribute("comp", c);
		return "welcome";
	}
	
	@RequestMapping("/wel")
	public ModelAndView welcome1()
	{
		ModelAndView m=new ModelAndView();
		m.setViewName("welcome");
		
		m.addObject("name", "CdacNoida");
		Company c=new Company("BMW",1229374475,"gs1232","Noida");
		m.addObject("comp", c);
		return m;
	}
	
	@RequestMapping("/register")
	public String getform()
	{
		return "regForm";
	}
	
	//@RequestMapping(name="/process	" ,method = RequestMethod.POST)
	@PostMapping("/process")
	public String getformdata(HttpServletRequest request,Model m)
			
	{
		String title=request.getParameter("title");
		long l=Long.parseLong(request.getParameter("turnover"));
		String gst=request.getParameter("gstinno");
		String address=request.getParameter("address");
		Company c=new Company(title,l,gst,address);
		m.addAttribute("comp", c);
		return "success";
	}
	
	@PostMapping("/process1")
	public String getformdata1(
			@RequestParam("title") String title,
			@RequestParam("turnover") Long turnover,
			@RequestParam("gstinno") String gstinno,
			@RequestParam("address") String address,
			Model m)
			
	{
		
		Company c=new Company(title,turnover,gstinno,address);
		m.addAttribute("comp", c);
		return "success";
	}
	
	@PostMapping("/process2")
	public ModelAndView getregister(@ModelAttribute Company company)
	{
		Company com=companyService.save(company);
		return new ModelAndView("success","comp",com);
	}
	
	@RequestMapping("/companies")
	public ModelAndView getlist()
	{
		List<Company> list=companyService.getAll();
		System.out.println(list);
		return new ModelAndView("companydetails","companies",list);
	}
}

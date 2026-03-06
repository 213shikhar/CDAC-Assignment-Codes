package com.cdac.spring.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.cdac.spring.model.Student;

import jakarta.servlet.http.HttpServletRequest;

@Controller
public class HomeConttroler {
	
	@RequestMapping("/about")
	public String getabout(Model m)
	{
		
		m.addAttribute("data", "Cdac Noida");
		return "about";
	}

	@RequestMapping("/next")
	public String getabout(ModelMap m)
	{
		
		m.addAttribute("data", "Cdac Noida");
		return "about";
	}
	
	@RequestMapping("/sturegister")
	public String getform()
	{
			
		return "stuform";
	}
	
	//@RequestMapping(name="/handler1",method = RequestMethod.POST)
	@PostMapping("/handler1")
		public String processform(HttpServletRequest request, Model m)
	{
		String name=request.getParameter("name");
		int rollno=Integer.parseInt(request.getParameter("rollno"));
		String course=request.getParameter("course");
		double marks=Double.parseDouble(request.getParameter("marks"));
		
		Student stu=new Student(rollno, name, course, marks);
		m.addAttribute("student", stu);
		return "stuDetails";
	}
	
	@PostMapping("/handler2")
	public String processform1(Model m,
			@RequestParam("name")String name,
			@RequestParam("rollno")int rollno,
			@RequestParam("course")String course,
			@RequestParam("marks")double marks)
{
	
	
	Student stu=new Student(rollno, name, course, marks);
	m.addAttribute("student", stu);
	return "stuDetails";
}
	
	@PostMapping("/handler3")
	public ModelAndView processform2(@ModelAttribute Student student)
{
	
	return new ModelAndView("stuDetails","student",student);
}
}

package com.cdac.spring.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import com.cdac.spring.model.Item;
import com.cdac.spring.service.ItemService;

import jakarta.validation.Valid;

@Controller
public class ItemController {
	
	@Autowired
	ItemService itemservice;
	
	@RequestMapping("/home")
	public String getHome() {
		return "index";
	}
	
	// from here
	@GetMapping("/addform")
	public String getform(Model m) {
		m.addAttribute("item", new Item());
		return "additem";
	}
	
	@PostMapping("/orders")
	public String saveitem(@Valid @ModelAttribute("item")Item item, BindingResult result) {
		
		if(result.hasErrors()) {return "additem";}
		
		itemservice.saveItem(item);
		return "index";
	}
	
	@GetMapping("/list")
	public ModelAndView getform() {
		return new ModelAndView("bill", "items", itemservice.getItem());
	}
	
	@GetMapping("/delitem/{id}")
	public String itemdelete(@PathVariable("id") int id) {
		itemservice.deleteItem(id);
		return "redirect:/list";
	}
	
	@GetMapping("/searchitem/{id}")
	public String edititem(@PathVariable("id") int id, Model m) {
		Item item = itemservice.findItemById(id);
		m.addAttribute("item", item);
		return "edititem";
	}
	
	// create the edit item form
	@PostMapping("/updateitem")
		public String updateItem(@ModelAttribute("item")Item item) {
			itemservice.updateItem(item);
			return "redirect:/list";
		}
	}

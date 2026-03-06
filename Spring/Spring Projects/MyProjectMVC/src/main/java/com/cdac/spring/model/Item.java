package com.cdac.spring.model;

import org.springframework.stereotype.Component;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;

@Entity
@Component
public class Item {
	@Id
//	@NotEmpty(message = "required field")
	private int id;
	@Size(min=3, max=20, message="minimum 3 characters and maximum 20 characters required")
	private String name;
	@NotBlank(message="should not be blank")
	private String category;
	@Max(value=10000, message="Can not buy more 10000 rs")
	private double rate;
	@Min(value=2, message = "Minimum 2 items required")
	private int quantity;
	
	public Item(int id, String name, String category, double rate, int quantity) {
		super();
		this.id = id;
		this.name = name;
		this.category = category;
		this.rate = rate;
		this.quantity = quantity;
	}
	
	public Item() {
		super();
	}
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public double getRate() {
		return rate;
	}
	public void setRate(double rate) {
		this.rate = rate;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	@Override
	public String toString() {
		return "Item [id=" + id + ", name=" + name + ", category=" + category + ", rate=" + rate + ", quantity="
				+ quantity + "]";
	}
	
}

package com.cdac.spring.service;

import java.util.ArrayList;
import java.util.List;

import com.cdac.spring.model.Item;

// CRUD Functions
public interface ItemService {
	public List<Item> getItem();
	public Item saveItem(Item item);
	public Item findItemById(int id);
	public Item updateItem(Item item);
	public void deleteItem(int id);
}

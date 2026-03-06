package com.cdac.spring.service;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.cdac.spring.dao.ItemRepository;
import com.cdac.spring.model.Item;

@Service
public class ItemServiceImplement implements ItemService{
	
	@Autowired
	ItemRepository itemRepository;

	@Override
	public List<Item> getItem() {
		return itemRepository.findAll();
	}

	@Override
	public Item saveItem(Item item) {
		return itemRepository.save(item);
	}

	@Override
	public Item findItemById(int id) {
		Optional<Item> opt = itemRepository.findById(id);
		return opt.get();
	}

	@Override
	public Item updateItem(Item item) {
		Optional<Item> opt = itemRepository.findById(item.getId());
		Item fetchedItem = opt.get();
		fetchedItem.setName(item.getName());
		fetchedItem.setCategory(item.getCategory());
		fetchedItem.setRate(item.getRate());
		fetchedItem.setQuantity(item.getQuantity());
		
		return itemRepository.save(fetchedItem);
	}

	@Override
	public void deleteItem(int id) {
		itemRepository.deleteById(id);
	}
}
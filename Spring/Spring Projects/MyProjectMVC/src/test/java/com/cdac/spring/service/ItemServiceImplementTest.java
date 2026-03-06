package com.cdac.spring.service;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import com.cdac.spring.dao.ItemRepository;
import com.cdac.spring.model.Item;

@ExtendWith(MockitoExtension.class)
public class ItemServiceImplementTest {
	@Mock
	ItemRepository itemrepository;
	
	@Test
	public void testingItemRepo() {
		Item i = new Item();
		i.setCategory("Electronics");
		i.setId(101);
		i.setName("Mobile");
		i.setRate(12000.00);
		i.setQuantity(10);
		
		// creating stub
		Mockito.when(itemrepository.save(i)).thenReturn(i);
		
		// invoke mocked method -> save()
		Item i2 = itemrepository.save(i);
		
		// compare i, i2
		assertEquals(i, i2);
		
	}
}

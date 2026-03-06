package com.cdac.spring.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cdac.spring.model.Item;

@Repository
public interface ItemRepository extends JpaRepository<Item, Integer>{

}

package com.govind.lostfoundportal.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.govind.lostfoundportal.entity.Item;

public interface ItemRepository extends JpaRepository<Item, Long> {

    List<Item> findByCategory(String category);

    List<Item> findByStatus(String status);

    List<Item> findByLocation(String location);
    List<Item> findByUserId(Long userId);

}
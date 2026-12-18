package com.dot.dao;

import com.dot.model.Item;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ItemRepository extends JpaRepository<Item, Long> {
    List<Item> findByItemNameStartingWith(String itemName);

    List<Item> findByItemNameContaining(String name);

    List<Item> findByRatingGreaterThan(double rating);

    List<Item> findByPriceBetween(double minPrice, double maxPrice);
}

package com.dot.controller;

import com.dot.dto.AddItemRequestDTO;
import com.dot.dto.ItemResponseDTO;
import com.dot.dto.UpdateItemRequestDTO;
import com.dot.service.ItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/items")
public class ItemController {

    @Autowired
    ItemService itemService;

    @PostMapping("/add")
    public ItemResponseDTO addItem(@RequestBody AddItemRequestDTO addItemRequestDTO){

        return itemService.saveItem(addItemRequestDTO);
    }

    @GetMapping("/{id}")
    public ItemResponseDTO getItemById(@PathVariable Long id){

        return itemService.getItemById(id);
    }
    @GetMapping
    public List<ItemResponseDTO> getAll(){
       return itemService.getAllItems();
    }

    @PutMapping("/update/{id}")
    public ItemResponseDTO updateItem(@PathVariable Long id, @RequestBody UpdateItemRequestDTO updateItemRequestDTO){
        return itemService.updateItem(id, updateItemRequestDTO);
    }
    @DeleteMapping("/delete/{id}")
    public void deleteItemById(@PathVariable Long id){
        itemService.deleteItemById(id);
    }

    @GetMapping("/search/{itemName}")
    public List<ItemResponseDTO> getItemByGivenName(@PathVariable String itemName){
        return itemService.getItemByGivenName(itemName);
    }
    @GetMapping("/similar/{name}")
    public List<ItemResponseDTO> getItemBySimilarName(@PathVariable String name){
        return itemService.getItemBySimilarName(name);
    }
    @GetMapping("/rating/{rating}")
    public List<ItemResponseDTO> getItemByRating(@PathVariable double rating){
        return itemService.getItemByRating(rating);
    }
    @GetMapping("/price/{minPrice}/{maxPrice}")
    public List<ItemResponseDTO> getItemByPrice(@PathVariable double minPrice, @PathVariable double maxPrice){
        return itemService.getItemByPrice(minPrice, maxPrice);
    }
}

package com.dot.service;

import com.dot.dto.AddItemRequestDTO;
import com.dot.dto.ItemResponseDTO;
import com.dot.dto.UpdateItemRequestDTO;

import java.util.List;

public interface ItemService {

    public ItemResponseDTO saveItem(AddItemRequestDTO addItemRequestDTO);

    public ItemResponseDTO getItemById(Long id);

    public List<ItemResponseDTO> getAllItems();

    public ItemResponseDTO updateItem(Long id, UpdateItemRequestDTO updateItemRequestDTO);

    public void deleteItemById(Long id);

    public List<ItemResponseDTO> getItemByGivenName(String itemName);

    public List<ItemResponseDTO> getItemBySimilarName(String name);

    public List<ItemResponseDTO> getItemByRating(double rating);

    public List<ItemResponseDTO> getItemByPrice(double minPrice, double maxPrice);
}

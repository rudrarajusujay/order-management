package com.dot.service.impl;

import com.dot.dao.ItemRepository;
import com.dot.dto.AddItemRequestDTO;
import com.dot.dto.ItemResponseDTO;
import com.dot.dto.UpdateItemRequestDTO;
import com.dot.model.Item;
import com.dot.service.ItemService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ItemServiceImpl implements ItemService {

    @Autowired
    ItemRepository itemRepository;

    @Override
    public ItemResponseDTO saveItem(AddItemRequestDTO addItemRequestDTO) {
        Item item = new Item();
        item.setItemName(addItemRequestDTO.getItemName());
        item.setCategory(addItemRequestDTO.getCategory());
        item.setBrand(addItemRequestDTO.getBrand());
        item.setDiscount(addItemRequestDTO.getDiscount());
        item.setQuantity(addItemRequestDTO.getQuantity());
        item.setPrice(addItemRequestDTO.getPrice());

        Item saveItem = itemRepository.save(item);

        ItemResponseDTO itemResponseDTO = new ItemResponseDTO();

        itemResponseDTO.setItemId(saveItem.getItemId());
        itemResponseDTO.setItemName(saveItem.getItemName());
        itemResponseDTO.setCategory(saveItem.getCategory());
        itemResponseDTO.setPrice(saveItem.getPrice());
        itemResponseDTO.setBrand(saveItem.getBrand());
        itemResponseDTO.setQuantity(saveItem.getQuantity());
        itemResponseDTO.setDiscount(saveItem.getDiscount());
        itemResponseDTO.setRating(saveItem.getRating());

        return itemResponseDTO;
    }

    @Override
    public ItemResponseDTO getItemById(Long id) {
        Item item = itemRepository.findById(id).get();
        ItemResponseDTO itemResponseDTO = new ItemResponseDTO();
        BeanUtils.copyProperties(item, itemResponseDTO);
        return itemResponseDTO;
    }

    @Override
    public List<ItemResponseDTO> getAllItems() {

        List<Item> list = itemRepository.findAll();

        List<ItemResponseDTO> items = new ArrayList<ItemResponseDTO>();

        for(Item item : list){
            ItemResponseDTO itemResponseDTO = new ItemResponseDTO();
            BeanUtils.copyProperties(item, itemResponseDTO);
            items.add(itemResponseDTO);
        }
        return items;
    }

    @Override
    public ItemResponseDTO updateItem(Long id, UpdateItemRequestDTO updateItemRequestDTO) {

        Item item = itemRepository.findById(id).get();

        BeanUtils.copyProperties(updateItemRequestDTO, item);

        Item saveItem = itemRepository.save(item);

        ItemResponseDTO itemResponseDTO = new ItemResponseDTO();

        BeanUtils.copyProperties(saveItem, itemResponseDTO);
        return itemResponseDTO;
    }

    @Override
    public void deleteItemById(Long id) {
        itemRepository.deleteById(id);
    }

    @Override
    public List<ItemResponseDTO> getItemByGivenName(String itemName) {
        List<Item> itemList = itemRepository.findByItemNameStartingWith(itemName);

        List<ItemResponseDTO> items = new ArrayList<ItemResponseDTO>();

        for(Item item : itemList){
            ItemResponseDTO itemResponseDTO = new ItemResponseDTO();
            BeanUtils.copyProperties(item, itemResponseDTO);
            items.add(itemResponseDTO);
        }
        return items;
    }

    @Override
    public List<ItemResponseDTO> getItemBySimilarName(String name) {

        List<Item> list = itemRepository.findByItemNameContaining(name);

        List<ItemResponseDTO> items = new ArrayList<ItemResponseDTO>();

        for(Item item : list){
            ItemResponseDTO itemResponseDTO = new ItemResponseDTO();

            BeanUtils.copyProperties(item, itemResponseDTO);
            items.add(itemResponseDTO);
        }
        return items;

    }

    @Override
    public List<ItemResponseDTO> getItemByRating(double rating) {
        List<Item> list = itemRepository.findByRatingGreaterThan(rating);

        List<ItemResponseDTO> items = new ArrayList<ItemResponseDTO>();

        for(Item item : list){
            ItemResponseDTO itemResponseDTO = new ItemResponseDTO();
            BeanUtils.copyProperties(item, itemResponseDTO);
            items.add(itemResponseDTO);
        }
        return items;
    }

    @Override
    public List<ItemResponseDTO> getItemByPrice(double minPrice, double maxPrice) {
        List<Item> list = itemRepository.findByPriceBetween(minPrice, maxPrice);

        List<ItemResponseDTO> items = new ArrayList<>();

        for(Item item : list){
            ItemResponseDTO itemResponseDTO = new ItemResponseDTO();

            BeanUtils.copyProperties(item, itemResponseDTO);

            items.add(itemResponseDTO);
        }
        return items;
    }
}

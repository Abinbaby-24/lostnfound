package com.lost.demo.service;

import com.lost.demo.model.Item;
import com.lost.demo.repository.ItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ItemService {
    
    @Autowired
    private ItemRepository itemRepository;
    
    // Get all items
    public List<Item> getAllItems() {
        return itemRepository.findAll();
    }
    
    // Get item by ID
    public Optional<Item> getItemById(Long id) {
        return itemRepository.findById(id);
    }
    
    // Save new item
    public Item saveItem(Item item) {
        return itemRepository.save(item);
    }
    
    // Update existing item
    public Item updateItem(Long id, Item itemDetails) {
        Optional<Item> optionalItem = itemRepository.findById(id);
        if (optionalItem.isPresent()) {
            Item item = optionalItem.get();
            item.setName(itemDetails.getName());
            item.setDescription(itemDetails.getDescription());
            item.setContact(itemDetails.getContact());
            item.setLocation(itemDetails.getLocation());
            item.setStatus(itemDetails.getStatus());
            return itemRepository.save(item);
        }
        return null;
    }
    
    // Delete item
    public boolean deleteItem(Long id) {
        if (itemRepository.existsById(id)) {
            itemRepository.deleteById(id);
            return true;
        }
        return false;
    }
    
    // Get items by status
    public List<Item> getItemsByStatus(String status) {
        return itemRepository.findByStatus(status);
    }
    
    // Search items
    public List<Item> searchItems(String keyword) {
        return itemRepository.searchItems(keyword);
    }
    
    // Get matching items for a found item
    public List<Item> getMatchingLostItems(Item foundItem) {
        String description = foundItem.getDescription();
        if (description != null && description.length() > 3) {
            // Extract key keywords from description for better matching
            String[] words = description.split("\\s+");
            if (words.length > 0) {
                String searchKeyword = words[0]; // Use first word for simple matching
                return itemRepository.findMatchingLostItems("%" + searchKeyword + "%");
            }
        }
        return List.of();
    }
    
    // Mark item as claimed
    public boolean claimItem(Long id) {
        Optional<Item> optionalItem = itemRepository.findById(id);
        if (optionalItem.isPresent()) {
            Item item = optionalItem.get();
            item.setStatus("CLAIMED");
            itemRepository.save(item);
            return true;
        }
        return false;
    }
}
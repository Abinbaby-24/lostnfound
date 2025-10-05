package com.lost.demo.controller;

import com.lost.demo.model.Item;
import com.lost.demo.service.ItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/items")
public class ItemController {
    
    @Autowired
    private ItemService itemService;
    
    // Home page - show all items
    @GetMapping
    public String getAllItems(Model model) {
        List<Item> items = itemService.getAllItems();
        model.addAttribute("items", items);
        model.addAttribute("item", new Item()); // For form
        return "index";
    }
    
    // Show form for reporting lost item
    @GetMapping("/report-lost")
    public String showReportLostForm(Model model) {
        model.addAttribute("item", new Item());
        model.addAttribute("type", "lost");
        return "report-form";
    }
    
    // Show form for reporting found item
    @GetMapping("/report-found")
    public String showReportFoundForm(Model model) {
        model.addAttribute("item", new Item());
        model.addAttribute("type", "found");
        return "report-form";
    }
    
    // Handle form submission
    @PostMapping("/report")
    public String reportItem(@ModelAttribute Item item, 
                           @RequestParam String type) {
        item.setStatus(type.toUpperCase());
        itemService.saveItem(item);
        return "redirect:/items";
    }
    
    // Search items
    @GetMapping("/search")
    public String searchItems(@RequestParam String keyword, Model model) {
        List<Item> items = itemService.searchItems(keyword);
        model.addAttribute("items", items);
        model.addAttribute("searchKeyword", keyword);
        model.addAttribute("item", new Item());
        return "index";
    }
    
    // Show items by status
    @GetMapping("/status/{status}")
    public String getItemsByStatus(@PathVariable String status, Model model) {
        List<Item> items = itemService.getItemsByStatus(status.toUpperCase());
        model.addAttribute("items", items);
        model.addAttribute("statusFilter", status);
        model.addAttribute("item", new Item());
        return "index";
    }
    
    // Claim an item
    @PostMapping("/claim/{id}")
    public String claimItem(@PathVariable Long id) {
        itemService.claimItem(id);
        return "redirect:/items";
    }
    
    // Show matching items for a found item
    @GetMapping("/matches/{id}")
    public String showMatches(@PathVariable Long id, Model model) {
        Optional<Item> item = itemService.getItemById(id);
        if (item.isPresent() && "FOUND".equals(item.get().getStatus())) {
            List<Item> matches = itemService.getMatchingLostItems(item.get());
            model.addAttribute("foundItem", item.get());
            model.addAttribute("matches", matches);
            return "matches";
        }
        return "redirect:/items";
    }
    
    // Delete an item
    @PostMapping("/delete/{id}")
    public String deleteItem(@PathVariable Long id) {
        itemService.deleteItem(id);
        return "redirect:/items";
    }
    
    // REST API endpoints (optional)
    @GetMapping("/api")
    @ResponseBody
    public List<Item> getAllItemsApi() {
        return itemService.getAllItems();
    }
    
    @GetMapping("/api/{id}")
    @ResponseBody
    public Optional<Item> getItemByIdApi(@PathVariable Long id) {
        return itemService.getItemById(id);
    }
}
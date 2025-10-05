package com.lost.demo.repository;

import com.lost.demo.model.Item;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ItemRepository extends JpaRepository<Item, Long> {
    
    // Find items by status (LOST or FOUND)
    List<Item> findByStatus(String status);
    
    // Find items by location
    List<Item> findByLocationContainingIgnoreCase(String location);
    
    // Find items by name containing keyword
    List<Item> findByNameContainingIgnoreCase(String name);
    
    // Search items by multiple criteria
    @Query("SELECT i FROM Item i WHERE " +
           "LOWER(i.name) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(i.description) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(i.location) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Item> searchItems(@Param("keyword") String keyword);
    
    // Find lost items that match found items by description
    @Query("SELECT i FROM Item i WHERE i.status = 'LOST' AND " +
           "LOWER(i.description) LIKE LOWER(CONCAT('%', :descriptionKeyword, '%'))")
    List<Item> findMatchingLostItems(@Param("descriptionKeyword") String descriptionKeyword);
}
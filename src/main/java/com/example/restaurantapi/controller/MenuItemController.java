package com.example.restaurantapi.controller;

import com.example.restaurantapi.entity.MenuItem;
import com.example.restaurantapi.repository.MenuItemRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/menu")
public class MenuItemController {

    private final MenuItemRepository repository;

    public MenuItemController(MenuItemRepository repository) {
        this.repository = repository;
    }

    // GET http://localhost:8080/menu
    @GetMapping
    public List<MenuItem> getAllMenuItems() {
        return repository.findAll();
    }

    // POST http://localhost:8080/menu
    @PostMapping
    public MenuItem addMenuItem(@RequestBody MenuItem item) {
        return repository.save(item);
    }

    // DELETE http://localhost:8080/menu/{id}
    @DeleteMapping("/{id}")
    public void deleteMenuItem(@PathVariable int id) {
        repository.deleteById(id);
    }
}

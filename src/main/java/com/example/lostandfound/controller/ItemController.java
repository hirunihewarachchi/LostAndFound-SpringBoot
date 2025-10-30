package com.example.lostandfound.controller;

import com.example.lostandfound.model.Item;
import com.example.lostandfound.model.ItemStatus;
import com.example.lostandfound.repository.ItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/items")
public class ItemController {
    @Autowired
    private ItemRepository itemRepository;

    @GetMapping
    public List<Item> all() { return itemRepository.findAll(); }

    @GetMapping("/status/{status}")
    public List<Item> byStatus(@PathVariable ItemStatus status) { return itemRepository.findByStatus(status); }

    @PostMapping
    public Item create(@RequestBody Item item) { if (item.getStatus() == null) item.setStatus(ItemStatus.FOUND); return itemRepository.save(item); }

    @GetMapping("/{id}")
    public Item getOne(@PathVariable Long id) { return itemRepository.findById(id).orElseThrow(() -> new RuntimeException("Not found")); }

    @PutMapping("/{id}/claim")
    public Item claim(@PathVariable Long id) { Item it = itemRepository.findById(id).orElseThrow(() -> new RuntimeException("Not found")); it.setStatus(ItemStatus.CLAIMED); return itemRepository.save(it); }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { itemRepository.deleteById(id); }
}

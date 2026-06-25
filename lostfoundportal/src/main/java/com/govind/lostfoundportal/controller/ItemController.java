package com.govind.lostfoundportal.controller;

import com.govind.lostfoundportal.entity.Item;
import com.govind.lostfoundportal.service.ItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;
import java.util.List;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
@RestController
@RequestMapping("/api/items")
public class ItemController {

    @Autowired
    private ItemService itemService;

    
    @PostMapping("/add/{userId}")
    public Item addItem(@PathVariable Long userId,
                    @RequestBody Item item) {

    return itemService.addItem(userId, item);
}

    @GetMapping
    public List<Item> getAllItems() {
        return itemService.getAllItems();
    }

    
    @GetMapping("/{id}")
    public Item getItemById(@PathVariable Long id) {
        return itemService.getItemById(id);
    }
    @GetMapping("/user/{userId}")
    public List<Item> getItemsByUser(@PathVariable Long userId) {
        return itemService.getItemsByUser(userId);
    }
    
    @PutMapping("/update/{id}")
    public Item updateItem(@PathVariable Long id,
                       @RequestBody Item item) {
        return itemService.updateItem(id, item);

}
    @PostMapping("/upload")
    public String uploadImage(@RequestParam("file") MultipartFile file)
        throws IOException {

        return itemService.uploadImage(file);
}
    @DeleteMapping("/delete/{id}")
    public String deleteItem(@PathVariable Long id) {
    return itemService.deleteItem(id);
}
    @GetMapping("/search/category/{category}")
    public List<Item> getItemsByCategory(@PathVariable String category) {
    return itemService.getItemsByCategory(category);
}
    @GetMapping("/search/status/{status}")
    public List<Item> getItemsByStatus(@PathVariable String status) {
    return itemService.getItemsByStatus(status);
}
    @GetMapping("/search/location/{location}")
    public List<Item> getItemsByLocation(@PathVariable String location) {
    return itemService.getItemsByLocation(location);
}
    @GetMapping("/all")
    public Page<Item> getAllItems(
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "5") int size,
        @RequestParam(defaultValue = "id") String sortBy) {

    return itemService.getAllItems(page, size, sortBy);
}
}

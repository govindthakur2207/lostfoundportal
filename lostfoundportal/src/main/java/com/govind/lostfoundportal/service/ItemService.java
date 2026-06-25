package com.govind.lostfoundportal.service;
import com.govind.lostfoundportal.entity.User;
import com.govind.lostfoundportal.repository.UserRepository;
import com.govind.lostfoundportal.entity.Item;
import com.govind.lostfoundportal.exception.ResourceNotFoundException;
import com.govind.lostfoundportal.repository.ItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
@Service
public class ItemService {
    @Value("${file.upload-dir}")
    private String uploadDir;

    @Autowired
    private ItemRepository itemRepository;
    
    @Autowired
    private UserRepository userRepository;

    // Add Item
    public Item addItem(Long userId, Item item) {

    User user = userRepository.findById(userId)
            .orElseThrow(() -> new ResourceNotFoundException("User not found"));
    item.setUser(user);
    return itemRepository.save(item);
}

    // Get All Items
    public List<Item> getAllItems() {
        return itemRepository.findAll();
    }

    // Get Item By Id
    public Item getItemById(Long id) {
        return itemRepository.findById(id).orElse(null);
    }

    public List<Item> getItemsByCategory(String category) {
        return itemRepository.findByCategory(category);
    }
    public List<Item> getItemsByStatus(String status) {
        return itemRepository.findByStatus(status);
    }
        public List<Item> getItemsByLocation(String location) {
    return itemRepository.findByLocation(location);
    }
        public List<Item> getItemsByUser(Long userId) {
    return itemRepository.findByUserId(userId);
    }
    public Page<Item> getAllItems(int page, int size, String sortBy) {

    Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));

    return itemRepository.findAll(pageable);
}
    public Item updateItem(Long id, Item updatedItem) {

    Item item = itemRepository.findById(id).orElse(null);

    if (item == null) {
        return null;
    }

    item.setTitle(updatedItem.getTitle());
    item.setDescription(updatedItem.getDescription());
    item.setCategory(updatedItem.getCategory());
    item.setLocation(updatedItem.getLocation());
    item.setDate(updatedItem.getDate());
    item.setStatus(updatedItem.getStatus());

    return itemRepository.save(item);
}
    public String deleteItem(Long id) {

    Item item = itemRepository.findById(id).orElse(null);

    if (item == null) {
        return "Item not found";
    }

    itemRepository.delete(item);

    return "Item deleted successfully";
}
    public String uploadImage(MultipartFile file) throws IOException {

    if (file.isEmpty()) {
        throw new RuntimeException("Please select an image");
    }

    File folder = new File(uploadDir);

    if (!folder.exists()) {
        folder.mkdirs();
    }

    String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
    Path path = Paths.get(uploadDir, fileName);
    Files.copy(file.getInputStream(), path);
    return fileName;
}

}

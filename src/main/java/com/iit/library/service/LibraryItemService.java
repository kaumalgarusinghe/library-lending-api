package com.iit.library.service;

import com.iit.library.exception.NotFoundException;
import com.iit.library.model.LibraryItem;
import com.iit.library.repository.LibraryItemRepository;
import com.iit.library.exception.BadRequestException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LibraryItemService {

    private final LibraryItemRepository itemRepository;

    public LibraryItemService(LibraryItemRepository itemRepository) {
        this.itemRepository = itemRepository;
    }

    public List<LibraryItem> getAllItems() {
        return itemRepository.findAll();
    }

    public LibraryItem getItem(Long id) {
        return itemRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Item " + id + " not found"));
    }

    public LibraryItem createItem(LibraryItem item) {
        item.setId(null);
        return itemRepository.save(item);
    }

    public LibraryItem updateItem(Long id, LibraryItem updated) {
        getItem(id);
        updated.setId(id);
        return itemRepository.save(updated);
    }

    public void deleteItem(Long id) {
        getItem(id);
        itemRepository.deleteById(id);
    }

    public List<LibraryItem> searchItems(String type) {
        if (type == null || type.isBlank()) {
            return itemRepository.findAll();
        }
        if (!List.of("BOOK", "DVD", "JOURNAL").contains(type.toUpperCase())) {
            throw new BadRequestException("Unknown item type: " + type);
        }
        return itemRepository.findAll().stream()
                .filter(item -> item.getType().equalsIgnoreCase(type))
                .toList();
    }
}
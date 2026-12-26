package com.iit.library.controller;

import com.iit.library.model.LibraryItem;
import com.iit.library.model.PopularItem;
import com.iit.library.service.LibraryItemService;
import com.iit.library.service.LoanService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/items")
public class LibraryItemController {

    private final LibraryItemService itemService;
    private final LoanService loanService;

    public LibraryItemController(LibraryItemService itemService, LoanService loanService) {
        this.itemService = itemService;
        this.loanService = loanService;
    }

    @Operation(summary = "List library items, optionally filtered by type (BOOK, DVD, JOURNAL)")
    @GetMapping
    public List<LibraryItem> getAllItems(@RequestParam(required = false) String type) {
        return itemService.searchItems(type);
    }

    @Operation(summary = "Get one library item by id")
    @GetMapping("/{id}")
    public LibraryItem getItem(@PathVariable Long id) {
        return itemService.getItem(id);
    }

    @Operation(summary = "Create a new library item")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public LibraryItem createItem(@Valid @RequestBody LibraryItem item) {
        return itemService.createItem(item);
    }

    @Operation(summary = "Update an existing library item")
    @PutMapping("/{id}")
    public LibraryItem updateItem(@PathVariable Long id, @Valid @RequestBody LibraryItem item) {
        return itemService.updateItem(id, item);
    }

    @Operation(summary = "Delete a library item")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteItem(@PathVariable Long id) {
        itemService.deleteItem(id);
    }

    @Operation(summary = "Most borrowed items (top N, default 3)")
    @GetMapping("/popular")
    public List<PopularItem> getPopularItems(@RequestParam(defaultValue = "3") int limit) {
        return loanService.getPopularItems(limit);
    }
}
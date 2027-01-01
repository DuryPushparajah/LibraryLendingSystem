
package com.coursework.library.controller;

import com.coursework.library.model.LibraryItem;
import com.coursework.library.service.LibraryItemService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/library-items")
@Tag(name = "Library Item Management",
        description = "APIs for managing library items")
public class LibraryItemController {

    private final LibraryItemService libraryItemService;

    // Constructor injection
    public LibraryItemController(LibraryItemService libraryItemService) {
        this.libraryItemService = libraryItemService;
    }

    // Create a library item
    @PostMapping
    @Operation(summary = "Create a library item")
    public ResponseEntity<LibraryItem> createLibraryItem(
            @RequestBody LibraryItem item) {

        LibraryItem createdItem =
                libraryItemService.createLibraryItem(item);

        return new ResponseEntity<>(createdItem, HttpStatus.CREATED);
    }

    // Get all library items
    @GetMapping
    @Operation(summary = "Get all library items")
    public ResponseEntity<List<LibraryItem>> getAllLibraryItems() {

        return ResponseEntity.ok(
                libraryItemService.getAllLibraryItems()
        );
    }

    // Get a library item by ID
    @GetMapping("/{itemId}")
    @Operation(summary = "Get a library item by ID")
    public ResponseEntity<LibraryItem> getLibraryItemById(
            @PathVariable String itemId) {

        return ResponseEntity.ok(
                libraryItemService.getLibraryItemById(itemId)
        );
    }

    // Update a library item
    @PutMapping("/{itemId}")
    @Operation(summary = "Update a library item")
    public ResponseEntity<LibraryItem> updateLibraryItem(
            @PathVariable String itemId,
            @RequestBody LibraryItem updatedItem) {

        return ResponseEntity.ok(
                libraryItemService.updateLibraryItem(itemId, updatedItem)
        );
    }

    // Delete a library item
    @DeleteMapping("/{itemId}")
    @Operation(summary = "Delete a library item")
    public ResponseEntity<Void> deleteLibraryItem(
            @PathVariable String itemId) {

        libraryItemService.deleteLibraryItem(itemId);

        return ResponseEntity.noContent().build();
    }
}


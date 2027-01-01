
package com.coursework.library.repository;

import com.coursework.library.model.LibraryItem;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class InMemoryLibraryItemRepository implements LibraryItemRepository {

    private final Map<String, LibraryItem> libraryItems = new LinkedHashMap<>();

    // Save a library item
    @Override
    public LibraryItem save(LibraryItem item) {
        if (item == null || item.getItemId() == null) {
            throw new IllegalArgumentException(
                    "Library item and item ID cannot be null."
            );
        }

        libraryItems.put(item.getItemId(), item);
        return item;
    }

    // Retrieve all library items
    @Override
    public List<LibraryItem> findAll() {
        return new ArrayList<>(libraryItems.values());
    }

    // Find a library item using its ID
    @Override
    public Optional<LibraryItem> findById(String itemId) {
        return Optional.ofNullable(libraryItems.get(itemId));
    }

    // Delete a library item using its ID
    @Override
    public void deleteById(String itemId) {
        libraryItems.remove(itemId);
    }
}


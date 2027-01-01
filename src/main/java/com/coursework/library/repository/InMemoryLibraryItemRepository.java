
package com.coursework.library.repository;

import com.coursework.library.model.LibraryItem;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class InMemoryLibraryItemRepository implements LibraryItemRepository {

    private final Map<String, LibraryItem> libraryItems = new LinkedHashMap<>();

    @Override
    public LibraryItem save(LibraryItem item) {
        if (item == null || item.getItemId() == null) {
            throw new IllegalArgumentException("Library item and item ID cannot be null.");
        }

        libraryItems.put(item.getItemId(), item);
        return item;
    }

    @Override
    public List<LibraryItem> findAll() {
        return new ArrayList<>(libraryItems.values());
    }

    @Override
    public Optional<LibraryItem> findById(String itemId) {
        return Optional.ofNullable(libraryItems.get(itemId));
    }

    @Override
    public void deleteById(String itemId) {
        libraryItems.remove(itemId);
    }
}

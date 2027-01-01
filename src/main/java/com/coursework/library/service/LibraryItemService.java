
package com.coursework.library.service;

import com.coursework.library.model.LibraryItem;
import com.coursework.library.repository.LibraryItemRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class LibraryItemService {

    private final LibraryItemRepository libraryItemRepository;


    public LibraryItemService(LibraryItemRepository libraryItemRepository) {
        this.libraryItemRepository = libraryItemRepository;
    }


    public LibraryItem createLibraryItem(LibraryItem item) {
        if (item == null) {
            throw new IllegalArgumentException("Library item cannot be null.");
        }

        if (libraryItemRepository.findById(item.getItemId()).isPresent()) {
            throw new IllegalArgumentException(
                    "A library item with this ID already exists."
            );
        }

        return libraryItemRepository.save(item);
    }


    public List<LibraryItem> getAllLibraryItems() {
        return libraryItemRepository.findAll();
    }


    public LibraryItem getLibraryItemById(String itemId) {
        return libraryItemRepository.findById(itemId)
                .orElseThrow(() -> new NoSuchElementException(
                        "Library item not found with ID: " + itemId
                ));
    }


    public LibraryItem updateLibraryItem(String itemId, LibraryItem updatedItem) {
        getLibraryItemById(itemId);

        if (updatedItem == null) {
            throw new IllegalArgumentException("Updated item cannot be null.");
        }

        if (!itemId.equals(updatedItem.getItemId())) {
            throw new IllegalArgumentException(
                    "Updated item ID must match the requested ID."
            );
        }

        return libraryItemRepository.save(updatedItem);
    }


    public void deleteLibraryItem(String itemId) {
        getLibraryItemById(itemId);
        libraryItemRepository.deleteById(itemId);
    }
}

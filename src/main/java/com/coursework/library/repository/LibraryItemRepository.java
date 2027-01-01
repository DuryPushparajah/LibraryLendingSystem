package com.coursework.library.repository;

import com.coursework.library.model.LibraryItem;

import java.util.List;
import java.util.Optional;

public interface LibraryItemRepository {

    LibraryItem save(LibraryItem item);

    List<LibraryItem> findAll();

    Optional<LibraryItem> findById(String itemId);

    void deleteById(String itemId);
}

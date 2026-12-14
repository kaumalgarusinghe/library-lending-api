package com.iit.library.repository;

import com.iit.library.model.Book;
import com.iit.library.model.DVD;
import com.iit.library.model.Journal;
import com.iit.library.model.LibraryItem;
import org.springframework.stereotype.Repository;

@Repository
public class InMemoryLibraryItemRepository extends InMemoryStore<LibraryItem> implements LibraryItemRepository {

    public InMemoryLibraryItemRepository() {
        save(new Book(null, "Clean Code", "Robert C. Martin"));
        save(new Book(null, "Effective Java", "Joshua Bloch"));
        save(new DVD(null, "The Matrix", 136));
        save(new DVD(null, "Inception", 148));
        save(new Journal(null, "IEEE Software", 42));
    }

    @Override
    protected Long getId(LibraryItem item) {
        return item.getId();
    }

    @Override
    protected void setId(LibraryItem item, Long id) {
        item.setId(id);
    }
}
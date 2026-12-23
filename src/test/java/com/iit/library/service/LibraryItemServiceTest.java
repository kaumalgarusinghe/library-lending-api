package com.iit.library.service;

import com.iit.library.exception.BadRequestException;
import com.iit.library.exception.NotFoundException;
import com.iit.library.model.Book;
import com.iit.library.model.DVD;
import com.iit.library.model.LibraryItem;
import com.iit.library.repository.LibraryItemRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class LibraryItemServiceTest {

    @Mock
    private LibraryItemRepository itemRepository;

    private LibraryItemService itemService;

    @BeforeEach
    void setUp() {
        itemService = new LibraryItemService(itemRepository);
    }

    @Test
    void searchWithoutTypeReturnsAllItems() {
        List<LibraryItem> items = List.of(
                new Book(1L, "Clean Code", "Robert C. Martin"),
                new DVD(2L, "The Matrix", 136));
        when(itemRepository.findAll()).thenReturn(items);

        assertEquals(2, itemService.searchItems(null).size());
    }

    @Test
    void searchByTypeReturnsOnlyItemsOfThatTypeIgnoringCase() {
        List<LibraryItem> items = List.of(
                new Book(1L, "Clean Code", "Robert C. Martin"),
                new DVD(2L, "The Matrix", 136),
                new Book(3L, "Effective Java", "Joshua Bloch"));
        when(itemRepository.findAll()).thenReturn(items);

        List<LibraryItem> result = itemService.searchItems("book");

        assertEquals(2, result.size());
        assertEquals("BOOK", result.get(0).getType());
        assertEquals("BOOK", result.get(1).getType());
    }

    @Test
    void searchWithUnknownTypeIsRejected() {
        assertThrows(BadRequestException.class, () -> itemService.searchItems("VHS"));
    }

    @Test
    void getItemThrowsNotFoundForMissingId() {
        when(itemRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () -> itemService.getItem(99L));
    }
}
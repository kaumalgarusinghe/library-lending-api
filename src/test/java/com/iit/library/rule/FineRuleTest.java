package com.iit.library.rule;

import com.iit.library.model.Book;
import com.iit.library.model.DVD;
import com.iit.library.model.LibraryItem;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class FineRuleTest {

    private final LibraryItem book = new Book(1L, "Clean Code", "Robert C. Martin");
    private final LibraryItem dvd = new DVD(2L, "The Matrix", 136);

    @Test
    void standardRuleChargesTheSameRateForEveryItemType() {
        FineRule rule = new StandardFineRule(0.50);
        assertEquals(2.0, rule.calculateFine(book, 4), 0.001);
        assertEquals(2.0, rule.calculateFine(dvd, 4), 0.001);
    }

    @Test
    void byTypeRuleChargesADifferentRatePerItemType() {
        FineRule rule = new ByTypeFineRule(0.50, 1.00, 0.25);
        assertEquals(2.0, rule.calculateFine(book, 4), 0.001);
        assertEquals(4.0, rule.calculateFine(dvd, 4), 0.001);
    }
}
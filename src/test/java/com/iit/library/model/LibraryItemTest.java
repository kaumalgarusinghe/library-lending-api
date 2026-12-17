package com.iit.library.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class LibraryItemTest {

    @Test
    void bookHasThreeWeekLoanPeriod() {
        LibraryItem item = new Book(1L, "Clean Code", "Robert C. Martin");
        assertEquals(21, item.getLoanPeriodDays());
    }

    @Test
    void dvdHasOneWeekLoanPeriod() {
        LibraryItem item = new DVD(2L, "The Matrix", 136);
        assertEquals(7, item.getLoanPeriodDays());
    }

    @Test
    void journalHasThreeDayLoanPeriod() {
        LibraryItem item = new Journal(3L, "IEEE Software", 42);
        assertEquals(3, item.getLoanPeriodDays());
    }
}
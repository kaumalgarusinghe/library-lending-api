package com.iit.library.rule;

import com.iit.library.model.LibraryItem;

public interface FineRule {

    double calculateFine(LibraryItem item, long daysOverdue);
}
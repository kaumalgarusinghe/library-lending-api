package com.iit.library.rule;

import com.iit.library.model.LibraryItem;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
@ConditionalOnProperty(name = "fine.rule", havingValue = "by-type")
public class ByTypeFineRule implements FineRule {

    private final Map<String, Double> ratesByType;

    public ByTypeFineRule(@Value("${fine.rate.book}") double bookRate,
                          @Value("${fine.rate.dvd}") double dvdRate,
                          @Value("${fine.rate.journal}") double journalRate) {
        this.ratesByType = Map.of("BOOK", bookRate, "DVD", dvdRate, "JOURNAL", journalRate);
    }

    @Override
    public double calculateFine(LibraryItem item, long daysOverdue) {
        return daysOverdue * ratesByType.get(item.getType());
    }
}
package com.iit.library.rule;

import com.iit.library.model.LibraryItem;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name = "fine.rule", havingValue = "standard", matchIfMissing = true)
public class StandardFineRule implements FineRule {

    private final double ratePerDay;

    public StandardFineRule(@Value("${fine.standard.rate}") double ratePerDay) {
        this.ratePerDay = ratePerDay;
    }

    @Override
    public double calculateFine(LibraryItem item, long daysOverdue) {
        return daysOverdue * ratePerDay;
    }
}
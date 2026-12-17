package com.iit.library.controller;

import com.iit.library.model.Loan;
import com.iit.library.service.LoanService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/loans")
public class LoanController {

    private final LoanService loanService;

    public LoanController(LoanService loanService) {
        this.loanService = loanService;
    }

    @Operation(summary = "List all loans")
    @GetMapping
    public List<Loan> getAllLoans() {
        return loanService.getAllLoans();
    }

    @Operation(summary = "Get one loan by id")
    @GetMapping("/{id}")
    public Loan getLoan(@PathVariable Long id) {
        return loanService.getLoan(id);
    }

    @Operation(summary = "Borrow an item")
    @PostMapping("/borrow")
    @ResponseStatus(HttpStatus.CREATED)
    public Loan borrow(@RequestParam Long memberId, @RequestParam Long itemId) {
        return loanService.borrow(memberId, itemId);
    }

    @Operation(summary = "Return a borrowed item")
    @PostMapping("/{id}/return")
    public Loan returnItem(@PathVariable Long id) {
        return loanService.returnItem(id);
    }

    @Operation(summary = "Summary of loans: counts, overdue loans and total fines")
    @GetMapping("/summary")
    public Map<String, Object> getSummary() {
        return loanService.getSummary();
    }
}

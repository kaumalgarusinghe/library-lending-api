package com.iit.library.controller;

import com.iit.library.model.Loan;
import com.iit.library.model.Member;
import com.iit.library.service.LoanService;
import com.iit.library.service.MemberService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/members")
public class MemberController {

    private final MemberService memberService;
    private final LoanService loanService;

    public MemberController(MemberService memberService,LoanService loanService) {
        this.memberService = memberService;
        this.loanService = loanService;
    }

    @Operation(summary = "List all members")
    @GetMapping
    public List<Member> getAllMembers() {
        return memberService.getAllMembers();
    }

    @Operation(summary = "Get one member by id")
    @GetMapping("/{id}")
    public Member getMember(@PathVariable Long id) {
        return memberService.getMember(id);
    }

    @Operation(summary = "Create a new member")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Member createMember(@Valid @RequestBody Member member) {
        return memberService.createMember(member);
    }

    @Operation(summary = "Update an existing member")
    @PutMapping("/{id}")
    public Member updateMember(@PathVariable Long id, @Valid @RequestBody Member member) {
        return memberService.updateMember(id, member);
    }

    @Operation(summary = "Delete a member")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteMember(@PathVariable Long id) {
        memberService.deleteMember(id);
    }

    @Operation(summary = "List all loans of one member")
    @GetMapping("/{id}/loans")
    public List<Loan> getLoansOfMember(@PathVariable Long id) {
        return loanService.getLoansByMember(id);
    }
}
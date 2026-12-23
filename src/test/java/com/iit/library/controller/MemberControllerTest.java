package com.iit.library.controller;

import com.iit.library.exception.NotFoundException;
import com.iit.library.model.Member;
import com.iit.library.service.LoanService;
import com.iit.library.service.MemberService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(MemberController.class)
class MemberControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private MemberService memberService;

    @MockitoBean
    private LoanService loanService;

    @Test
    void getMemberReturnsTheMember() throws Exception {
        when(memberService.getMember(1L)).thenReturn(new Member(1L, "Nimal Perera", "nimal@example.com"));

        mockMvc.perform(get("/members/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Nimal Perera"));
    }

    @Test
    void getMissingMemberReturns404WithMessage() throws Exception {
        when(memberService.getMember(99L)).thenThrow(new NotFoundException("Member 99 not found"));

        mockMvc.perform(get("/members/99"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error").value("Member 99 not found"));
    }

    @Test
    void createMemberWithEmptyNameReturns400() throws Exception {
        mockMvc.perform(post("/members")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"\",\"email\":\"a@b.com\"}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.name").value("Name must not be empty"));
    }

    @Test
    void createValidMemberReturns201() throws Exception {
        when(memberService.createMember(any(Member.class)))
                .thenReturn(new Member(6L, "Test Member", "test@example.com"));

        mockMvc.perform(post("/members")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"Test Member\",\"email\":\"test@example.com\"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(6));
    }
}
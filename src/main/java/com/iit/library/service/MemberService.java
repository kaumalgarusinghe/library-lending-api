package com.iit.library.service;

import com.iit.library.exception.NotFoundException;
import com.iit.library.model.Member;
import com.iit.library.repository.MemberRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MemberService {

    private final MemberRepository memberRepository;

    public MemberService(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    public List<Member> getAllMembers() {
        return memberRepository.findAll();
    }

    public Member getMember(Long id) {
        return memberRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Member " + id + " not found"));
    }

    public Member createMember(Member member) {
        member.setId(null);
        return memberRepository.save(member);
    }

    public Member updateMember(Long id, Member updated) {
        getMember(id);
        updated.setId(id);
        return memberRepository.save(updated);
    }

    public void deleteMember(Long id) {
        getMember(id);
        memberRepository.deleteById(id);
    }
}
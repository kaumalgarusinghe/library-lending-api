package com.iit.library.repository;

import com.iit.library.model.Member;
import org.springframework.stereotype.Repository;

@Repository
public class InMemoryMemberRepository extends InMemoryStore<Member> implements MemberRepository {

    public InMemoryMemberRepository() {
        save(new Member(null, "Nimal Perera", "nimal@example.com"));
        save(new Member(null, "Kamala Silva", "kamala@example.com"));
        save(new Member(null, "Sunil Fernando", "sunil@example.com"));
        save(new Member(null, "Ayesha Rathnayake", "ayesha@example.com"));
        save(new Member(null, "Dinesh Jayawardena", "dinesh@example.com"));
    }

    @Override
    protected Long getId(Member member) {
        return member.getId();
    }

    @Override
    protected void setId(Member member, Long id) {
        member.setId(id);
    }
}
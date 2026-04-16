package repository;

import model.Member;
import java.util.*;

public class MemberRepository {

    private List<Member> members;

    public MemberRepository() {
        this.members = new ArrayList<>();
    }

    public void addMember(Member member) {
        members.add(member);
    }

    public Member findById(int memberId) {
        for (Member m : members) {
            if (m.getMemberId() == memberId) {
                return m;
            }
        }
        return null;
    }
}
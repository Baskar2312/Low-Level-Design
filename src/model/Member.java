package model;

public class Member {
    private int memberId;
    private String memberName;
    public Member(int id,String name){
        this.memberId=id;
        this.memberName=name;
    }
    public int getMemberId(){
        return memberId;
    }
    public String getMemberName(){
        return memberName;
    }
}

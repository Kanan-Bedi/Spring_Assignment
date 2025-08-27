package com.example.library;

public class LibraryMember {
    private String memberId;
    private String name;

    public void setMemberId(String memberId) {
        this.memberId = memberId;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "LibraryMember [memberId=" + memberId + ", name=" + name + "]";
    }
}

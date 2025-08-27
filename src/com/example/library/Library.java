package com.example.library;

public class Library {
    private Book book;
    private LibraryMember member;

    public void setBook(Book book) {
        this.book = book;
    }

    public void setMember(LibraryMember member) {
        this.member = member;
    }

    @Override
    public String toString() {
        return "Library [book=" + book + ", member=" + member + "]";
    }
}

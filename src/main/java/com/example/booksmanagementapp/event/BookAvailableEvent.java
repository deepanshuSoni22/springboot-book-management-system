package com.example.booksmanagementapp.event;

public class BookAvailableEvent {

    private Integer id;
    private String bookName;
    private Boolean status;

    public BookAvailableEvent(Integer id, String bookName, Boolean status) {
        this.id = id;
        this.bookName = bookName;
        this.status = status;
    }

    public Integer getId() {
        return id;
    }

    public String getBookName() {
        return bookName;
    }

    public Boolean getStatus() {
        return status;
    }

}

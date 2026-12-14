package com.taskdesk.library;

import java.time.LocalDate;

public class Book extends Item{
    private String author;

    Book(int id, String title, LocalDate dueDate, String author){
        super(id, title, dueDate);
        this.author = author;
    }
}

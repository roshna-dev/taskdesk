package com.taskdesk.library;

import java.time.LocalDate;

public class Dvd extends Item {
    private int duration;

    Dvd(int id, String title, LocalDate dueDate, int duration){
        super(id,title,dueDate);
        this.duration = duration;
    }
}

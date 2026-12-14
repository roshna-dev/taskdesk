package com.taskdesk.library;
import java.time.*;
public abstract class Item implements Borrowable{
    private int id;
    private String title;
    private LocalDate dueDate;
    private boolean borrowed;

    public Item(int id,String title, LocalDate dueDate){
        this.id=id;
        this.title=title;
        this.dueDate=dueDate;
    }
    public boolean isBorrowed(){
        //private boolean borrowed;
        return borrowed;
    }
    @Override
    public void borrow(){
        this.borrowed=true;
    }
    @Override
    public void returnItem(){
        this.borrowed=false;
    }
    public LocalDate getDueDate(){
        return dueDate;
    }
    public String getTitle(){
        return title;
    }
}

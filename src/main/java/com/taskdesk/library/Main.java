package com.taskdesk.library;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args){
        Book b1=new Book(1,"The Art of Manifesting", LocalDate.of(2026,10,12),"Caroline Boyes");
        Book b2=new Book(2,"The Interpretation of Dreams", LocalDate.of(2026,11,16),"Sigmund Freud");
        Dvd d1=new Dvd(1, "Interstellar", LocalDate.of(2026, 12, 6), 169);
        Dvd d2=new Dvd(2, "Finding Nemo", LocalDate.of(2027, 1, 14), 100);
        Member m1=new Member(1,"Agilan");
        Member m2=new Member(2,"Roshna");
        System.out.println(m1.borrowItem(b1));
        System.out.println(m1.borrowItem(b2));
        System.out.println(m1.borrowItem(d1));
        System.out.println(m1.returnItem(b1));
        System.out.println(m1.returnItem(d2));
        System.out.println(m2.borrowItem(b2));
        List<Item> items= List.of(b1,b2,d1,d2);
        items.stream()
                .filter(item-> item.isBorrowed() && item.getDueDate().isBefore(LocalDate.now()))
                .forEach(item->System.out.println("Overdue items: "+item.getTitle()));

    }
}

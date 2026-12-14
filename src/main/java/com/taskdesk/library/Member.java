package com.taskdesk.library;
import java.util.ArrayList;
import java.util.List;

public class Member {
    private int memberId;
    private String name;

    public Member(int memberId, String name){
        this.memberId=memberId;
        this.name=name;
    }
    private List<Item> borrowedItems = new ArrayList<>();
    public boolean borrowItem(Item item){
        if(borrowedItems.size()>=3){
            System.out.println("Member has reached the limit");
            return false;
        }
        else if(item.isBorrowed()){
            System.out.println("This item is already borrowed");
            return false;
        }
        item.borrow();
        borrowedItems.add(item);
        return true;
    }
    public boolean returnItem(Item item){
        if(borrowedItems.contains(item)){
            item.returnItem();
            borrowedItems.remove(item);
            return true;
        }
        System.out.println("Item is not borrowed");
        return false;
    }

}

package com.taskdesk.model;

public class Customer extends User{
    public Customer(){}
    public Customer(int id, String name, String email, String role){

        super(id,name,email,role);
    }
}
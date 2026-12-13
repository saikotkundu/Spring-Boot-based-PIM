package com.example.demo.entity;

import org.springframework.cglib.core.Local;

import java.time.LocalDateTime;

public class Order{
    private int id;
    private int user_id;
    private LocalDateTime orderDate;

    public Order(){}

    public Order(int id, int user_id, LocalDateTime orderDate){
        this.id = id;
        this.user_id=user_id;
        this.orderDate = orderDate;
    }

    public void setUser_id(int user_id) {
        this.user_id = user_id;
    }

    public int getUser_id() {
        return user_id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public void setOrderDate(LocalDateTime orderDate) {
        this.orderDate = orderDate;
    }

    public LocalDateTime getOrderDate() {
        return orderDate;
    }
}

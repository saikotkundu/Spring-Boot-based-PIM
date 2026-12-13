package com.example.demo.entity;

import java.util.List;

public class OrderDetails {
    private int user_id;
    private List<OrderWithItems> orders;

    public OrderDetails() {
    }

    public OrderDetails(int user_id, List<OrderWithItems> orders) {
        this.user_id = user_id;
        this.orders = orders;
    }

    public int getUser_id() {
        return user_id;
    }

    public void setUser_id(int user_id) {
        this.user_id = user_id;
    }

    public List<OrderWithItems> getOrders() {
        return orders;
    }

    public void setOrders(List<OrderWithItems> orders) {
        this.orders = orders;
    }
}
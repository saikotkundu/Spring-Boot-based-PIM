package com.example.demo.entity;

import java.time.LocalDateTime;
import java.util.List;

public class InvoiceDTO {
    private int order_id;
    private int user_id;
    private LocalDateTime order_date;
    private List<InvoiceItem> items;
    private double grand_total;

    public InvoiceDTO(int order_id, int user_id, LocalDateTime order_date, List<InvoiceItem> items, double grand_total){
        this.order_id = order_id;
        this.user_id = user_id;
        this.order_date =order_date;
        this.items = items;
        this.grand_total = grand_total;
    }

    public void setOrder_id(int order_id) {
        this.order_id = order_id;
    }

    public int getOrder_id() {
        return order_id;
    }

    public void setUser_id(int user_id) {
        this.user_id = user_id;
    }

    public int getUser_id() {
        return user_id;
    }

    public void setItems(List<InvoiceItem> items) {
        this.items = items;
    }

    public List<InvoiceItem> getItems() {
        return items;
    }

    public void setGrand_total(double grand_total) {
        this.grand_total = grand_total;
    }

    public double getGrand_total() {
        return grand_total;
    }

    public void setOrder_date(LocalDateTime order_date) {
        this.order_date = order_date;
    }

    public LocalDateTime getOrder_date() {
        return order_date;
    }
}

package com.example.demo.entity;

import java.time.LocalDateTime;
import java.util.List;

public class OrderWithItems {
    private int order_id;
    private LocalDateTime order_date;
    private List<InvoiceItem> items;

    public OrderWithItems() {}

    public OrderWithItems(int order_id, LocalDateTime order_date, List<InvoiceItem> items) {
        this.order_id = order_id;
        this.order_date = order_date;
        this.items = items;
    }

    public int getOrder_id() { return order_id; }
    public void setOrder_id(int order_id) { this.order_id = order_id; }

    public LocalDateTime getOrder_date() { return order_date; }
    public void setOrder_date(LocalDateTime order_date) { this.order_date = order_date; }

    public List<InvoiceItem> getItems() { return items; }
    public void setItems(List<InvoiceItem> items) { this.items = items; }
}

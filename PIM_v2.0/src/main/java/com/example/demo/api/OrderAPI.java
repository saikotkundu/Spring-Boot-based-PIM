package com.example.demo.api;

import com.example.demo.entity.InvoiceItem;
import com.example.demo.entity.Order;
import com.example.demo.service.OrderService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/order")
public class OrderAPI {
    private OrderService orderService;

    public OrderAPI(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("/place/{user_id}")
    public void placeOrder(@PathVariable int user_id) {
        orderService.placeOrder(user_id);
    }

    @GetMapping("/view/{user_id}")
    public List<Order> getOrdersByUser(@PathVariable int user_id){
        return orderService.getOrdersByUser(user_id);
    }

}


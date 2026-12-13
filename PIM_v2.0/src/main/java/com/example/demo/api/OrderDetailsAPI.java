package com.example.demo.api;

import com.example.demo.entity.OrderDetails;
import com.example.demo.service.OrderDetailsService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/order-details")
public class OrderDetailsAPI {

    private final OrderDetailsService orderDetailsService;

    public OrderDetailsAPI(OrderDetailsService orderDetailsService) {
        this.orderDetailsService = orderDetailsService;
    }

    @GetMapping("/{user_id}")
    public OrderDetails getOrderDetails(@PathVariable int user_id) {
        return orderDetailsService.getOrderDetailsByUser(user_id);
    }
}

package com.example.demo.service;

import com.example.demo.entity.Order;
import com.example.demo.entity.OrderDetails;
import com.example.demo.entity.InvoiceItem;
import com.example.demo.entity.OrderWithItems;
import com.example.demo.repository.OrderRepository;
import com.example.demo.repository.InvoiceItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderDetailsService {

    private final OrderRepository orderRepository;
    private final InvoiceItemRepository invoiceItemRepository;

    public OrderDetailsService(OrderRepository orderRepository, InvoiceItemRepository invoiceItemRepository) {
        this.orderRepository = orderRepository;
        this.invoiceItemRepository = invoiceItemRepository;
    }

    public OrderDetails getOrderDetailsByUser(int user_id) {
        List<Order> orders = orderRepository.getOrdersByUser(user_id);

        List<OrderWithItems> orderWithItemsList = orders.stream()
                .map(order -> {
                    List<InvoiceItem> items = invoiceItemRepository.getInvoiceItemsByOrder(order.getId());
                    return new OrderWithItems(order.getId(), order.getOrderDate(), items);
                })
                .collect(Collectors.toList());

        return new OrderDetails(user_id, orderWithItemsList);
    }
}

package com.example.demo.service;

import com.example.demo.entity.InvoiceDTO;
import com.example.demo.entity.InvoiceItem;
import com.example.demo.entity.Order;
import com.example.demo.repository.InvoiceItemRepository;
import com.example.demo.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InvoiceItemService {
    private InvoiceItemRepository invoiceItemRepository;
    private OrderRepository orderRepository;

    public InvoiceItemService(InvoiceItemRepository invoiceItemRepository, OrderRepository orderRepository){
        this.invoiceItemRepository=invoiceItemRepository;
        this.orderRepository= orderRepository;
    }

    public InvoiceDTO getInvoiceByOrderId(int user_id, int order_id) {
        Order order = orderRepository.getOrderByOrderId(order_id);

        if (order == null || order.getUser_id() != user_id) {
            throw new IllegalArgumentException("Order does not belong to the user or doesn't exist.");
        }

        List<InvoiceItem> items = invoiceItemRepository.getInvoiceItemsByOrder(order_id);
        double grandTotal = items.stream().mapToDouble(InvoiceItem::getTotal).sum();

        return new InvoiceDTO(order.getId(), user_id, order.getOrderDate(), items, grandTotal);
    }


}

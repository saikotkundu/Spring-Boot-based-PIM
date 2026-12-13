package com.example.demo.service;

import com.example.demo.entity.Cart;
import com.example.demo.entity.InvoiceItem;
import com.example.demo.entity.Order;
import com.example.demo.entity.Product;
import com.example.demo.repository.CartRepository;
import com.example.demo.repository.InvoiceItemRepository;
import com.example.demo.repository.OrderRepository;
import com.example.demo.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class OrderService {
    private OrderRepository orderRepository;
    private InvoiceItemRepository invoiceItemRepository;
    private CartRepository cartRepository;
    private ProductRepository productRepository;

    public OrderService(OrderRepository orderRepo, InvoiceItemRepository invoiceRepo, CartRepository cartRepo, ProductRepository prodRepo) {
        this.orderRepository = orderRepo;
        this.invoiceItemRepository = invoiceRepo;
        this.cartRepository = cartRepo;
        this.productRepository = prodRepo;
    }

    public void placeOrder(int user_id) {
        List<Cart> userCart = cartRepository.viewProfileCart(user_id);
        if (userCart.isEmpty()) return;

        int orderId = orderRepository.placeOrder(user_id);

        for (Cart cart : userCart) {
            Product product = productRepository.getAll()
                    .stream()
                    .filter(p -> p.getId() == cart.getProduct_id())
                    .findFirst()
                    .orElse(null);

            if (product == null) continue;

            double price = product.getPrice();
            double discount = 0.0;

            if (product.getExpDate() != null &&
                    !product.getExpDate().isBefore(LocalDate.now()) &&
                    !product.getExpDate().isAfter(LocalDate.now().plusDays(7))) {
                discount = 0.2 * price;
            }

            double total = (price - discount) * cart.getQuantity();

            //Concurrently push on the Invoice item through confirming the order
            InvoiceItem item = new InvoiceItem(0, orderId, cart.getProduct_id(), cart.getQuantity(), price, discount, total);
            invoiceItemRepository.insertItem(item);

            //Delete ordered product from cart
            cartRepository.deleteFromCart(cart.getId());
        }
    }

    public List<Order> getOrdersByUser(int user_id){
        return orderRepository.getOrdersByUser(user_id);
    }


}


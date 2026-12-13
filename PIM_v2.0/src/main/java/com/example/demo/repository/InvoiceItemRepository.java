package com.example.demo.repository;

import com.example.demo.entity.InvoiceItem;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class InvoiceItemRepository {
    private JdbcTemplate jdbcTemplate;
    public InvoiceItemRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private static final String INSERT_ITEM = "INSERT INTO invoice_items(order_id, product_id, quantity, price, discount, total) VALUES (?, ?, ?, ?, ?, ?)";

    private static final String GET_ITEMS_BY_USER = "SELECT ii.* FROM invoice_items ii JOIN orders o ON ii.order_id = o.id WHERE o.user_id = ?";

    private static final  String GET_ITEMS_BY_ORDER = "SELECT * FROM invoice_items WHERE order_id = ?";
    public void insertItem(InvoiceItem item) {
        jdbcTemplate.update(INSERT_ITEM,
                item.getOrder_id(),
                item.getProduct_id(),
                item.getQuantity(),
                item.getPrice(),
                item.getDiscount(),
                item.getTotal());
    }

    public List<InvoiceItem> getInvoiceItemsByOrder(int order_id) {
        return jdbcTemplate.query(GET_ITEMS_BY_ORDER,
                new Object[]{order_id},
                new BeanPropertyRowMapper<>(InvoiceItem.class));
    }

}

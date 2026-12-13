package com.example.demo.repository;

import com.example.demo.entity.Order;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class OrderRepository {
    private JdbcTemplate jdbcTemplate;
    public OrderRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private static final String INSERT_ORDER = "INSERT INTO orders(user_id) VALUES (?)";
    private static final String GET_ORDER_BY_USER = "SELECT * FROM orders WHERE user_id = ?";

    private static final String GET_ORDER_BY_ORDER_ID = "SELECT * FROM orders WHERE id = ?";

    public int placeOrder(int user_id) {
        jdbcTemplate.update(INSERT_ORDER, user_id);
        return jdbcTemplate.queryForObject("SELECT LAST_INSERT_ID()", Integer.class);
    }

    public List<Order> getOrdersByUser(int user_id) {
        return jdbcTemplate.query(GET_ORDER_BY_USER, new Object[]{user_id}, new BeanPropertyRowMapper<>(Order.class));
    }

    public Order getOrderByOrderId(int order_id) {
        return jdbcTemplate.queryForObject(GET_ORDER_BY_ORDER_ID,
                new Object[]{order_id},
                new BeanPropertyRowMapper<>(Order.class));
    }

}


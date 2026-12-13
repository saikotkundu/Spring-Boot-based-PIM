package com.example.demo.repository;

import com.example.demo.entity.Cart;
import com.example.demo.entity.Product;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class CartRepository {

    private JdbcTemplate jdbcTemplate;
    public CartRepository(JdbcTemplate jdbcTemplate){
        this.jdbcTemplate = jdbcTemplate;
    }

    private final static String SHOW_CART = "SELECT * FROM cart";

    private final static String SHOW_PROFILE_CART = "SELECT id, user_id, product_id, quantity, added_at FROM cart WHERE user_id=?";
    private final static String ADD_TO_CART = "INSERT INTO cart(user_id, product_id, quantity) VALUES (?,?,?)";

    private final static String EDIT_QUANTITY = "UPDATE cart SET quantity=? WHERE id =?";

    private final static String DELETE_ITEM = "DELETE FROM cart WHERE id= ?";

    public List<Cart> viewCart(){
        return jdbcTemplate.query(SHOW_CART, new BeanPropertyRowMapper<>(Cart.class));
    }

    public List<Cart> viewProfileCart(int user_id){
        return jdbcTemplate.query(SHOW_PROFILE_CART, new Object[] {user_id}, new BeanPropertyRowMapper<>(Cart.class));
    }
    public void addToCart(List<Cart> cart){
        for(Cart cart1: cart){
            jdbcTemplate.update(ADD_TO_CART,
                    cart1.getUser_id(),
                    cart1.getProduct_id(),
                    cart1.getQuantity()
            );
        }
    }

    public void addToCartSingleProduct(Cart cart){
        jdbcTemplate.update(ADD_TO_CART,
                cart.getUser_id(),
                cart.getProduct_id(),
                cart.getQuantity()
        );
    }

    public void updateQuantity(Cart cart){
        jdbcTemplate.update(
                EDIT_QUANTITY,
                cart.getQuantity(),
                cart.getId()
        );
    }

    public void deleteFromCart(int id){
        jdbcTemplate.update(
                DELETE_ITEM,
                id
        );
    }
}

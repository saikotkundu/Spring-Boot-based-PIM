package com.example.demo.repository;

import com.example.demo.entity.Product;
import com.example.demo.entity.WishList;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class WishListRepository {
    private JdbcTemplate jdbcTemplate;
    public WishListRepository(JdbcTemplate jdbcTemplate){
        this.jdbcTemplate = jdbcTemplate;
    }

    private final static String GET_ALL_FROM_WISHLIST = "SELECT * FROM wishlist";

    private final static String PERSONAL_WISHLIST = "SELECT product_id FROM wishlist WHERE user_id=?";
    private final static String INSERT_INTO_WISHLIST = "INSERT INTO wishlist(id, user_id, product_id) values (?,?,?)";

    public List<WishList> getAllProduct(){
        return jdbcTemplate.query(GET_ALL_FROM_WISHLIST, new BeanPropertyRowMapper<>(WishList.class));
    }

    public List<WishList> personalWishList(int user_id){
        return jdbcTemplate.query(PERSONAL_WISHLIST, new Object[] {user_id}, new BeanPropertyRowMapper<>(WishList.class));
    }

    public void insertProductToWishlist(WishList wishList){
        jdbcTemplate.update(INSERT_INTO_WISHLIST,
                wishList.getId(),
                wishList.getUser_id(),
                wishList.getProduct_id()
        );
    }
}

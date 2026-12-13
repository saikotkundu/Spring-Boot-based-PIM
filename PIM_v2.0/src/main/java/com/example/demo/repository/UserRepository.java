package com.example.demo.repository;

import com.example.demo.entity.User;
import com.example.demo.entity.UserRole;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class UserRepository {

    private JdbcTemplate jdbcTemplate;
    public UserRepository(JdbcTemplate jdbcTemplate){
        this.jdbcTemplate = jdbcTemplate;
    }

    private static final String GET_ALL_USER = "SELECT * FROM users";

    private static final String VIEW_PROFILE = "SELECT id, username, password, role FROM users WHERE id=?";
    private static final String INSERT_USER = "INSERT INTO users(username, password, role) VALUES (?, ?, ?)";



    public List<User> getAllUser(){
        return jdbcTemplate.query(GET_ALL_USER,
                (rs, rowNum) -> new User(
                        rs.getInt("id"),
                        rs.getString("username"),
                        rs.getString("password"),
                        UserRole.valueOf(rs.getString("role"))
                )

        );
    }

    public User viewProfile(int id){
        return jdbcTemplate.queryForObject(VIEW_PROFILE, new Object[] {id},
                (rs, rowNum) -> new User(
                        rs.getInt("id"),
                        rs.getString("username"),
                        rs.getString("password"),
                        UserRole.valueOf(rs.getString("role"))
                )
        );
    }

    public void addUser(User user){
        jdbcTemplate.update(INSERT_USER,
                user.getName(),
                user.getPassword(),
                user.getUserRole().toString()
        );
    }


}

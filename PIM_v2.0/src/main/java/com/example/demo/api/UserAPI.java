package com.example.demo.api;

import com.example.demo.entity.User;
import com.example.demo.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserAPI {
    private UserService userService;
    public UserAPI(UserService userService){
        this.userService = userService;
    }

    @GetMapping("/view")
    public List<User> getAllUser(){
        return userService.getAllUser();
    }

    @GetMapping("/view/{id}")
    public User viewProfile(@PathVariable int id){return userService.viewProfile(id);}

    @PostMapping("/add")
    public void addUser(@RequestBody User user){
        userService.addUser(user);
    }
}

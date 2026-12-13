package com.example.demo.entity;

public class User {
    private int id;
    private String name;
    private String password;
    private UserRole userRole;

    public User(){}

    public User(int id, String name, String password, UserRole userRole){
        this.id=id;
        this.name=name;
        this.password = password;
        this.userRole=userRole;
    }

    public void setId(int id) {
        this.id = id;
    }
    public int getId(){
        return id;
    }

    public void setName(String name){
        this.name=name;
    }
    public String getName(){
        return name;
    }

    public void setPassword(String password){
        this.password=password;
    }
    public String getPassword(){
        return password;
    }

    public void setUserRole (UserRole userRole){
        this.userRole=userRole;
    }

    public UserRole getUserRole() {
        return userRole;
    }
}

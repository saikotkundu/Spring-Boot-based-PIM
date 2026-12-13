package com.example.demo.entity;

public class WishList {

    private int id;
    private int user_id;
    private int product_id;

    public WishList(){}

    public WishList(int id, int user_id, int product_id){
        this.id= id;
        this.user_id=user_id;
        this.product_id=product_id;
    }

    public void setId(int id){
        this.id=id;
    }
    public int getId(){
        return id;
    }

    public void setUser_id(int user_id){
        this.user_id=user_id;
    }
    public int getUser_id(){return user_id;}

    public void setProduct_id(int product_id){this.product_id=product_id;}
    public int getProduct_id(){return product_id;}
}

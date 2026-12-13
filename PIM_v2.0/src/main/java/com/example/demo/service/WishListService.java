package com.example.demo.service;

import com.example.demo.entity.WishList;
import com.example.demo.repository.WishListRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WishListService {
    private WishListRepository wishListRepository;
    public WishListService(WishListRepository wishListRepository){
        this.wishListRepository = wishListRepository;
    }

    public List<WishList> getAllProduct(){
        return wishListRepository.getAllProduct();
    }

    public List<WishList> personalWishList(int user_id){
        return wishListRepository.personalWishList(user_id);
    }

    public void insertProductToWishlist(WishList wishList){
        wishListRepository.insertProductToWishlist(wishList);
    }
}

package com.example.demo.api;

import com.example.demo.entity.WishList;
import com.example.demo.repository.WishListRepository;
import com.example.demo.service.WishListService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/wishlist")
public class WishListAPI {
    private WishListService wishListService;
    public WishListAPI(WishListService wishListService){
        this.wishListService = wishListService;
    }

    @GetMapping("/view")
    public List<WishList> getAllProduct(){
        return wishListService.getAllProduct();
    }

    @GetMapping("/view/{user_id}")
    public List<WishList> personalWishList(@PathVariable int user_id){
        return wishListService.personalWishList(user_id);
    }
    @PostMapping("/add")
    public void insertProductToWishlist(@RequestBody WishList wishList){
        wishListService.insertProductToWishlist(wishList);
    }
}

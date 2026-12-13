package com.example.demo.api;

import com.example.demo.entity.Cart;
import com.example.demo.service.CartService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
public class CartAPI {

    private CartService cartService;
    public CartAPI(CartService cartService){
        this.cartService = cartService;
    }

    @GetMapping("/view")
    public List<Cart> viewCart(){return cartService.viewCart();}

    @GetMapping("/view/{user_id}")
    public List<Cart> viewProfileCart(@PathVariable int user_id){return cartService.viewProfileCart(user_id);}

    @PostMapping("/add")
    public void addToCart(@RequestBody List<Cart> cart){
        cartService.addToCart(cart);
    }

    @PostMapping("/add/singleProduct")
    public void addToCartSingleProduct(@RequestBody Cart cart){cartService.addToCartSingleProduct(cart);}

    @PutMapping("/change_quantity/{id}")
    public void updateQuantity(@RequestBody Cart cart, @PathVariable int id){
        cartService.updateQuantity(cart, id);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteFromCart(@PathVariable int id){
        cartService.deleteFromCart(id);
    }
}

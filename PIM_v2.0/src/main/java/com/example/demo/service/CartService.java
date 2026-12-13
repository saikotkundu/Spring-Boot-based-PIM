package com.example.demo.service;

import com.example.demo.entity.Cart;
import com.example.demo.repository.CartRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CartService {

    private CartRepository cartRepository;
    public CartService(CartRepository cartRepository){
        this.cartRepository = cartRepository;
    }

    public List<Cart> viewCart(){return cartRepository.viewCart();}

    public List<Cart> viewProfileCart(int user_id){return cartRepository.viewProfileCart(user_id);}
    public void addToCart(List<Cart> cart){cartRepository.addToCart(cart);}
    public void addToCartSingleProduct(Cart cart){cartRepository.addToCartSingleProduct(cart);}

    public void updateQuantity(Cart cart, int id){
        cartRepository.updateQuantity(cart);
        cart.setId(id);
    }

    public void deleteFromCart(int id){
        cartRepository.deleteFromCart(id);
    }

}

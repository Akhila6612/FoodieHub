package com.foodiehub.controller;

import com.foodiehub.entity.CartItem;
import com.foodiehub.repository.CartRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class CartController {

    @Autowired
    private CartRepository cartRepository;

    @PostMapping("/addToCart")
    public String addToCart(@RequestParam String foodName,
                            @RequestParam double price) {

        CartItem item = new CartItem();
        item.setFoodName(foodName);
        item.setPrice(price);

        cartRepository.save(item);

        return "redirect:/cart";
    }

    @GetMapping("/cart")
    public String viewCart() {
        return "cart";
    }

    @PostMapping("/placeOrder")
    public String placeOrder() {
        return "order";
    }
    @PostMapping("/cancelOrder")
    public String cancelOrder() {
        cartRepository.deleteAll();   // Cart lo unna items anni delete chestundi
        return "redirect:/";
    }
}
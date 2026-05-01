package com.example.testapp.service;

import com.example.testapp.model.Order;
import org.springframework.stereotype.Service;

@Service
public class KitchenService {
    public void sendToKitchen(Order order) {
        System.out.println("Order sent to kitchen: " + order.getItem());
    }
}

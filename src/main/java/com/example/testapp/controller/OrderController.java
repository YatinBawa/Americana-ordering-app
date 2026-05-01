package com.example.testapp.controller;

import com.example.testapp.model.Order;
import com.example.testapp.service.DriverService;
import com.example.testapp.service.KitchenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
public class OrderController {
    @Autowired
    private DriverService driverService;

    @Autowired
    private KitchenService kitchenService;

    @PostMapping
    public Order createOrder(@RequestBody Order order) {
        order.setStatus("CREATED");

        // Assign Driver
        Long driverId = driverService.assignDriver(order);
        order.setDriverId(driverId);

        // Send to kitchen
        kitchenService.sendToKitchen(order);
        order.setStatus("ASSIGNED");

        return order;
    }
}

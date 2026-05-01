package com.example.testapp.controller;

import com.example.testapp.model.Order;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/kitchen")
public class KitchenController {
    @PostMapping("/prepare")
    public String prepare(@RequestBody Order order) {
        return "Preparing order: " + order.getItem();
    }
}

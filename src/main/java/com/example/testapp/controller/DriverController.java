package com.example.testapp.controller;

import com.example.testapp.model.Order;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/drivers")
public class DriverController {
    @PostMapping("/assign")
    public Long assignDriver(@RequestBody Order order) {
        return 289L;
    }
}

package com.example.testapp.service;

import com.example.testapp.model.Order;
import org.springframework.stereotype.Service;

@Service
public class DriverService {
    public Long assignDriver(Order order) {
        return 991L; // dummy driver
    }
}

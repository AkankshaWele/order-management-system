package order_management_system.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "Order Management System API is running successfully!";
    }

    @GetMapping("/health")
    public String health() {
        return "Application is healthy.";
    }
}
package com.shopease.backend;

import com.shopease.backend.model.Order;
import com.shopease.backend.repository.OrderRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "*")
public class OrderController {

    private final OrderRepository orderRepository;

    public OrderController(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @PostMapping
    public Order placeOrder(@RequestBody Order order) {
        Order newOrder = new Order(order.getTotalAmount());
        return orderRepository.save(newOrder);
    }

    @GetMapping
    public List<Order> getOrders() {
        return orderRepository.findAll();
    }
}

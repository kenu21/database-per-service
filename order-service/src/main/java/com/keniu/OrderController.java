package com.keniu;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderRepository repo;
    private final UserClient userClient;

    public OrderController(OrderRepository repo, UserClient userClient) {
        this.repo = repo;
        this.userClient = userClient;
    }

    @PostMapping
    public Order create(@RequestBody Order order) {
        System.out.println(userClient.getUser(order.getUserId()));

        return repo.save(order);
    }
}

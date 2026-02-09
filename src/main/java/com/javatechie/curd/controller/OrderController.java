package com.javatechie.curd.controller;

import com.javatechie.curd.entity.Order;
import com.javatechie.curd.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api")
public class OrderController {
    @Autowired
    private OrderService orderService;
    @PostMapping("/addOrder")
    public Order addOrder(@RequestBody Order order){
        return orderService.addOrder(order);
    }
    @GetMapping("/getOrder")
    public List<Order> getOrders(){
        return orderService.getOrders();
    }
    @GetMapping("/getOrderById")
    public Optional<Order> getOrderById(@PathVariable int id){
        return orderService.getOrderById(id);
    }


}

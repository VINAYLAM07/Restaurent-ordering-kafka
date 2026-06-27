package com.vinay.restaurent_ordering.controller;

import com.vinay.restaurent_ordering.model.Order;
import com.vinay.restaurent_ordering.producer.OrderProducer;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderProducer orderProducer;

    public OrderController(OrderProducer orderProducer) {
        this.orderProducer = orderProducer;
    }

    @PostMapping
    public String placeOrder(@RequestBody Order order){
        orderProducer.sendOrder(order);
        return "Order sent successfully!";
    }
}

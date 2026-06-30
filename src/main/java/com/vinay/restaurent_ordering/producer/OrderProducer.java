package com.vinay.restaurent_ordering.producer;

import com.vinay.restaurent_ordering.model.Order;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;


@Service
public class OrderProducer {

    private final KafkaTemplate<String, Order> kafkaTempalte;

    public OrderProducer(KafkaTemplate<String, Order> kafkaTempalte) {
        this.kafkaTempalte = kafkaTempalte;
    }

    public void sendOrder(Order order){
        kafkaTempalte.send("orders", String.valueOf(order.getOrderId()).toString(),order);
        System.out.println("Order Sent : "+ order);
    }
}

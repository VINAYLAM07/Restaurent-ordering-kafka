package com.vinay.restaurent_ordering.consumer;


import com.vinay.restaurent_ordering.model.Order;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class OrderConsumer {

    @KafkaListener(topics = "orders", groupId = "restaurent-group")
    public void consume(Order order){
        System.out.println("==============================");
        System.out.println("Order Received : " + order);
        System.out.println("==============================");
    }

}

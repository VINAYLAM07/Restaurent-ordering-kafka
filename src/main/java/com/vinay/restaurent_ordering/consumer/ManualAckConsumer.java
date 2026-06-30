//package com.vinay.restaurent_ordering.consumer;
//
//
//import com.vinay.restaurent_ordering.model.Order;
//import org.springframework.kafka.annotation.KafkaListener;
//import org.springframework.stereotype.Service;
//import org.springframework.kafka.support.Acknowledgment;
//
//@Service
//public class ManualAckConsumer {
//
//    @KafkaListener(
//            topics = "orders",
//            groupId = "manaual-ack-group"
//    )
//    public void consume(Order order, Acknowledgment ack){
//        System.out.println("Received : " + order);
//        System.out.println("Preparing order...");
//        // Business logic completed successfully
////        ack.acknowledge();
//        System.out.println("offset committed.");
//    }
//}

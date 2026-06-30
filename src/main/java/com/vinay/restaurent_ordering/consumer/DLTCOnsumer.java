//package com.vinay.restaurent_ordering.consumer;
//
//import com.vinay.restaurent_ordering.model.Order;
//import org.springframework.kafka.annotation.KafkaListener;
//import org.springframework.stereotype.Service;
//
//@Service
//public class DLTCOnsumer {
//
//    @KafkaListener(topics = "orders-dlt", groupId = "dlt-group")
//    public  void deadLetter(Order order){
//        System.out.println("DLT RECEIVED -> "+  order);
//    }
//}

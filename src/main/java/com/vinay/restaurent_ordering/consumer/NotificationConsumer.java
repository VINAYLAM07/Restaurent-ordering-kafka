package com.vinay.restaurent_ordering.consumer;


import com.vinay.restaurent_ordering.model.Order;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Service;

@Service
public class NotificationConsumer {

    @KafkaListener(topics = "orders",  groupId = "notification-group")
    public void consume(Order order, @Header(KafkaHeaders.RECEIVED_PARTITION)int partition){
        System.out.println("Notification -> Partition " + partition + " : " + order);
    }
}

package com.vinay.restaurent_ordering.consumer;


import com.vinay.restaurent_ordering.model.Order;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.RetryableTopic;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.retry.annotation.Backoff;
import org.springframework.stereotype.Service;

@Service
public class KitchenConsumer {

    @KafkaListener(topics = "orders", groupId = "kitchen-group", concurrency = "3")
//    @RetryableTopic(attempts = "3", backoff = @Backoff(delay = 3000), dltTopicSuffix = "-dlt")
    public void consume(Order order, @Header(KafkaHeaders.RECEIVED_PARTITION) int partition) {
//        System.out.println("==============================");
//        System.out.println("Kitchen -> Partition " + partition + " : " + order);
//        System.out.println("==============================");

        System.out.println(
                "Thread = " + Thread.currentThread().getName()
                        + " Partition = " + partition
                        + " Order = " + order.getOrderId()
        );
//        throw new RuntimeException("Kitchen service is down!");

    }


}

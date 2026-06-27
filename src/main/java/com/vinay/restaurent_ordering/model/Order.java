package com.vinay.restaurent_ordering.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Order {
    private  Long orderId;
    private String customerName;
    private String item;
    private Integer quantity;
}

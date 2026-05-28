package com.example.store.dto;

import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OrderRequest {


    private String customerName;


    private String customerEmail;
    private List<OrderItemRequest> list;
}

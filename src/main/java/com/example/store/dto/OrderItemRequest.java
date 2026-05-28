package com.example.store.dto;

import lombok.*;
import org.antlr.v4.runtime.misc.NotNull;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderItemRequest {

    @NotNull
    private String productId;
    @NotNull
    private Integer quantity;
}

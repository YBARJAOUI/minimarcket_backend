package com.minimarket.dto;

import lombok.Data;

@Data
public class StockRequestDto {
    private Long productId;
    private Long marketId;
    private int quantity;
    private String aisleLocation; // "Rayon 3"
}
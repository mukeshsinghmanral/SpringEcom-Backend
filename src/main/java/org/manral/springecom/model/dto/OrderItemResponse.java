package org.manral.springecom.model.dto;

import lombok.Builder;

import java.math.BigDecimal;

@Builder
public record OrderItemResponse(
        String productName,
        int quantity,
        BigDecimal totalPrice
) {
}

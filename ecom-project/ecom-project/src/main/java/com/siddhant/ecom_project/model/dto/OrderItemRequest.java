package com.siddhant.ecom_project.model.dto;

public record OrderItemRequest(
        int productId,
        int quantity
) {}

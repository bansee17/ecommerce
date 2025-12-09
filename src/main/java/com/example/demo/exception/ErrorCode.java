package com.example.demo.exception;

import lombok.Getter;

@Getter
public enum ErrorCode {

    ITEM_NOT_FOUND("Item not found"),
    CATEGORY_NOT_FOUND("Category not found"),
    ORDER_NOT_FOUND("Order not found"),
    INVALID_REQUEST("Invalid request"),
    VALIDATION_ERROR("Validation error"),
    INTERNAL_SERVER_ERROR("Internal server error");

    private final String message;

    ErrorCode(String message) {
        this.message = message;
    }
}
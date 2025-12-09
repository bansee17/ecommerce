//package com.example.demo.exception;
//
//import com.example.demo.category.CategoryNotFoundException;
//import com.example.demo.item.ItemNotFoundException;
//import com.example.demo.order.OrderNotFoundException;
//import jakarta.servlet.http.HttpServletRequest;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.ControllerAdvice;
//import org.springframework.web.bind.annotation.ExceptionHandler;
//
//import java.time.LocalDateTime;
//
//@ControllerAdvice
//public class GlobalExceptionHandler {
//
//    private ResponseEntity<ErrorResponse> buildResponse(HttpStatus status, ErrorCode errorCode, HttpServletRequest request) {
//        ErrorResponse response = ErrorResponse.builder()
//                .timestamp(LocalDateTime.now())
//                .status(status.value())
//                .errorCode(errorCode)
//                .message(errorCode.getMessage())
//                .build();
//
//        return new ResponseEntity<>(response, status);
//    }
//
//    @ExceptionHandler(ItemNotFoundException.class)
//    public ResponseEntity<ErrorResponse> handleItemNotFound(ItemNotFoundException ex, HttpServletRequest request) {
//        return buildResponse(HttpStatus.NOT_FOUND, ErrorCode.ITEM_NOT_FOUND, request);
//    }
//
//    @ExceptionHandler(CategoryNotFoundException.class)
//    public ResponseEntity<ErrorResponse> handleCategoryNotFound(CategoryNotFoundException ex, HttpServletRequest request) {
//        return buildResponse(HttpStatus.NOT_FOUND, ErrorCode.CATEGORY_NOT_FOUND, request);
//    }
//
//    @ExceptionHandler(OrderNotFoundException.class)
//    public ResponseEntity<ErrorResponse> handleOrderNotFound(OrderNotFoundException ex, HttpServletRequest request) {
//        return buildResponse(HttpStatus.NOT_FOUND, ErrorCode.ORDER_NOT_FOUND, request);
//    }
//
//    @ExceptionHandler(Exception.class)
//    public ResponseEntity<ErrorResponse> handleDefault(Exception ex, HttpServletRequest request) {
//        return buildResponse(HttpStatus.INTERNAL_SERVER_ERROR, ErrorCode.INTERNAL_SERVER_ERROR, request);
//    }
//}
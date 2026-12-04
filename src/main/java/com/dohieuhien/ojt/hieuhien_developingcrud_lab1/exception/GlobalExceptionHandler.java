package com.dohieuhien.ojt.hieuhien_developingcrud_lab1.exception;

import feign.FeignException;
import feign.RetryableException;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(FeignException.class)
    public ResponseEntity<String> handleFeign(FeignException ex) {
        String upstream = ex.contentUTF8();
        if (ex.status() >= 400 && ex.status() < 500 && upstream != null && !upstream.isBlank()) {
            return ResponseEntity.status(ex.status())
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(upstream);
        }
        HttpStatus status = ex.status() == 404 ? HttpStatus.NOT_FOUND : HttpStatus.BAD_GATEWAY;
        return ResponseEntity.status(status)
                .contentType(MediaType.APPLICATION_JSON)
                .body("{\"message\":\"Dịch vụ training-sport lỗi hoặc không phản hồi\"}");
    }

    @ExceptionHandler(RetryableException.class)
    public ResponseEntity<Map<String, Object>> handleDown(RetryableException ex) {
        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
                .body(Map.of("message", "Không kết nối được training-sport (chưa chạy hoặc timeout)"));
    }
}

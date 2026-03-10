package com.one.devassists_ai.models;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record ApiResponse<T> (
        int status,
        String message,
        T data,
        String errorData,
        LocalDateTime timestamp
){
    public static <T> ApiResponse<T> success(T data){
        return new ApiResponse<T>(HttpStatus.OK.value(),
                "Success",
                data,
                null,
                LocalDateTime.now());
    }

    public static <T> ApiResponse<T> success(T data, String message){
        return new ApiResponse<>(
                HttpStatus.OK.value(),
                message,
                data,
                null,
                LocalDateTime.now()
        );
    }

    public static <T> ApiResponse<T> created(T data){
        return new ApiResponse<>(
                HttpStatus.CREATED.value(),
                "Resource created successfully",
                data,
                null,
                LocalDateTime.now()
        );
    }

    public static <T> ApiResponse<T> noContent(){
        return new ApiResponse<>(
                HttpStatus.NO_CONTENT.value(),
                "No content",
                null,
                null,
                LocalDateTime.now()
        );
    }

    public static <T> ApiResponse<T> error(HttpStatus status, String message, String errorCode){
        return new ApiResponse<>(
                status.value(),
                message,
                null,
                errorCode,
                LocalDateTime.now()
        );
    }

    public static <T> ApiResponse<T> error(HttpStatus status, String message) {
        return error(status, message, status.name());
    }
}

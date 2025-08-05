package com.example.identityservice.enums;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.experimental.FieldDefaults;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;

@FieldDefaults(level = AccessLevel.PRIVATE)
@Getter
public enum ErrorCode {
    UNCATEGORIZED(9999, "Uncategorized error", HttpStatus.INTERNAL_SERVER_ERROR),
    INVALID_KEY(8888, "Invalid message key", HttpStatus.BAD_REQUEST),
    CREATE_SUCCESS(200, null, HttpStatus.CREATED),
    USERNAME_INVALID(1001,"Username must be at least 5 characters", HttpStatus.BAD_REQUEST),
    PASSWORD_INVALID(1002, "Password must be at least 8 characters",HttpStatus.BAD_REQUEST),
    USER_EXITED(1003, "User exitsd!", HttpStatus.INTERNAL_SERVER_ERROR),
    USER_NOT_EXITED(1004, "User not exits!", HttpStatus.NOT_FOUND),
    UNAUTHENTICATED(1005,"Unauthenticated", HttpStatus.UNAUTHORIZED),
    ACCESSDENIED(1006,"Access denied", HttpStatus.FORBIDDEN),
    INVALID_DOB(1007,"Invalid date of birth", HttpStatus.BAD_REQUEST),
    ;

    ErrorCode(int code, String message, HttpStatusCode statusCode) {
        this.code = code;
        this.message = message;
        this.statusCode = statusCode;
    }

    int code;
    String message;
    HttpStatusCode statusCode;
    public int getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }
}

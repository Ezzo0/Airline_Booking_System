package com.ams.user_service.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class SystemAdminSignupException extends RuntimeException {

    public SystemAdminSignupException(String message) {
        super(message);
    }
}

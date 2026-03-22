package com.dhanux.borrowservice.exception;

import com.dhanux.borrowservice.response.Response;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 19/03/2026 12:29
 * @ProjectDetails borrow-service
 */

@RestControllerAdvice
public class GlobalExceptionHandler extends RuntimeException {
    @ExceptionHandler(BorrowException.class)
    public Response<BorrowException> handleBorrowException (BorrowException ex) {
        return new Response<>(ex.getMessage(), null, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(RuntimeException.class)
    public Response<RuntimeException> handleRuntimeException (RuntimeException ex) {
        return new Response<>(ex.getMessage(), null, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}

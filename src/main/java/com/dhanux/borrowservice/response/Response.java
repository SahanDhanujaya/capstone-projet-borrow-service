package com.dhanux.borrowservice.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 19/03/2026 12:30
 * @ProjectDetails borrow-service
 */

@AllArgsConstructor
@NoArgsConstructor
@Data
public class Response <T> {
    private String message;
    private T borrow;
    private HttpStatus status;
}

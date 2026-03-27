package com.dhanux.borrowservice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 19/03/2026 12:28
 * @ProjectDetails borrow-service
 */
@AllArgsConstructor
@NoArgsConstructor
@Data
public class BorrowDto {
    private String id;
    private String toolId;
    private int userId;
    private String status;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private double totalCost;
}

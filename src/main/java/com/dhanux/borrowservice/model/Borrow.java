package com.dhanux.borrowservice.model;

import com.dhanux.borrowservice.status.Status;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 19/03/2026 12:29
 * @ProjectDetails borrow-service
 */

@AllArgsConstructor
@NoArgsConstructor
@Data
@Document(collection = "borrows")
public class Borrow {
    @Id
    private String id;
    private String toolId;
    private int userId;
    private String status;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private double totalCost;
    @CreatedDate
    private LocalDateTime createdAt;
    @LastModifiedDate
    private LocalDateTime updatedAt;
}

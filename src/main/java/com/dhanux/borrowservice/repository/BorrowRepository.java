package com.dhanux.borrowservice.repository;

import com.dhanux.borrowservice.model.Borrow;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 19/03/2026 12:29
 * @ProjectDetails borrow-service
 */
public interface BorrowRepository extends MongoRepository<Borrow, String> {
    List<Borrow> findByUserId(int userId);
}

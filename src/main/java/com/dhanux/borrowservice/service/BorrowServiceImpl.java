package com.dhanux.borrowservice.service;

import com.dhanux.borrowservice.model.Borrow;
import com.dhanux.borrowservice.repository.BorrowRepository;
import com.dhanux.borrowservice.status.Status;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 19/03/2026 12:30
 * @ProjectDetails borrow-service
 */

@Service
@RequiredArgsConstructor
public class BorrowServiceImpl implements BorrowService {
    private final BorrowRepository borrowRepository;


    @Override
    public Borrow borrowTool(Borrow borrow) {
        borrow.setStatus(Status.PENDING);
        borrow.setCreatedAt(LocalDateTime.now());
        borrow.setUpdatedAt(LocalDateTime.now());
        return borrowRepository.save(borrow);
    }

    @Override
    public List<Borrow> getAllHistory() {
        return borrowRepository.findAll();
    }

    @Override
    public List<Borrow> getHistoryForSpecificUser(int userId) {
        return borrowRepository.findByUserId(userId);
    }

    @Override
    public Borrow updateRequest(String id, Status status) {
        return borrowRepository.findById(id).map(existingBorrow -> {
            existingBorrow.setStatus(status);
            existingBorrow.setUpdatedAt(LocalDateTime.now());
            return borrowRepository.save(existingBorrow);
        }).orElse(null);
    }
}

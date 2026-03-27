package com.dhanux.borrowservice.controller;

import com.dhanux.borrowservice.dto.BorrowDto;
import com.dhanux.borrowservice.model.Borrow;
import com.dhanux.borrowservice.response.Response;
import com.dhanux.borrowservice.service.BorrowService;
import com.dhanux.borrowservice.status.Status;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 19/03/2026 13:15
 * @ProjectDetails borrow-service
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/borrows")
public class BorrowController {

    private final BorrowService borrowService;
    private final ModelMapper modelMapper;

    @PostMapping
    public ResponseEntity<Response<BorrowDto>> createBorrowRequest(@RequestBody @Valid BorrowDto borrow) {
        Borrow savedBorrow = borrowService.borrowTool(modelMapper.map(borrow, Borrow.class));
        return ResponseEntity.status(HttpStatus.CREATED).body(
                new Response<>("Borrow request created successfully!", modelMapper.map(savedBorrow, BorrowDto.class), HttpStatus.CREATED)
        );
    }

    @GetMapping
    public ResponseEntity<Response<List<BorrowDto>>> getAllBorrowHistory() {
        List<Borrow> history = borrowService.getAllHistory();
        List<BorrowDto> borrowDtos = history.stream()
                .map(user -> modelMapper.map(user, BorrowDto.class))
                .toList();
        return ResponseEntity.ok(
                new Response<>("Full history retrieved!", borrowDtos, HttpStatus.OK)
        );
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<Response<List<BorrowDto>>> getHistoryByUserId(@PathVariable int userId) {
        List<Borrow> userHistory = borrowService.getHistoryForSpecificUser(userId);
        List<BorrowDto> borrowDtos = userHistory.stream()
                .map(user -> modelMapper.map(user, BorrowDto.class))
                .toList();
        return ResponseEntity.ok(
                new Response<>("History for user " + userId + " retrieved!", borrowDtos, HttpStatus.OK)
        );
    }


    @PatchMapping("/{id}/status")
    public ResponseEntity<Response<Borrow>> updateBorrowStatus(
            @PathVariable String id,
            @RequestParam String status) {

        Borrow updated = borrowService.updateRequest(id, status);
        if (updated != null) {
            return ResponseEntity.ok(
                    new Response<>("Status updated to " + status + "!", updated, HttpStatus.OK)
            );
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                new Response<>("Borrow record with ID " + id + " not found!", null, HttpStatus.NOT_FOUND)
        );
    }
}
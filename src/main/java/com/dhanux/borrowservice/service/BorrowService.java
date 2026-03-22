package com.dhanux.borrowservice.service;

import com.dhanux.borrowservice.model.Borrow;
import com.dhanux.borrowservice.status.Status;

import java.util.*;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 19/03/2026 12:30
 * @ProjectDetails borrow-service
 */
public interface BorrowService {
    Borrow borrowTool (Borrow borrow);
    List<Borrow> getAllHistory ();
    List<Borrow> getHistoryForSpecificUser (int userId);
    Borrow updateRequest (String id, Status status);
}

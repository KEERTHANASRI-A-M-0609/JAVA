package com.example.returnrefundmanager.repository;

import com.example.returnrefundmanager.model.ReturnRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface ReturnRepository extends JpaRepository<ReturnRequest, Long> {

    // Find requests by status
    List<ReturnRequest> findByStatus(String status);

    // Find requests by customer
    List<ReturnRequest> findByCustomerId(Long customerId);

    // Search requests by product name or reason - FIXED METHOD
    @Query("SELECT r FROM ReturnRequest r WHERE LOWER(r.productName) LIKE LOWER(CONCAT('%', :query, '%')) OR LOWER(r.reason) LIKE LOWER(CONCAT('%', :query, '%'))")
    List<ReturnRequest> findByProductNameOrReasonContainingIgnoreCase(@Param("query") String query);

    // Count requests by status
    long countByStatus(String status);

    List<ReturnRequest> findByProductNameContainingIgnoreCaseOrReasonContainingIgnoreCase(String query, String query1);
}
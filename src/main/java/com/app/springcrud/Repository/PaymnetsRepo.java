package com.app.springcrud.Repository;

import com.app.springcrud.Entities.Payments;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface PaymnetsRepo extends JpaRepository<Payments, Long> {
    @Query("SELECT p.employee.id FROM Payments p WHERE p.id = :paymentId")
    Long getEmployeeId(@Param("paymentId") Long paymentId);



}

package com.app.springcrud.Entities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.math.BigDecimal;
import java.util.List;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
public class Payments {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String employeeName;
    private BigDecimal totalAmount;
    private BigDecimal pendingAmount;
    @OneToOne
    @JoinColumn(name = "employee_id", unique = true)
    private Employee employee;

    @ManyToOne
    @JoinColumn(name = "receiver_id")
    private Receiver receiver;

    public boolean equalAmount(Payments payments) {
        if(payments.getTotalAmount().compareTo(payments.getPendingAmount()) == 0) {
            return true;
        }
        return false;
    }
}

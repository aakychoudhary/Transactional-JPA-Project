package com.nic.flight_payment_example.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "Payment_Info")
public class PaymentInfo {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String paymentId;
    private String accountNo;
    private  double amount;
    private String cardType;
    private Long passengerId;

}

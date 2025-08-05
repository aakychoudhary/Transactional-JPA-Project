package com.nic.flight_payment_example.repository;

import com.nic.flight_payment_example.entity.PaymentInfo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Payment_Info_Repository extends JpaRepository<PaymentInfo,String> {
}

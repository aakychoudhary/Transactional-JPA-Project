package com.nic.flight_payment_example.dto;

import com.nic.flight_payment_example.entity.PassengerInfo;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class BookingAcknowledgement {

    private String status;
    private double totalFare;
    private String pnrNo;

    private PassengerInfo passengerInfo;
}

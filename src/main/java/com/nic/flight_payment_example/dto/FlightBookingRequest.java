package com.nic.flight_payment_example.dto;

import com.nic.flight_payment_example.entity.PassengerInfo;
import com.nic.flight_payment_example.entity.PaymentInfo;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor



public class FlightBookingRequest {

    private PassengerInfo passengerInfo;
    private PaymentInfo paymentInfo;

}

package com.nic.flight_payment_example.service;

import com.nic.flight_payment_example.dto.BookingAcknowledgement;
import com.nic.flight_payment_example.dto.FlightBookingRequest;
import com.nic.flight_payment_example.entity.PassengerInfo;
import com.nic.flight_payment_example.entity.PaymentInfo;
import com.nic.flight_payment_example.repository.PassengerInfoRepository;
import com.nic.flight_payment_example.repository.Payment_Info_Repository;
import com.nic.flight_payment_example.utils.PayementUtils;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class FlightBookingService {
    @Autowired
    private PassengerInfoRepository passengerInfoRepository;

    @Autowired
    private Payment_Info_Repository paymentInfoRepository;


    @Transactional
    public BookingAcknowledgement bookFlightTicket(FlightBookingRequest request){


     //   BookingAcknowledgement acknowledgement=null;

        PassengerInfo passengerInfo=request.getPassengerInfo();
        passengerInfo=passengerInfoRepository.save(passengerInfo);


        PaymentInfo paymentInfo=request.getPaymentInfo();

    //Getting exception when paid amount is greater than my account
        PayementUtils.validateCreditLimit(paymentInfo.getAccountNo(),passengerInfo.getFare());

        paymentInfo.setAmount(passengerInfo.getFare());


      //  call payment repository an ave data
        paymentInfoRepository.save(paymentInfo);
        String pnr = UUID.randomUUID().toString();

        return new BookingAcknowledgement(
                "Success",
                passengerInfo.getFare(),
                pnr,
                passengerInfo
        );
    }

}

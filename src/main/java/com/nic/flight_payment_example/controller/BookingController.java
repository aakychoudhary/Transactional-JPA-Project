package com.nic.flight_payment_example.controller;


import com.nic.flight_payment_example.dto.BookingAcknowledgement;
import com.nic.flight_payment_example.dto.FlightBookingRequest;
import com.nic.flight_payment_example.service.FlightBookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/flight")
public class BookingController {

    @Autowired
    private FlightBookingService bookingService;

    @PostMapping("/book")
    public BookingAcknowledgement bookFlight(@RequestBody FlightBookingRequest request) {
        return bookingService.bookFlightTicket(request);
    }
}


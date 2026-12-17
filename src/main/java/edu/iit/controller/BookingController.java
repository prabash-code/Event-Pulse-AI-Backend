package edu.iit.controller;
import org.springframework.web.bind.annotation.*;

import java.io.StringBufferInputStream;

@RestController
public class BookingController {
    @GetMapping
    public String getAllBookings() {
        return "";
    }

    @GetMapping
    public String getBookingById(@PathVariable int id) {

    }
    @PostMapping
    public void createBooking(){}
}
@PutMapping
public void updateBooking(){}

@DeleteMapping
public  void deleteMappling(){

}
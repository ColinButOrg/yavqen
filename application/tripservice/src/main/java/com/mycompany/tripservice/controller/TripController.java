package com.mycompany.tripservice.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.mycompany.tripservice.service.TripService;
import org.springframework.beans.factory.annotation.Autowired;


@RestController
@RequestMapping("/api/v1/trips")
public class TripController {

    @Autowired
    private TripService tripService;

    @GetMapping
    public String getTrips() {
        return tripService.getTrips();
    }
}

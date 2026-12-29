package com.mycompany.tripservice.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mycompany.tripservice.repository.TripRepository;
import com.mycompany.tripservice.model.Trip;
import java.util.stream.Collectors;

@Service
public class TripServiceImpl implements TripService {

    @Autowired
    private TripRepository tripRepository;

    @Override
    public String getTrips() {
        return tripRepository.findAll().stream().map(Trip::toString).collect(Collectors.joining(", "));
    }
}

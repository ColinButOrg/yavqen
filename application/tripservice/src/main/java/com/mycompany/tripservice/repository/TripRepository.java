package com.mycompany.tripservice.repository;

import java.util.List;

import com.mycompany.tripservice.model.Trip;

public interface TripRepository {
    List<Trip> findAll();
    Trip findById(String id);
    Trip save(Trip trip);
    void deleteById(String id);
}
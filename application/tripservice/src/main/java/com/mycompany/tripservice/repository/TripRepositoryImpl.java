package com.mycompany.tripservice.repository;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.mycompany.tripservice.model.Trip;

@Repository
public class TripRepositoryImpl implements TripRepository {

    @Override
    public List<Trip> findAll() {
        return Arrays.asList(
            new Trip("1", "Trip 1", "Description 1", "Destination 1", "2026-01-01", "2026-01-02"),
            new Trip("2", "Trip 2", "Description 2", "Destination 2", "2026-01-03", "2026-01-04"),
            new Trip("3", "Trip 3", "Description 3", "Destination 3", "2026-01-05", "2026-01-06")
        );
    }

    @Override
    public Trip findById(String id) {
        throw new UnsupportedOperationException("Not implemented");
    }

    @Override
    public Trip save(Trip trip) {
        throw new UnsupportedOperationException("Not implemented");
    }

    @Override
    public void deleteById(String id) {
        throw new UnsupportedOperationException("Not implemented");
    }
}
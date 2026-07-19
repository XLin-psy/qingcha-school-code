package com.example.doctor.service;

import com.example.doctor.entity.SalesLocation;
import java.util.List;

public interface SalesLocationService {
    List<SalesLocation> getAllLocations();
    List<SalesLocation> getLocationsNearby(Double longitude, Double latitude, Double radius);
    void saveLocation(SalesLocation location);
    SalesLocation findById(Long id);
    List<SalesLocation> findAllLocations();
}
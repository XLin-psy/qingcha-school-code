package com.example.doctor.service.impl;

import com.example.doctor.entity.SalesLocation;
import com.example.doctor.mapper.SalesLocationMapper;
import com.example.doctor.service.SalesLocationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class SalesLocationServiceImpl implements SalesLocationService {

    @Autowired
    private SalesLocationMapper locationMapper;

    @Override
    public List<SalesLocation> getAllLocations() {
        return locationMapper.selectAll();
    }

    @Override
    public List<SalesLocation> getLocationsNearby(Double longitude, Double latitude, Double radius) {
        return locationMapper.selectNearby(longitude, latitude, radius);
    }

    @Override
    public void saveLocation(SalesLocation location) {
        if (location.getId() == null) {
            locationMapper.insert(location);
        } else {
            locationMapper.update(location);
        }
    }

    @Override
    public SalesLocation findById(Long id) {
        return locationMapper.findById(id);
    }

    @Override
    public List<SalesLocation> findAllLocations() {
        return locationMapper.findAll();
    }
}
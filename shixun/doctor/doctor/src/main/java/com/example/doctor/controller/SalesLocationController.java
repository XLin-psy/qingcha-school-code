package com.example.doctor.controller;

import com.example.doctor.entity.SalesLocation;
import com.example.doctor.service.impl.SalesLocationServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/locations")
public class SalesLocationController {

    @Autowired
    private SalesLocationServiceImpl locationService;

    @PostMapping
    public void createLocation(@RequestBody SalesLocation location) {
        locationService.saveLocation(location);
    }

    @GetMapping("/{id}")
    public SalesLocation getLocationById(@PathVariable Long id) {
        return locationService.findById(id);
    }

    @GetMapping
    public List<SalesLocation> getAllLocations() {
        return locationService.findAllLocations();
    }
}
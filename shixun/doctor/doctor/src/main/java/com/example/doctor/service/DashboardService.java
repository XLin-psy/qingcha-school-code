package com.example.doctor.service;

import com.example.doctor.dto.DashboardStatsDTO;

public interface DashboardService {
    DashboardStatsDTO getSystemStatistics();
}
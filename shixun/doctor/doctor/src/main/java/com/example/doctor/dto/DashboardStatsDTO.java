package com.example.doctor.dto;

import lombok.Data;

@Data
public class DashboardStatsDTO {
    private int totalDoctors;
    private int totalMedicines;
    private int totalCompanies;
    private int totalPolicies;
}
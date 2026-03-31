package com.dpi.dpi_analyzer.controller;

import com.dpi.dpi_analyzer.dto.DashboardStats;
import com.dpi.dpi_analyzer.service.StatsService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/stats")
@RequiredArgsConstructor
public class StatsController {

    private final StatsService statsService;

    @GetMapping("/dashboard")
    public DashboardStats getDashboard() {

        return statsService.getDashboardStats();
    }
    @GetMapping("/app-breakdown")
    public Map<String, Long> appBreakdown() {
        return statsService.getAppBreakdown();
    }
}

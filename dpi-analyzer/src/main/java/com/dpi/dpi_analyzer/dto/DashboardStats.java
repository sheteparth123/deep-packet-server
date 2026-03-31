package com.dpi.dpi_analyzer.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class DashboardStats {

    private long totalPackets;
    private long youtubeTraffic;
    private long facebookTraffic;
    private long googleTraffic;
    private long netflixTraffic;
}
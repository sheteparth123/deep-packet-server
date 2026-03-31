package com.dpi.dpi_analyzer.service;

import com.dpi.dpi_analyzer.dto.DashboardStats;
import com.dpi.dpi_analyzer.repository.PacketAnalysisRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class StatsService {

    private final PacketAnalysisRepository repository;

    public DashboardStats getDashboardStats() {

        long totalPackets = repository.count();

        long youtube = repository.countByApplication("YOUTUBE");
        long facebook = repository.countByApplication("FACEBOOK");
        long google = repository.countByApplication("GOOGLE");
        long netflix = repository.countByApplication("NETFLIX");

        return new DashboardStats(
                totalPackets,
                youtube,
                facebook,
                google,
                netflix
        );
    }
    public Map<String, Long> getAppBreakdown() {

        List<Object[]> results = repository.countPacketsByApplication();

        Map<String, Long> stats = new HashMap<>();

        for (Object[] row : results) {
            String app = (String) row[0];
            Long count = (Long) row[1];

            stats.put(app, count);
        }

        return stats;
    }
}
package com.dpi.dpi_analyzer.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AnalysisSummary {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long pcapFileId;

    private int totalPackets;

    private int totalFlows;

    private int blockedPackets;

    private int youtubeTraffic;

    private int facebookTraffic;

    private int netflixTraffic;
}
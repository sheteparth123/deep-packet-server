package com.dpi.dpi_analyzer.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PacketAnalysis {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long pcapFileId;

    private String srcIp;
    private String dstIp;

    private Integer srcPort;
    private Integer dstPort;

    private String protocol;

    private String domain;

    private String application;

    private boolean blocked;

    private String blockReason;
}
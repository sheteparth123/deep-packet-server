package com.dpi.dpi_analyzer.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PcapFile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String filename;

    private long fileSize;

    private String status;
    // UPLOADED, PROCESSING, COMPLETED, FAILED

    private int totalPackets;

    private LocalDateTime uploadedAt;
}
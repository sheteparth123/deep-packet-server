package com.dpi.dpi_analyzer.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class PacketInfo {

    private String srcIp;
    private String dstIp;

    private int srcPort;
    private int dstPort;

    private String domain;
    private String application;
}
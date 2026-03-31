package com.dpi.dpi_analyzer.engine;



import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;

@Getter
@AllArgsConstructor
@EqualsAndHashCode
public class FlowKey {

    private String srcIp;
    private String dstIp;
    private int srcPort;
    private int dstPort;
    private String protocol;
}
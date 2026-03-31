package com.dpi.dpi_analyzer.parser;

public class EthernetParser {

    public int parse(byte[] packet) {

        int etherType =
                ((packet[12] & 0xFF) << 8) |
                        (packet[13] & 0xFF);

        return etherType;
    }
}
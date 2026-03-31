
package com.dpi.dpi_analyzer.parser;

public class TransportParser {

    public int getSourcePort(byte[] packet, int ipHeaderLength) {

        int start = 14 + ipHeaderLength;

        return ((packet[start] & 0xFF) << 8) |
                (packet[start + 1] & 0xFF);
    }

    public int getDestinationPort(byte[] packet, int ipHeaderLength) {

        int start = 14 + ipHeaderLength;

        return ((packet[start + 2] & 0xFF) << 8) |
                (packet[start + 3] & 0xFF);
    }

}
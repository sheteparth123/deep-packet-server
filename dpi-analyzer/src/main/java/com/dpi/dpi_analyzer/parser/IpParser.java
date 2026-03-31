package com.dpi.dpi_analyzer.parser;

public class IpParser {

    public String getSourceIp(byte[] packet) {

        int start = 14;

        return (packet[start + 12] & 0xFF) + "." +
                (packet[start + 13] & 0xFF) + "." +
                (packet[start + 14] & 0xFF) + "." +
                (packet[start + 15] & 0xFF);
    }

    public String getDestinationIp(byte[] packet) {

        int start = 14;

        return (packet[start + 16] & 0xFF) + "." +
                (packet[start + 17] & 0xFF) + "." +
                (packet[start + 18] & 0xFF) + "." +
                (packet[start + 19] & 0xFF);
    }

}

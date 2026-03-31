package com.dpi.dpi_analyzer.engine;

import org.springframework.stereotype.Component;

@Component
public class HttpParser {

    public String extractHost(byte[] payload) {

        try {

            String data = new String(payload);

            String[] lines = data.split("\r\n");

            for (String line : lines) {

                if (line.startsWith("Host:")) {

                    return line.substring(5).trim();

                }

            }

        } catch (Exception e) {

            return null;

        }

        return null;
    }
}
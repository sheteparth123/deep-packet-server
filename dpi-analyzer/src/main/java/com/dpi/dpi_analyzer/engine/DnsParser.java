package com.dpi.dpi_analyzer.engine;

import org.springframework.stereotype.Component;

@Component
public class DnsParser {

    public String extractDomain(byte[] payload) {

        try {

            int index = 12; // DNS header is 12 bytes

            StringBuilder domain = new StringBuilder();

            while (index < payload.length) {

                int len = payload[index] & 0xFF;

                if (len == 0) break;

                index++;

                if (domain.length() > 0) {
                    domain.append(".");
                }

                for (int i = 0; i < len; i++) {
                    domain.append((char) payload[index + i]);
                }

                index += len;
            }

            return domain.toString();

        } catch (Exception e) {

            return null;
        }
    }
}
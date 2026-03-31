package com.dpi.dpi_analyzer.engine;

import org.springframework.stereotype.Component;

@Component
public class TlsParser {

    public String extractSNI(byte[] payload) {

        try {

            for (int i = 0; i < payload.length - 9; i++) {

                if (payload[i] == 0x00 && payload[i + 1] == 0x00) {

                    int len = payload[i + 2] & 0xFF;

                    if (len > 0 && i + 3 + len <= payload.length) {

                        byte[] domain = new byte[len];

                        System.arraycopy(payload, i + 3, domain, 0, len);

                        String host = new String(domain);

                        // basic validation
                        if (host.contains(".")) {
                            return host;
                        }
                    }
                }
            }

        } catch (Exception e) {
            return null;
        }

        return null;
    }
}
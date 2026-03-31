package com.dpi.dpi_analyzer.engine;

import org.springframework.stereotype.Component;

@Component
public class TrafficClassifier {

    public String classify(String domain) {

        if (domain == null)
            return "UNKNOWN";

        domain = domain.toLowerCase();

        if (domain.contains("youtube"))
            return "YOUTUBE";

        if (domain.contains("facebook"))
            return "FACEBOOK";

        if (domain.contains("google"))
            return "GOOGLE";

        if (domain.contains("netflix"))
            return "NETFLIX";

        return "OTHER";
    }
}
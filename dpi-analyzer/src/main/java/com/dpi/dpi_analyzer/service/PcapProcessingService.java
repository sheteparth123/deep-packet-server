package com.dpi.dpi_analyzer.service;

import com.dpi.dpi_analyzer.parser.PcapParser;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PcapProcessingService {

    private final PcapParser parser;
    @Async
    public void processFile(Long pcapId, String filePath) {

        try {

            parser.parse(pcapId, filePath);

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

}
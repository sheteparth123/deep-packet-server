package com.dpi.dpi_analyzer.parser;

import com.dpi.dpi_analyzer.engine.PacketProcessor;
import com.dpi.dpi_analyzer.entity.PacketAnalysis;
import com.dpi.dpi_analyzer.repository.PacketAnalysisRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;

@Component
@RequiredArgsConstructor
public class PcapParser {

    private final PacketProcessor processor;
    private final PacketAnalysisRepository repository;

    public void parse(Long pcapId, String filePath) throws Exception {

        FileInputStream fis = new FileInputStream(filePath);

        byte[] globalHeader = new byte[24];
        fis.read(globalHeader);

        byte[] packetHeader = new byte[16];

        List<PacketAnalysis> batch = new ArrayList<>();

        while (fis.read(packetHeader) == 16) {

            int capturedLength =
                    ((packetHeader[8] & 0xFF)) |
                            ((packetHeader[9] & 0xFF) << 8) |
                            ((packetHeader[10] & 0xFF) << 16) |
                            ((packetHeader[11] & 0xFF) << 24);

// Safety check to prevent memory errors
            if (capturedLength <= 0 || capturedLength > 65535) {
                continue;
            }

            byte[] packetData = new byte[capturedLength];
            fis.read(packetData);

//            // TEMP parsing example
//            String srcIp = "192.168.1.10";
//            String dstIp = "8.8.8.8";
//            int srcPort = 50000;
//            int dstPort = 443;
            int ethernetHeaderLength = 14;

            if (packetData.length < ethernetHeaderLength + 20) {
                continue;
            }

            int ipStart = ethernetHeaderLength;

            int versionIhl = packetData[ipStart] & 0xFF;
            int ipHeaderLength = (versionIhl & 0x0F) * 4;

            if (ipHeaderLength < 20) {
                continue;
            }

            if (packetData.length < ipStart + ipHeaderLength) {
                continue;
            }

            int protocol = packetData[ipStart + 9] & 0xFF;

            String srcIp =
                    (packetData[ipStart + 12] & 0xFF) + "." +
                            (packetData[ipStart + 13] & 0xFF) + "." +
                            (packetData[ipStart + 14] & 0xFF) + "." +
                            (packetData[ipStart + 15] & 0xFF);

            String dstIp =
                    (packetData[ipStart + 16] & 0xFF) + "." +
                            (packetData[ipStart + 17] & 0xFF) + "." +
                            (packetData[ipStart + 18] & 0xFF) + "." +
                            (packetData[ipStart + 19] & 0xFF);

            int transportStart = ipStart + ipHeaderLength;

            if (packetData.length < transportStart + 4) {
                continue;
            }

            int srcPort = 0;
            int dstPort = 0;
            String protocolName = "OTHER";

            if (protocol == 6) {

                protocolName = "TCP";

                srcPort = ((packetData[transportStart] & 0xFF) << 8)
                        | (packetData[transportStart + 1] & 0xFF);

                dstPort = ((packetData[transportStart + 2] & 0xFF) << 8)
                        | (packetData[transportStart + 3] & 0xFF);

            } else if (protocol == 17) {

                protocolName = "UDP";

                srcPort = ((packetData[transportStart] & 0xFF) << 8)
                        | (packetData[transportStart + 1] & 0xFF);

                dstPort = ((packetData[transportStart + 2] & 0xFF) << 8)
                        | (packetData[transportStart + 3] & 0xFF);
            }

            int payloadStart = transportStart + 20;

            if (packetData.length <= payloadStart) {
                continue;
            }


            byte[] payload = new byte[packetData.length - payloadStart];
            System.arraycopy(packetData, payloadStart, payload, 0, payload.length);
            PacketAnalysis analysis =

                    processor.process(
                            pcapId,
                            payload,
                            srcIp,
                            dstIp,
                            srcPort,
                            dstPort,
                            protocolName
                    );

            batch.add(analysis);

            if (batch.size() >= 100) {

                repository.saveAll(batch);
                batch.clear();
            }
        }

        if (!batch.isEmpty()) {
            repository.saveAll(batch);
        }

        fis.close();
    }
}
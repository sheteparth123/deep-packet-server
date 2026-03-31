package com.dpi.dpi_analyzer.engine;
import com.dpi.dpi_analyzer.engine.*;
import com.dpi.dpi_analyzer.entity.PacketAnalysis;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
@RequiredArgsConstructor
public class PacketProcessor {

    private final HttpParser httpParser;
    private final TlsParser tlsParser;
    private final DnsParser dnsParser;
    private final RuleEngine ruleEngine;

    private final Map<FlowKey, Integer> flows = new ConcurrentHashMap<>();

    public PacketAnalysis process(
            Long pcapId,
            byte[] payload,
            String srcIp,
            String dstIp,
            int srcPort,
            int dstPort,
            String protocol) {

        FlowKey key = new FlowKey(srcIp, dstIp, srcPort, dstPort, protocol);
        flows.merge(key, 1, Integer::sum);

        String domain = null;

        if (dstPort == 80) {
            domain = httpParser.extractHost(payload);
        }
        else if (dstPort == 443) {
            domain = tlsParser.extractSNI(payload);
        }
        else if (dstPort == 53) {
            domain = dnsParser.extractDomain(payload);
        }

        String application = "OTHER";

        if (domain != null) {

            domain = domain.toLowerCase();

            if (domain.contains("youtube"))
                application = "YOUTUBE";
            else if (domain.contains("facebook"))
                application = "FACEBOOK";
            else if (domain.contains("google"))
                application = "GOOGLE";
            else if (domain.contains("netflix"))
                application = "NETFLIX";
        }

        String blockReason =
                ruleEngine.checkBlock(srcIp, dstIp, domain, application);

        boolean blocked = blockReason != null;

        return PacketAnalysis.builder()
                .pcapFileId(pcapId)
                .srcIp(srcIp)
                .dstIp(dstIp)
                .srcPort(srcPort)
                .dstPort(dstPort)
                .protocol(protocol)
                .domain(domain)
                .application(application)
                .blocked(blocked)
                .blockReason(blockReason)
                .build();
    }
}
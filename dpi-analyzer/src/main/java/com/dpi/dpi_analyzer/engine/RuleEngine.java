package com.dpi.dpi_analyzer.engine;

import com.dpi.dpi_analyzer.entity.BlockingRule;
import com.dpi.dpi_analyzer.repository.BlockingRuleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class RuleEngine {

    private final BlockingRuleRepository repository;

    public String checkBlock(String srcIp, String dstIp, String domain, String application) {

        List<BlockingRule> rules = repository.findByEnabledTrue();

        for (BlockingRule rule : rules) {

            if ("IP".equals(rule.getType())) {

                if (rule.getValue().equals(srcIp) || rule.getValue().equals(dstIp)) {
                    return "IP_RULE";
                }
            }

            if ("DOMAIN".equals(rule.getType()) && domain != null) {

                if (domain.contains(rule.getValue())) {
                    return "DOMAIN_RULE";
                }
            }

            if ("APPLICATION".equals(rule.getType())) {

                if (application.equals(rule.getValue())) {
                    return "APPLICATION_RULE";
                }
            }
        }

        return null;
    }
}
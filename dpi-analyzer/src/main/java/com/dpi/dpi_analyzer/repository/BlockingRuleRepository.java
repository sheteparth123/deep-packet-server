package com.dpi.dpi_analyzer.repository;

import com.dpi.dpi_analyzer.entity.BlockingRule;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BlockingRuleRepository extends JpaRepository<BlockingRule, Long> {

    List<BlockingRule> findByEnabledTrue();
}

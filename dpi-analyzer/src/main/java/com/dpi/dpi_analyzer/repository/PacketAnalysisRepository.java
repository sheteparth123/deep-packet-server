package com.dpi.dpi_analyzer.repository;

import com.dpi.dpi_analyzer.entity.PacketAnalysis;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface PacketAnalysisRepository
        extends JpaRepository<PacketAnalysis, Long> {

    Page<PacketAnalysis> findByPcapFileId(Long pcapFileId, Pageable pageable);
    long countByApplication(String application);
    @Query("SELECT p.application, COUNT(p) FROM PacketAnalysis p GROUP BY p.application")
    List<Object[]> countPacketsByApplication();
}
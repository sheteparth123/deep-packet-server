package com.dpi.dpi_analyzer.repository;

import com.dpi.dpi_analyzer.entity.PcapFile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PcapFileRepository extends JpaRepository<PcapFile, Long> {

}
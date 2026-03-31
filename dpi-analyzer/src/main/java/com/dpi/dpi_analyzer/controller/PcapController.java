package com.dpi.dpi_analyzer.controller;

import com.dpi.dpi_analyzer.entity.PacketAnalysis;
import com.dpi.dpi_analyzer.repository.PacketAnalysisRepository;
import com.dpi.dpi_analyzer.service.PcapService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/pcap")
@RequiredArgsConstructor
public class PcapController {

    private final PcapService pcapService;
    private final PacketAnalysisRepository packetAnalysisRepository;

    @GetMapping("/test")
    public String test() {
        return "API working";
    }

    @PostMapping("/upload")
    public ResponseEntity<Long> upload(@RequestParam("file") MultipartFile file) {

        Long id = pcapService.upload(file);

        return ResponseEntity.ok(id);
    }

    @GetMapping("/{id}/results")
    public Page<PacketAnalysis> results(
            @PathVariable Long id,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "100") int size) {

        return packetAnalysisRepository
                .findByPcapFileId(id, PageRequest.of(page, size));
    }
}
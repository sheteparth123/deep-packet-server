package com.dpi.dpi_analyzer.service;

import com.dpi.dpi_analyzer.entity.PcapFile;
import com.dpi.dpi_analyzer.repository.PcapFileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class PcapService {

    private final PcapFileRepository repository;
    private final PcapProcessingService processingService;

    public Long upload(MultipartFile file) {

        try {

            String uploadDir = System.getProperty("user.dir") + "/uploads/";

            File dir = new File(uploadDir);
            if (!dir.exists()) dir.mkdirs();

            String filePath = uploadDir + file.getOriginalFilename();

            file.transferTo(new File(filePath));

            PcapFile pcap = PcapFile.builder()
                    .filename(file.getOriginalFilename())
                    .fileSize(file.getSize())
                    .status("PROCESSING")
                    .totalPackets(0)
                    .uploadedAt(LocalDateTime.now())
                    .build();

            repository.save(pcap);

            processingService.processFile(pcap.getId(), filePath);

            return pcap.getId();

        } catch (Exception e) {
            throw new RuntimeException("File upload failed", e);
        }
    }
}
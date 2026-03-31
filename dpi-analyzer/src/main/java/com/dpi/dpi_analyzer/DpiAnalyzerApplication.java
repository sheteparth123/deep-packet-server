package com.dpi.dpi_analyzer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class DpiAnalyzerApplication {

	public static void main(String[] args) {
		SpringApplication.run(DpiAnalyzerApplication.class, args);
	}

}

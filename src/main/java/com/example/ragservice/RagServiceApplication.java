package com.example.ragservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

import com.example.ragservice.infra.config.HisDocument1Config;
import com.example.ragservice.infra.config.HisDocument2Config;
import com.example.ragservice.infra.config.MlopsDocumentConfig;

@SpringBootApplication(scanBasePackages = "com.example.ragservice")
@EnableConfigurationProperties({HisDocument1Config.class, HisDocument2Config.class, MlopsDocumentConfig.class})
public class RagServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(RagServiceApplication.class, args);
    }
}
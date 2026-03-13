package com.neil.cursortestspringboot.config;

import org.jodconverter.local.office.LocalOfficeManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class JodConverterConfig {

    @Bean(initMethod = "start", destroyMethod = "stop")
    public LocalOfficeManager officeManager() {
        return LocalOfficeManager.builder()
                .officeHome("D:/LibreOffice") // Linux 可不写
                .portNumbers(2002)
                .build();
    }
}

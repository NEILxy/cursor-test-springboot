package com.neil.cursortestspringboot.service.impl;

import com.neil.cursortestspringboot.service.OfficeService;
import org.jodconverter.local.LocalConverter;
import org.jodconverter.local.office.LocalOfficeManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.File;

@Service
public class OfficeServiceImpl implements OfficeService {

    @Autowired
    private LocalOfficeManager officeManager;

    @Override
    public void convertToPdf(String inputPath, String outputPath) throws Exception {
        LocalConverter.make(officeManager)
                .convert(new File(inputPath))
                .to(new File(outputPath))
                .execute();
    }
}

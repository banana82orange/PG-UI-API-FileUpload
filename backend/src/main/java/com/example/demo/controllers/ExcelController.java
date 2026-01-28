package com.example.demo.controllers;

import java.io.ByteArrayInputStream;
import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ByteArrayResource;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.api.FileType;
import com.example.demo.api.ResponseFormat;
import com.example.demo.services.excelService;
import com.example.demo.dto.ExcelResponseDTO;
import com.example.demo.dto.PassengerDTO;
import jakarta.validation.Valid;


@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api")
public class ExcelController {
    @Autowired
    private excelService excelService;

    @PostMapping("/upload")
    public ResponseEntity<?> getExcel(
        @RequestParam("flightno") String flightno,
        @RequestParam("file") MultipartFile file) {
        ExcelResponseDTO list = excelService.processExcel(file , flightno);
        return ResponseFormat.ok(list,"Success");
    }

    @PostMapping("/download")
    public ResponseEntity<?> downloadExcel(@Valid @RequestBody List<PassengerDTO> passengerDTOs) {

        ByteArrayInputStream stream = excelService.exportPassengersToExcel(passengerDTOs);
        byte[] bytes = stream.readAllBytes();
        Resource resource = new ByteArrayResource(bytes);
        return ResponseFormat.download(resource, "passenger", FileType.EXCEL);

    }

}

package com.example.demo.dto;

import java.util.ArrayList;
import java.util.List;

public class ExcelResponseDTO {
    public boolean hasError = false;
    public List<String> errorMessages = new ArrayList<>();
    public List<Passenger> data = new ArrayList<>();
}


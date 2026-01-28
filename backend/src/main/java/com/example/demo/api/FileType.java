package com.example.demo.api;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum FileType {
    PDF("application/pdf", "pdf"),
    EXCEL("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet", "xlsx"),
    CSV("text/csv", "csv"),
    ZIP("application/zip", "zip"),
    PNG("image/png", "png"),
    JPG("image/jpeg", "jpg");

    private final String mimeType;
    private final String extension;
}
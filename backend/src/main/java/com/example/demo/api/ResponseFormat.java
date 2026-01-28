package com.example.demo.api;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.ContentDisposition;
import java.nio.charset.StandardCharsets;

public class ResponseFormat {

    // --- JSON Responses ---
    public static <T> ResponseEntity<ApiResponse<T>> ok(T data, String message) {
        return ResponseEntity.ok(ApiResponse.success(data, message));
    }

    public static <T> ResponseEntity<ApiResponse<T>> created(T data, String message) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(data, message));
    }

    public static ResponseEntity<Void> noContent() {
        return ResponseEntity.noContent().build();
    }

    // --- File Responses (Type-Safe with Enum) ---

    // โหลดลงเครื่อง (Download)
    public static ResponseEntity<Resource> download(Resource resource, String fileName, FileType fileType) {
        String finalFileName = fileName.endsWith("." + fileType.getExtension())
                                ? fileName
                                : fileName + "." + fileType.getExtension();

        ContentDisposition contentDisposition = ContentDisposition.attachment()
                .filename(finalFileName, StandardCharsets.UTF_8)
                .build();

        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(fileType.getMimeType()))
                .header(HttpHeaders.CONTENT_DISPOSITION, contentDisposition.toString())
                .body(resource);
    }

    // แสดงผลบนหน้าจอ (Inline เช่น เปิด PDF หรือ รูปภาพ)
    public static ResponseEntity<Resource> display(Resource resource, FileType fileType) {
        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(fileType.getMimeType()))
                .header(HttpHeaders.CONTENT_DISPOSITION, ContentDisposition.inline().build().toString())
                .body(resource);
    }

    // --- Error Response (Manual) ---
    public static ResponseEntity<ApiResponse<Object>> error(HttpStatus status, String message) {
        return ResponseEntity.status(status).body(ApiResponse.error(message));
    }
}
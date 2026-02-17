package com.javaCoder.controller;


import com.javaCoder.entity.Biodata;
import com.javaCoder.service.BiodataDownloadService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/biodata/download")
@CrossOrigin("*")
public class BiodataDownloadController {

    private final BiodataDownloadService service;

    public BiodataDownloadController(BiodataDownloadService service) {
        this.service = service;
    }

    @GetMapping
    public Biodata getBiodata(@RequestParam String paymentId) {
        return service.getBiodataByPaymentId(paymentId);
    }

    @GetMapping("/txt")
    public ResponseEntity<byte[]> exportTxt(@RequestParam String paymentId) {

        String content = service.exportAsText(paymentId);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=biodata.txt")
                .contentType(MediaType.TEXT_PLAIN)
                .body(content.getBytes());
    }
}

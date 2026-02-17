package com.javaCoder.controller;

import java.io.IOException;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.javaCoder.entity.Biodata;
import com.javaCoder.service.BiodataService;

@RestController
@RequestMapping("/api/biodata")
@CrossOrigin("*")
public class BiodataController {

    private final BiodataService service;

    public BiodataController(BiodataService service) {
        this.service = service;
    }

    // ================= CREATE =================
    @PostMapping
    public ResponseEntity<Biodata> create(@RequestBody Biodata biodata) {
        return ResponseEntity.ok(service.create(biodata));
    }

    // ================= UPDATE (EDIT ALL FIELDS) =================
    @PutMapping("/{id}")
    public ResponseEntity<Biodata> update(
            @PathVariable Long id,
            @RequestBody Biodata biodata) {

        return ResponseEntity.ok(service.update(id, biodata));
    }

    // ================= UPLOAD / CHANGE PHOTO =================
    @PostMapping("/{id}/photo")
    public ResponseEntity<Biodata> uploadPhoto(
            @PathVariable Long id,
            @RequestParam("file") MultipartFile file) throws IOException {

        return ResponseEntity.ok(service.uploadPhoto(id, file));
    }

    // ================= DELETE PHOTO =================
    @DeleteMapping("/{id}/photo")
    public ResponseEntity<String> deletePhoto(@PathVariable Long id)
            throws IOException {

        service.deletePhoto(id);
        return ResponseEntity.ok("Profile photo removed");
    }
}

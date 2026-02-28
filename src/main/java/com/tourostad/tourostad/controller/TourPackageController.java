package com.tourostad.tourostad.controller;

import com.tourostad.tourostad.dto.TourPackageRequest;
import com.tourostad.tourostad.model.TourPackage;
import com.tourostad.tourostad.service.TourPackageService;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin/packages")
public class TourPackageController {

    private final TourPackageService tourPackageService;

    public TourPackageController(TourPackageService tourPackageService) {
        this.tourPackageService = tourPackageService;
    }

    @GetMapping
    public List<TourPackage> getAll() {
        return tourPackageService.getAll();
    }

    @GetMapping("/{id}")
    public TourPackage getById(@PathVariable Long id) {
        return tourPackageService.getById(id);
    }

    @PostMapping
    public ResponseEntity<TourPackage> create(@RequestBody TourPackageRequest request) {
        TourPackage created = tourPackageService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public TourPackage update(@PathVariable Long id, @RequestBody TourPackageRequest request) {
        return tourPackageService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        tourPackageService.delete(id);
        return ResponseEntity.noContent().build();
    }
}

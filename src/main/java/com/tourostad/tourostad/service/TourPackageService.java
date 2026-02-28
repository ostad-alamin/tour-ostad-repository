package com.tourostad.tourostad.service;

import com.tourostad.tourostad.dto.TourPackageRequest;
import com.tourostad.tourostad.model.TourPackage;
import com.tourostad.tourostad.repository.TourPackageRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class TourPackageService {

    private final TourPackageRepository tourPackageRepository;

    public TourPackageService(TourPackageRepository tourPackageRepository) {
        this.tourPackageRepository = tourPackageRepository;
    }

    public List<TourPackage> getAll() {
        return tourPackageRepository.findAll();
    }

    public TourPackage getById(Long id) {
        return tourPackageRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Package not found: " + id));
    }

    public TourPackage create(TourPackageRequest request) {
        TourPackage tourPackage = new TourPackage();
        applyRequest(tourPackage, request);
        return tourPackageRepository.save(tourPackage);
    }

    public TourPackage update(Long id, TourPackageRequest request) {
        TourPackage existing = getById(id);
        applyRequest(existing, request);
        return tourPackageRepository.save(existing);
    }

    public void delete(Long id) {
        if (!tourPackageRepository.existsById(id)) {
            throw new IllegalArgumentException("Package not found: " + id);
        }
        tourPackageRepository.deleteById(id);
    }

    private void applyRequest(TourPackage tourPackage, TourPackageRequest request) {
        tourPackage.setTitle(request.getTitle());
        tourPackage.setPrice(request.getPrice());
        tourPackage.setDetails(request.getDetails());
    }
}

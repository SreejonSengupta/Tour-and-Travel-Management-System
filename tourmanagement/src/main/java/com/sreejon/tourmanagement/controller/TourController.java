package com.sreejon.tourmanagement.controller;

import com.sreejon.tourmanagement.entity.Tour;
import com.sreejon.tourmanagement.service.TourService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/tours")
@CrossOrigin(origins = "*")
public class TourController {

    private final TourService tourService;

    public TourController(TourService tourService) {
        this.tourService = tourService;
    }

    // Accessible by both USER and ADMIN
    @GetMapping
    public List<Tour> getAllTours() {
        return tourService.getAllTours();
    }

    // Accessible by both USER and ADMIN
    @GetMapping("/{id}")
    public Tour getTour(@PathVariable Long id) {
        return tourService.getTourById(id);
    }

    // Admin Only
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public Tour createTour(@RequestBody Tour tour) {
        return tourService.createTour(tour);
    }

    // Admin Only
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public Tour updateTour(@PathVariable Long id, @RequestBody Tour tour) {
        return tourService.updateTour(id, tour);
    }

    // Admin Only
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public void deleteTour(@PathVariable Long id) {
        tourService.deleteTour(id);
    }
}

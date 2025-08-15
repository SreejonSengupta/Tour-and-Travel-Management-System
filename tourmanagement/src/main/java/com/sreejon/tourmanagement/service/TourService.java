package com.sreejon.tourmanagement.service;

import com.sreejon.tourmanagement.entity.Tour;
import com.sreejon.tourmanagement.repository.TourRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TourService {

    private final TourRepository tourRepository;

    public TourService(TourRepository tourRepository) {
        this.tourRepository = tourRepository;
    }

    public List<Tour> getAllTours() {
        return tourRepository.findAll();
    }

    public Tour getTourById(Long id) {
        return tourRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tour not found"));
    }

    public Tour createTour(Tour tour) {
        return tourRepository.save(tour);
    }

    public Tour updateTour(Long id, Tour updatedTour) {
        Tour tour = getTourById(id);
        tour.setTitle(updatedTour.getTitle());
        tour.setDescription(updatedTour.getDescription());
        tour.setLocation(updatedTour.getLocation());
        tour.setStartDate(updatedTour.getStartDate());
        tour.setEndDate(updatedTour.getEndDate());
        tour.setPrice(updatedTour.getPrice());
        return tourRepository.save(tour);
    }

    public void deleteTour(Long id) {
        tourRepository.deleteById(id);
    }
}

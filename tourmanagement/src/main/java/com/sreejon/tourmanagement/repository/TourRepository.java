package com.sreejon.tourmanagement.repository;

import com.sreejon.tourmanagement.entity.Tour;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TourRepository extends JpaRepository<Tour, Long> {
}

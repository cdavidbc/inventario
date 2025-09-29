package com.bikeinventory.repository;

import com.bikeinventory.entity.Bicycle;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BicycleRepository extends JpaRepository<Bicycle, Long> {
}
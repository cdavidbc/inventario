package com.bikeinventory.controller;

import com.bikeinventory.entity.Bicycle;
import com.bikeinventory.repository.BicycleRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/bicycles")
public class BicycleController {
    private final BicycleRepository repository;

    public BicycleController(BicycleRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public Bicycle createBicycle(@RequestBody Bicycle bicycle) {
        return repository.save(bicycle);
    }

    @GetMapping
    public List<Bicycle> getAll() {
        return repository.findAll();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteBicycle(@PathVariable Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
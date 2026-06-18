package com.example.urbanops.controller;

import com.example.urbanops.model.TrafficData;
import com.example.urbanops.repository.TrafficRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/api/traffic")
public class TrafficController {

    private final TrafficRepository trafficRepository;

    public TrafficController(TrafficRepository trafficRepository) {
        this.trafficRepository = trafficRepository;
    }

    @GetMapping
    public List<TrafficData> listAll() {
        return trafficRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        return trafficRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public TrafficData create(@RequestBody TrafficData td) {
        if (td.getTimestamp() == null) td.setTimestamp(Instant.now());
        return trafficRepository.save(td);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody TrafficData td) {
        return trafficRepository.findById(id).map(existing -> {
            existing.setLocation(td.getLocation());
            existing.setDescription(td.getDescription());
            existing.setCongestionLevel(td.getCongestionLevel());
            existing.setTimestamp(td.getTimestamp() != null ? td.getTimestamp() : Instant.now());
            trafficRepository.save(existing);
            return ResponseEntity.ok(existing);
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        return trafficRepository.findById(id).map(existing -> {
            trafficRepository.delete(existing);
            return ResponseEntity.ok().build();
        }).orElse(ResponseEntity.notFound().build());
    }
}
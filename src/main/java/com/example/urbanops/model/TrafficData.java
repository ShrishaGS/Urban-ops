package com.example.urbanops.model;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "traffic_data")
public class TrafficData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String location;

    private String description;

    private Integer congestionLevel; // 0-100

    private Instant timestamp;

    public TrafficData() {}

    public TrafficData(String location, String description, Integer congestionLevel, Instant timestamp) {
        this.location = location;
        this.description = description;
        this.congestionLevel = congestionLevel;
        this.timestamp = timestamp;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Integer getCongestionLevel() { return congestionLevel; }
    public void setCongestionLevel(Integer congestionLevel) { this.congestionLevel = congestionLevel; }

    public Instant getTimestamp() { return timestamp; }
    public void setTimestamp(Instant timestamp) { this.timestamp = timestamp; }
}
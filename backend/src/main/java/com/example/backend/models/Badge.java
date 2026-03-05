package com.example.backend.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "badges")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Badge {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;        // Име на badge
    private String description; // Опис
    private Integer pointsThreshold; // поени потребни за да се добие

    // Getter и Setter за id
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    // Getter и Setter за name
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Getter и Setter за description
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    // Getter и Setter за pointsThreshold
    public Integer getPointsThreshold() {
        return pointsThreshold;
    }

    public void setPointsThreshold(Integer pointsThreshold) {
        this.pointsThreshold = pointsThreshold;
    }

}


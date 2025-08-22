package com.example.recipe.entity;
import jakarta.persistence.*;
// import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
// import com.fasterxml.jackson.databind.PropertyNamingStrategies;
// import com.fasterxml.jackson.databind.annotation.JsonNaming;

import lombok.*;

@Entity
@Table(name = "recipes")
@NoArgsConstructor
@AllArgsConstructor
@Data

public class Recipe {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    
    private String title;
    private String cuisine;
    private Double rating;
    private String description;
    private int prep_time;
    private int cook_time;
    private int total_time;
    private String nutrients;
    private String serves;
}

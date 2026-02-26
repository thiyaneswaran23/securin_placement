package com.securin.recipe.dto;


import jakarta.persistence.Column;
import lombok.Data;


@Data
public class RecipeWrapper {

    private String title;

    private String cuisine;

    private Double rating;

    @Column(name="prep_time")
    private Integer prepTime;

    @Column(name="cook_time")
    private Integer cookTime;

    @Column(name="total_time")
    private Integer totalTime;

    private String description;

    private String serves;

    private NutrientWrapper nutrients;


}
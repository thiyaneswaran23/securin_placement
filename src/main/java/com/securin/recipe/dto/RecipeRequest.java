package com.securin.recipe.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RecipeRequest {

    private String title;
    private String cuisine;
    private Integer prep_time;
    private Integer cook_time;
}
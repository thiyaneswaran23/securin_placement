package com.securin.recipe.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class NutrientDto {
    @JsonProperty("fatContent")
    private String fatContent;

    @JsonProperty("proteinContent")
    private String proteinContent;

    @JsonProperty("carbohydrateContent")
    private String carbohydrateContent;

    @JsonProperty("calories")
    private String calories;


}
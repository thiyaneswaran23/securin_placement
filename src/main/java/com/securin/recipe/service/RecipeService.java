package com.securin.recipe.service;


import com.securin.recipe.dto.NutrientWrapper;
import com.securin.recipe.dto.RecipeWrapper;
import com.securin.recipe.entity.Nutrients;
import com.securin.recipe.entity.RecipeEntity;
import com.securin.recipe.repository.NutrientRepository;
import com.securin.recipe.repository.RecipeRepository;
import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.io.File;
import java.util.Map;


@Service
@RequiredArgsConstructor
public class RecipeService {
    @Autowired
    private RecipeRepository recipeRepository;
    @Autowired
    private NutrientRepository nutrientsRepository;

    public void triggerJson(){
        try{
            File file=new File("C:/Users/thiya/Desktop/securin_placement/US_recipes_null.json");

            ObjectMapper objectMapper=new ObjectMapper();

            TypeReference<Map<String, RecipeWrapper>> typeReference = new TypeReference<Map<String,RecipeWrapper>>(){};


            Map<String,RecipeWrapper> mp=objectMapper.readValue(file,typeReference);
            for(Map.Entry<String,RecipeWrapper> m: mp.entrySet()){
                mapToEntity(m.getValue());
            }


        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }
    public void mapToEntity(RecipeWrapper data){
        RecipeEntity recipe=new RecipeEntity();
        Nutrients nutrients=new Nutrients();


        recipe.setTitle(data.getTitle());
        recipe.setCuisine(data.getCuisine());
        recipe.setRating(data.getRating());

        recipe.setPrepTime(data.getPrepTime() != null ? data.getPrepTime() : 0);
        int p= data.getPrepTime()!=null ? data.getPrepTime():0;
        int c=data.getCookTime() != null ? data.getCookTime() : 0;
        recipe.setCookTime(data.getCookTime() != null ? data.getCookTime() : 0);
        recipe.setTotalTime((p+c));
        recipe.setDescription(data.getDescription());
        recipe.setServings(data.getServes());
        if(data.getNutrients()!=null){
            NutrientWrapper w=data.getNutrients();
            nutrients.setCalories(w.getCalories());
            nutrients.setCarbohydrateContent(w.getCarbohydrateContent());
            nutrients.setProteinContent(w.getProteinContent());
            nutrients.setFatContent(w.getFatContent());
        }

        recipe.setNutrients(nutrients);
        nutrients.setRecipe(recipe);
        recipeRepository.save(recipe);
        nutrientsRepository.save(nutrients);




    }



}
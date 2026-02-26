package com.securin.recipe.controller;

import com.securin.recipe.dto.RecipeRequest;
import com.securin.recipe.entity.RecipeEntity;
import com.securin.recipe.repository.RecipeRepository;
import com.securin.recipe.service.RecipeService;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class RecipeController {

    private final RecipeService recipeService;
    private final RecipeRepository recipeRepository;

    public RecipeController(RecipeService recipeService, RecipeRepository recipeRepository) {
        this.recipeRepository = recipeRepository;
        this.recipeService = recipeService;
    }

    @GetMapping("/getAll")
    public void triggerAll() {
        recipeService.triggerJson();
    }

    @PostMapping("/recipes")
    public RecipeEntity saveRecipe(@RequestBody RecipeRequest request) {

        RecipeEntity r = new RecipeEntity();
        r.setTitle(request.getTitle());
        r.setCuisine(request.getCuisine());
        r.setPrepTime(request.getPrep_time());
        r.setCookTime(request.getCook_time());
        r.setTotalTime(request.getPrep_time() + request.getCook_time());

        return recipeRepository.save(r);
    }

    @GetMapping("/recipes/top")
    public List<RecipeEntity> getRecipes(@RequestParam(defaultValue = "10") int limit) {

        return recipeRepository.findAllByOrderByRatingDesc(PageRequest.of(0, limit));
    }
}
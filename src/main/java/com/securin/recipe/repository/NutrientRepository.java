package com.securin.recipe.repository;

import com.securin.recipe.entity.Nutrients;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NutrientRepository extends JpaRepository<Nutrients, Long> {
}

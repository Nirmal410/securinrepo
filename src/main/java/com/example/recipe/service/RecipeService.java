package com.example.recipe.service;
import java.util.*;
import org.springframework.stereotype.Service;
import com.example.recipe.entity.Recipe;
import com.example.recipe.repository.RecipeRepository;

@Service
public class RecipeService {
    private final RecipeRepository reciperepo;
    
    public RecipeService(RecipeRepository reciperepo){
        this.reciperepo=reciperepo;
    }
    
    public List<Recipe> getAllRecipe(){
        List<Recipe> recipes = reciperepo.findAll();
        return recipes;
    }
    
    public void saveAll(List<Recipe> recipe){
        reciperepo.saveAll(recipe);
    }
    
 
}

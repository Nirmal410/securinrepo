package com.example.recipe.controller;

import com.example.recipe.service.RecipeService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import java.util.List;
import com.example.recipe.entity.Recipe;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

@Controller
public class RecipeController {
    private final RecipeService recipeService;

    public RecipeController(RecipeService recipeService) {
        this.recipeService = recipeService;
    }

    @GetMapping({"/", "/recipes"})
    public String showRecipes(Model model) {
        List<Recipe> recipes = recipeService.getAllRecipe();
        model.addAttribute("recipes", recipes);
        return "index";
    }

    @PostMapping("/import")
    public String importRecipes(Model model) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            java.io.InputStream is = getClass().getClassLoader().getResourceAsStream("recipes.json");
            if (is != null) {
                List<Recipe> recipes = mapper.readValue(is, new TypeReference<List<Recipe>>(){});
                if (recipes != null && !recipes.isEmpty()) {
                    recipeService.saveAll(recipes);
                }
            }
        } catch (Exception e) {
            System.err.println("Error importing recipes: " + e.getMessage());
        }
        return "redirect:/recipes";
    }
}

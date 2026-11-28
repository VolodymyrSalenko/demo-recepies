package com.example.recipeapp;

import java.util.List;

public record CreateRecipeRequest(
        String title,
        String description,
        List<String> ingredients,
        String instructions,
        String category,
        String emoji
) {
}

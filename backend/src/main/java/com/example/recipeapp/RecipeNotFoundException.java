package com.example.recipeapp;

public class RecipeNotFoundException extends RuntimeException {

    public RecipeNotFoundException(Long id) {
        super("Recipe with id " + id + " was not found");
    }
}

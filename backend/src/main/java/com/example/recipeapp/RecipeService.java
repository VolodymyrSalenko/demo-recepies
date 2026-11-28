package com.example.recipeapp;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class RecipeService {

    private final AtomicLong nextId = new AtomicLong(4);
    private final List<Recipe> recipes = new ArrayList<>(List.of(
            new Recipe(1L, "Creamy Tomato Pasta", "A comforting weeknight pasta with a silky tomato sauce.",
                    List.of("Pasta", "Tomatoes", "Garlic", "Cream", "Parmesan"),
                    "Cook the pasta. Simmer the tomatoes and garlic, stir in the cream, then toss everything together.",
                    "Dinner", "🍝"),
            new Recipe(2L, "Avocado Toast", "A fast, fresh breakfast with lemon and chili.",
                    List.of("Sourdough bread", "Avocado", "Lemon", "Chili flakes", "Salt"),
                    "Toast the bread, mash the avocado with lemon and salt, then finish with chili flakes.",
                    "Breakfast", "🥑"),
            new Recipe(3L, "Berry Yogurt Bowl", "A colorful bowl for an easy start to the day.",
                    List.of("Greek yogurt", "Berries", "Granola", "Honey"),
                    "Add yogurt to a bowl and top with berries, granola, and a drizzle of honey.",
                    "Breakfast", "🫐")
    ));

    public synchronized List<Recipe> findAll(String search) {
        if (search == null || search.isBlank()) {
            return List.copyOf(recipes);
        }

        String query = search.trim().toLowerCase();
        return recipes.stream()
                .filter(recipe -> recipe.title().toLowerCase().contains(query)
                        || recipe.category().toLowerCase().contains(query)
                        || recipe.description().toLowerCase().contains(query))
                .toList();
    }

    public synchronized Recipe findById(Long id) {
        return recipes.stream()
                .filter(recipe -> recipe.id().equals(id))
                .findFirst()
                .orElseThrow(() -> new RecipeNotFoundException(id));
    }

    public synchronized Recipe create(CreateRecipeRequest request) {
        if (request.title() == null || request.title().isBlank()) {
            throw new IllegalArgumentException("Title is required");
        }

        Recipe recipe = new Recipe(
                nextId.getAndIncrement(),
                request.title().trim(),
                request.description(),
                request.ingredients() == null ? List.of() : List.copyOf(request.ingredients()),
                request.instructions(),
                request.category() == null || request.category().isBlank() ? "Other" : request.category(),
                request.emoji() == null || request.emoji().isBlank() ? "🍽️" : request.emoji()
        );
        recipes.add(recipe);
        return recipe;
    }
}

---
description: Add a sample recipe to the seed data of the Recipe App
agent: agent
---
 
Add a sample recipe for **${input:dish:Name of the dish, e.g. Swiss rösti}** to the
seed list in `backend/src/main/java/com/example/recipeapp/RecipeService.java`.
 
Follow these rules:
 
- Add it as a new `new Recipe(...)` entry at the end of the `List.of(...)` seed list,
  in the same style as the existing three recipes.
- Use the next free id (the current highest id + 1) and increase the start value of
  `nextId` (`new AtomicLong(...)`) so it stays one higher than the highest seed id.
- Pick a fitting category from: Breakfast, Lunch, Dinner, Dessert, Snack.
- Use exactly one fitting emoji.
- Description: one sentence, at most 120 characters.
- Ingredients: 3 to 6 short items, e.g. "Potatoes", "Butter".
- Instructions: 1 to 2 clear sentences.
- Change nothing else.
When you are done, show the new entry and tell me to restart the backend
(`cd backend && mvn spring-boot:run`) to see it on http://localhost:5173.
 
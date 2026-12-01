---
name: backend-add-endpoint
description: Adds or changes a REST endpoint in the Spring Boot backend of the Recipe App (RecipeController and RecipeService under /api/recipes). Use when the user asks for a new or changed API endpoint, for example to update, delete or filter recipes.
---
 
# Backend: add an endpoint
 
## Show that this skill was used (required)
 
1. Start your answer with exactly this line:
   `🟦 Skill used: backend-add-endpoint`
2. Put this comment directly above every new or changed Java method:
   `// Added with skill: backend-add-endpoint`
## Steps
 
The code is in `backend/src/main/java/com/example/recipeapp/`.
 
1. **Service:** put the logic in `RecipeService.java`.
   Methods that use the `recipes` list must be `synchronized`.
2. **Errors:** unknown id → `throw new RecipeNotFoundException(id)` (HTTP 404).
   Bad input → `throw new IllegalArgumentException("clear message")` (HTTP 400).
3. **Controller:** add the endpoint in `RecipeController.java`.
   The controller only calls the service. Use status 201 for create and 204 for delete.
4. **Docs:** add a row to the "API endpoints" table in `README.md`.
5. **Check:** run `cd backend && mvn spring-boot:run` and tell the user how to try
   the endpoint (for example with `curl`).
## Example
 
```java
// Added with skill: backend-add-endpoint
@DeleteMapping("/{id}")
@ResponseStatus(HttpStatus.NO_CONTENT)
public void delete(@PathVariable Long id) {
    recipeService.delete(id);
}
```
 
## Never
 
- Put business logic in the controller.
- Change the CORS setting or the port.
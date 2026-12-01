# Recipe App – Copilot instructions
## What this repo is
Recipe website: Spring Boot 3.5 API (backend/),
React 19 + Vite UI (frontend/). Recipes live in
memory in RecipeService and reset on restart.

## Build and test
- API: `cd backend && mvn spring-boot:run`
- Tests: `cd backend && mvn test` – run before done
- UI: `cd frontend && npm install && npm run dev`
## Conventions
- Data objects are Java records.
- Logic goes in RecipeService, not the controller.
- Bad input: throw IllegalArgumentException (→ 400).
- New endpoint? Update the README API table.
- UI components live in `frontend/src/components`.
- State management: use React hooks (useState, useEffect).
- Styling: Tailwind CSS classes in JSX.
- File naming: use PascalCase for components, camelCase for hooks and utility functions.
- API calls: use `fetch` with async/await and handle errors gracefully.
- Component structure: keep components small and focused, split into subcomponents if necessary.
- Props: pass data down via props, avoid prop drilling by using context if needed.
- Event handling: use callback props to communicate from child to parent components.
- Forms: use controlled components and handle form submission with proper validation.
- Error handling: display user-friendly error messages in the UI when API calls fail or validation errors occur.
- Testing: write unit tests for components and hooks using React Testing Library and Jest.
- Linting: follow the project's ESLint and Prettier configuration for consistent code style.

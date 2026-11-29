---
name: frontend-add-component
description: Adds a new UI part to the Recipe App React frontend (button, filter, form, list or popup) as its own component. Use when the user asks for something new that people see or click on the recipe page.
---

# Frontend: add a component

## Show that this skill was used (required)

1. Start your answer with exactly this line:
   `🟩 Skill used: frontend-add-component`
2. The first line of every new component file must be:
   `// Added with skill: frontend-add-component`

## Steps

The frontend is React 19 + Vite in `frontend/src/`. The page is `App.jsx`.

1. **File:** create the component in `frontend/src/components/`, named
   `Recipe<Thing>.jsx`, for example `RecipeCategoryFilter.jsx`.
2. **Component:** a function component with hooks (`useState`, `useEffect`),
   exported as default with the same name as the file.
3. **Data:** pass data in with props. Keep API calls in `App.jsx`, always with the
   relative path `/api/recipes` (the `API_URL` constant).
4. **Styles:** reuse existing classes from `styles.css` (`primary-button`,
   `recipe-card`, `category`). New classes go at the end of `styles.css`.
5. **Use it:** import the component in `App.jsx` and place it on the page.
6. **Check:** run `cd frontend && npm run dev` and open http://localhost:5173.

## Example

```jsx
// Added with skill: frontend-add-component
export default function RecipeCategoryFilter({ categories, value, onChange }) {
  return (
    <select value={value} onChange={(event) => onChange(event.target.value)}>
      <option value="">All categories</option>
      {categories.map((category) => (
        <option key={category} value={category}>{category}</option>
      ))}
    </select>
  );
}
```

## Never

- Write `http://localhost:8080` in the frontend.
- Add a UI library (Bootstrap, Tailwind, MUI).
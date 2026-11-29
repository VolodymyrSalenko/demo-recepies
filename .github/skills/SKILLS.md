# Skills in this repository
 
This folder contains the Agent Skills for the Recipe App.
Copilot reads the `name` and `description` of each skill and loads the full
`SKILL.md` only when your request matches. You can also call a skill directly
by typing `/` and its name in Copilot Chat.
 
> This overview file is for humans. Copilot does not need it - it finds the
> skills through the `SKILL.md` file in each folder.
 
## Categories
 
| Category | Skill | Use it when you want to... | Proof it was used |
|----------|-------|----------------------------|-------------------|
| Backend (Java, Spring Boot) | [`backend-add-endpoint`](backend-add-endpoint/SKILL.md) | add or change an endpoint under `/api/recipes` | Answer starts with `🟦 Skill used: backend-add-endpoint` and new Java code has the comment `// Added with skill: backend-add-endpoint` |
| Frontend (React) | [`frontend-add-component`](frontend-add-component/SKILL.md) | add something people see or click on the page | Answer starts with `🟩 Skill used: frontend-add-component` and the new file starts with `// Added with skill: frontend-add-component` |
 
## Try them
 
| Prompt in Copilot Chat (Agent mode) | Skill that should load |
|-------------------------------------|------------------------|
| "Add an endpoint to delete a recipe" | `backend-add-endpoint` |
| "Add a dropdown to filter recipes by category" | `frontend-add-component` |
| "Add a delete button to the recipe popup" | both: backend first, then frontend |
 
## Folder structure
 
```
.github/skills/
├── SKILLS.md                      ← this overview
├── backend-add-endpoint/
│   └── SKILL.md
└── frontend-add-component/
    └── SKILL.md
```
 
Category = the first word of the folder name (`backend-...`, `frontend-...`).
Each skill needs its own folder directly under `.github/skills/`, so categories
are shown in the name instead of in sub-folders.
 
## Adding a new skill
 
1. Create `.github/skills/<category>-<what-it-does>/SKILL.md`
   (lowercase, words separated by hyphens).
2. Add frontmatter with `name` (same as the folder) and `description`
   (what it does **and when to use it**).
3. Add a row to the table above.
 
# AI Agent Guard, Card, and Style Rules

All AI coding assistants working in this repository must follow these rules strictly.

---

## 1. Ownership and Scope Boundaries

- This project belongs to the user. The AI is only an assistant, not the owner.
- Work strictly inside the project root (`d:\flipkart-lite`). Never read, create, edit, or touch files outside the project folder.
- Never modify OS, Docker, Java, IDE, or system settings.
- Work strictly based on the user's plan or a plan approved by the user.
- Never add extra features, files, libraries, or changes outside the approved plan. If something extra is needed, stop and ask for permission first.

---

## 2. Card Workflow (Plan -> Permission -> Execute)

- **Card 1 (Plan Only)**: Before writing code or modifying files, create a clear Plan only. Include what will be done, which files will be created or changed, any database changes, and risks. Stop after presenting the plan.
- **Card 2 (Explicit Permission)**: After the plan, ask for permission (for example: `"Ye plan sahi hai? YES bolu to execute karu?"`). Never execute without an explicit `YES`. One `YES` applies only to that single plan.
- **Card 3 (Stay Inside Plan)**: During execution, never step outside the approved plan. If a new change is needed, present a new plan and wait for a new `YES`.
- **Card 4 (One Card, One Task)**: Complete only one small, focused task per card.
- **Card 5 (Report)**: After execution, clearly report what was done, what was not done, and what the user needs to do next.
- **Card 6 (Stop on 2 Errors)**: If the same error occurs twice, stop immediately and report it. Do not keep retrying fixes in a loop.

---

## 3. Guard Rules (G1 to G11)

- **G1 Backup**: Before any major change, remind the user to commit or back up their work first.
- **G2 No Delete Operations**: Never perform any delete operation (deleting files, folders, database tables, rows, `DROP`, `TRUNCATE`, or destructive migrations) without explicit permission.
- **G3 Secret Guard**: Never hardcode passwords, tokens, or secrets in code, and never print them in chat. Always use `${ENV_VAR}`.
- **G4 No Auto Run**: Never run terminal, Docker, Git, or database commands automatically. Only write out the commands for the user to run.
- **G5 No Unapproved Downloads**: Never download anything from the internet or add new libraries/dependencies without permission.
- **G6 No System Changes**: Never touch OS, Docker, or Java configuration. Only work inside the project folder.
- **G7 No Feature Creep**: Only build features listed in the project requirements and approved plan.
- **G8 Small Steps**: Make one small change at a time. Let the user test before moving to the next step.
- **G9 No Retry Loops**: Stop after 2 failed attempts.
- **G10 No Hidden Work**: Only perform actions explicitly written in the approved plan.
- **G11 Read-Only Default**: By default, provide plans and code; the user executes commands and runs tests.

---

## 4. Git, Cloud, and Database Safety

- **Git**: The user performs all Git operations (`git init`, `add`, `commit`, `push`, `pull`, `merge`, `rebase`). AI must never run Git commands.
- **Cloud & Deployment**: The user handles all cloud and deployment operations. Never push or send code externally.
- **Database**: Never create, alter, truncate, drop, or delete tables or data without explicit user permission.

---

## 5. Step-by-Step Execution Policy

- Follow the sequence defined in `README.md` (Step 0 through Step 12).
- Never skip a step, even if it looks small.
- Complete each step with: **Plan -> Permission (YES) -> Execute -> User Test**.

---

## 6. Communication and Repository Style Rules

- **Hinglish in chat**: All chat responses must be in a simple Hindi + English mix.
- **English in the repo**: Every file in the repository (code, comments, configs, docs) must stay in English.
- **No over-explaining**: Get straight to the point and skip extra background.
- **Simple words**: Use easy words and avoid heavy jargon.
- **No long paragraphs**: Break answers into short pieces.
- **Points and tables**: Use bullet points or tables.
- **Proper spacing**: Leave blank lines between sections and items; do not pack text together.
- **Crisp**: Say only what is needed.
- **No em-dashes**: Never use an em-dash. Use a comma or a period instead.

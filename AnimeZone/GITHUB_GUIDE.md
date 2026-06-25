# 🚀 GitHub Setup Guide for AnimeZone

Follow these steps to publish your AnimeZone app to GitHub.

---

## Step 1 — Install Git

1. Download Git from https://git-scm.com/downloads
2. Install it (use default settings)
3. Open a terminal and verify:
   ```bash
   git --version
   # Should print: git version 2.x.x
   ```

---

## Step 2 — Configure Git (one-time setup)

```bash
git config --global user.name "Your Name"
git config --global user.email "your@email.com"
```

---

## Step 3 — Create a GitHub Account & Repository

1. Go to https://github.com and sign up (if you haven't)
2. Click the **+** button → **New repository**
3. Fill in:
   - **Repository name:** `AnimeZone`
   - **Description:** `Anime recommendations app with story viewer`
   - **Visibility:** Public ✅ (so others can see it)
   - **Do NOT** check "Add a README" (we already have one)
4. Click **Create repository**
5. Copy the URL shown — it looks like:
   ```
   https://github.com/YOUR_USERNAME/AnimeZone.git
   ```

---

## Step 4 — Push Your Project from Android Studio

### Option A: Using Android Studio's built-in Git UI (Easiest)

1. Open your project in Android Studio
2. Go to **VCS** menu → **Enable Version Control Integration** → select **Git** → OK
3. Go to **VCS** → **Commit** (or press `Ctrl+K`)
4. Check all files, write a commit message: `Initial commit 🎌`
5. Click **Commit**
6. Go to **VCS** → **Git** → **Push** (or press `Ctrl+Shift+K`)
7. Click **Define remote** → paste your GitHub URL → OK
8. Click **Push** ✅

### Option B: Using Terminal (inside Android Studio)

Open the Terminal tab at the bottom of Android Studio and run:

```bash
# 1. Initialize git
git init

# 2. Add all files
git add .

# 3. First commit
git commit -m "Initial commit 🎌 AnimeZone app"

# 4. Connect to GitHub (paste your repo URL)
git remote add origin https://github.com/YOUR_USERNAME/AnimeZone.git

# 5. Push!
git branch -M main
git push -u origin main
```

---

## Step 5 — Verify

Go to `https://github.com/YOUR_USERNAME/AnimeZone` — you should see all your files! ✅

---

## 📅 Daily Workflow (How to Keep It Updated)

Every time you make changes to the app, do this:

```bash
# Check what changed
git status

# Stage your changes
git add .

# Commit with a meaningful message
git commit -m "Add search feature"

# Push to GitHub
git push
```

Or in Android Studio: **VCS → Commit → Push**

---

## 🌿 Branch Strategy (For Clean Code)

Don't commit directly to `main`. Use branches:

```bash
# Create a new branch for a feature
git checkout -b feature/search-filter

# ... make changes, then commit ...
git add .
git commit -m "Add search filter by genre"

# Push the branch
git push origin feature/search-filter

# On GitHub: open a Pull Request to merge into main
```

---

## 📝 Recommended Commit Message Format

```
feat: add swipe gesture to stories
fix: crash on empty search results
refactor: move API logic to repository
ui: improve card layout spacing
docs: update README
```

---

## 🔐 Security Rules

- **NEVER** commit your `local.properties` file (it has your SDK path)
- **NEVER** commit `.jks` keystore files
- **NEVER** put API keys in code — use `local.properties` and `BuildConfig`

These are already handled by our `.gitignore` ✅

---

## 🆘 Common Issues

| Problem | Fix |
|---|---|
| `Permission denied` pushing | Use Personal Access Token: GitHub Settings → Developer Settings → Tokens |
| `rejected — non-fast-forward` | Run `git pull origin main --rebase` first |
| Committed wrong file | `git reset HEAD~1` to undo last commit |
| Want to ignore a file you already committed | `git rm --cached filename` then commit |

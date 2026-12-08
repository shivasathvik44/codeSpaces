# codeSpaces
For Cloud Deployment
# ==================IMPORTANT========================
# GitHub Contribution Graph Experiment

An experimental repository for understanding how Git commit timestamps influence the GitHub contribution graph.

## Objective

This project explores how historical commits can be generated programmatically and how GitHub processes and displays backdated contributions.

## Features

- Automated commit generation using Python.
- Custom start and end dates.
- Configurable number of commits per day.
- Historical commit timestamp manipulation.
- Empty commits without modifying existing source code.
- GitHub contribution graph testing.

## Technologies Used

- Python
- Git
- GitHub
- Linux (Fedora)

## How It Works

The Python script generates commits by modifying two Git environment variables:

- `GIT_AUTHOR_DATE`
- `GIT_COMMITTER_DATE`

These variables allow commits to be assigned historical timestamps. Once pushed to GitHub, eligible commits are reflected in the contribution graph according to their author dates.

## Usage

Clone the repository:

```bash
git clone https://github.com/shivasathvik44/codeSpaces.git
cd codeSpaces
```

Configure the desired date range and daily commit count in `commits.py`.

Execute the script:

```bash
python3 commits.py
```

Push the generated commits:

```bash
git push origin main
```

## Experiment Details

| Parameter | Value |
|---|---|
| Start date | December 1, 2026 |
| End date | December 7, 2026 |
| Commits per day | 3 |
| Total commits | 21 |
| Commit type | Empty commits |
| Timezone | IST (UTC+05:30) |

## Key Learnings

- Git commit timestamps can be customized.
- GitHub contribution history depends on author dates and contribution eligibility.
- Empty commits can contribute to the activity graph.
- Contribution frequency does not necessarily represent development productivity.

## Disclaimer

This repository is strictly intended for educational, experimental, and research purposes.

The generated commits are synthetic and do not represent actual software development activity. This experiment demonstrates why GitHub contribution graphs alone should not be considered a reliable measure of a developer's skills, experience, or productivity.

---

**Built for experimentation, not misrepresentation.**
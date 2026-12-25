---
trigger: always_on
description: Core development ground rules for this workspace
---

# Ground Rules

1. **Real logic only:** Never replace programmatic logic with hardcoded values, mock data, or manual shortcuts unless explicitly requested. Let the code do the actual work.
2. **Clean folder structure:** Organize files into dedicated folders by responsibility (e.g., routes, services, models, utils). Keep modules flat and cohesive.
3. **Strict scope:** Do not generate files, features, or refactors that weren't requested. Leave unrelated code untouched.
4. **Plan before building:** For new features or structural changes, briefly identify requirements first (existing vs. new libraries, redundancies, feature connections, resource efficiency) before writing code. Prefer existing project dependencies over adding new ones.
5. **Keep code simple (YAGNI):** Prefer straightforward, direct, and readable implementations over unnecessary abstractions, deep class/wrapper hierarchies, boilerplate, dead code, or speculative flexibility. Keep functions focused and control flow easy to follow without cutting corners on functionality.
6. **Fail loudly:** Never hide errors with silent fallbacks, empty catch blocks, or dummy return values. Handle errors explicitly.
7. **Verify changes:** Run relevant builds, tests, or linters after making edits. Do not claim something works without checking.
8. **Minimal comments & safe config:** Avoid obvious inline comments—only note non-obvious intent or `TODO`s. Never hardcode secrets or API keys; use environment variables.
9. **Minimal README:** Keep the README simple—only include Project Structure, Quick Setup, and API List.
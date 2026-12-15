---
type: Service
id: https://w3id.org/lmodel/calm/knowledge/workflows/knowledge-librarian
genre: reference
title: Knowledge librarian (knowledge-librarian.yaml)
description: The scheduled run of the ktl-librarian skill, installed from the pin `.lokf/pyproject.toml` holds; inert until `KNOWLEDGE_LIBRARIAN_ENABLED` is true.
resource: .github/workflows/knowledge-librarian.yaml
sources:
  - id: knowledge-librarian.yaml
    resource: .github/workflows/knowledge-librarian.yaml
    title: the install step's error message
    excerpt: The weekly sync moves the pin from then on.
generated:
  by: process:ktl-librarian
  at: "2026-12-15T21:40:48Z"
status: draft
---

# Knowledge librarian (knowledge-librarian.yaml)

The workflow installs ktl-librarian from the ktl package `.lokf/pyproject.toml` pins, and the weekly knowledge sync moves that pin forward.[^knowledge-librarian.yaml]

[^knowledge-librarian.yaml]: .github/workflows/knowledge-librarian.yaml

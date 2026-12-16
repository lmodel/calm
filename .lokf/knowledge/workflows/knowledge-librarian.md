---
type: Service
id: https://w3id.org/lmodel/calm/knowledge/workflows/knowledge-librarian
genre: reference
title: Knowledge librarian (knowledge-librarian.yaml)
description: The scheduled run of the ktl-librarian skill, installed at the version `.lokf/pyproject.toml` pins; inert until `KNOWLEDGE_LIBRARIAN_ENABLED` is true.
resource: .github/workflows/knowledge-librarian.yaml
sources:
  - id: knowledge-librarian.yaml
    resource: .github/workflows/knowledge-librarian.yaml
generated:
  by: process:ktl-librarian
  at: "2026-12-15T22:02:30Z"
  revision: "61fcbb53e3bf4ddf4649f812ceacb9bb0dc66579"
status: draft
---

# Knowledge librarian (knowledge-librarian.yaml)

The workflow installs the ktl-librarian skill at the version `.lokf/pyproject.toml` pins, which `knowledge-sync.yaml` moves weekly together with the sidecar copies.[^knowledge-librarian.yaml]

[^knowledge-librarian.yaml]: .github/workflows/knowledge-librarian.yaml

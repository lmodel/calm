---
type: Service
id: https://w3id.org/lmodel/calm/knowledge/workflows/main
genre: reference
title: Build and test (main.yaml)
description: "The test workflow: on each pull request and push to main it installs from `.linkml/uv.lock`, lints the schema, runs `just test` on Python 3.10 to 3.14, and checks CALM's files and the adapt copy."
resource: .github/workflows/main.yaml
sources:
  - id: main.yaml
    resource: .github/workflows/main.yaml
generated:
  by: process:ktl-librarian
  at: "2026-11-06T20:27:22Z"
status: draft
verified:
  - by: process:ktl-librarian
    at: "2026-12-15T21:40:48Z"
---

# Build and test (main.yaml)

The workflow runs in `.linkml/`. It lints on Python 3.13 only, and checks `meta/` and the adapt copy there too.[^main.yaml]

[^main.yaml]: .github/workflows/main.yaml

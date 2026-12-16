---
type: Policy
id: https://w3id.org/lmodel/calm/knowledge/policies/security-policy
genre: reference
title: Security policy
description: "How to report a vulnerability privately, what this repository releases, and what holds each surface that executes here: the workflows, the scheduled librarian and the release."
resource: .github/SECURITY.md
sources:
  - id: security.md
    resource: .github/SECURITY.md
generated:
  by: process:ktl-librarian
  at: "2026-12-15T22:02:30Z"
  revision: "ebc3ad962ccfabb0ed9a8bb1753974ea69ba7894"
status: draft
references:
  - https://w3id.org/lmodel/calm/knowledge/workflows/main
  - https://w3id.org/lmodel/calm/knowledge/workflows/lint-and-docs
  - https://w3id.org/lmodel/calm/knowledge/workflows/knowledge-registrar
  - https://w3id.org/lmodel/calm/knowledge/workflows/semantic-release
  - https://w3id.org/lmodel/calm/knowledge/workflows/knowledge-website
  - https://w3id.org/lmodel/calm/knowledge/workflows/upstream-watch
  - https://w3id.org/lmodel/calm/knowledge/workflows/knowledge-librarian
  - https://w3id.org/lmodel/calm/knowledge/workflows/knowledge-release
---

# Security policy

Report a vulnerability through GitHub's private reporting, not in an issue.[^security.md] The upstream watch reads calm-schema and architecture-as-code through the GitHub API alone.[^security.md]

[^security.md]: .github/SECURITY.md

---
type: Service
id: https://w3id.org/lmodel/calm/knowledge/workflows/semantic-release
genre: reference
title: Semantic release (semantic-release.yml)
description: "The release workflow: it previews each pull request's release and, on a push to main, promotes the changelog, tags and publishes the release behind the `release` Environment."
resource: .github/workflows/semantic-release.yml
sources:
  - id: semantic-release.yml
    resource: .github/workflows/semantic-release.yml
generated:
  by: process:ktl-librarian
  at: "2026-11-06T20:27:22Z"
  revision: "ebc3ad962ccfabb0ed9a8bb1753974ea69ba7894"
status: draft
verified:
  - by: process:ktl-librarian
    at: "2026-12-15T22:02:30Z"
---

# Semantic release (semantic-release.yml)

The baseline tag sits on the merge of FINOS's tree, so FINOS's older commits do not count.[^semantic-release.yml]

[^semantic-release.yml]: .github/workflows/semantic-release.yml

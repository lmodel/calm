---
type: Playbook
id: https://w3id.org/lmodel/calm/knowledge/playbooks/regenerate-and-test
genre: how-to
title: Regenerate and test after a schema change
description: "The steps after an edit to the schema: regenerate the project, CALM's files, the docs and the adapt copy, commit the output, then run the pre-commit hooks and the tests, from `.linkml/`."
resource: .linkml/CONTRIBUTING.md
about:
  - https://w3id.org/lmodel/calm/knowledge/datasets/calm-linkml-schema
sources:
  - id: contributing.md
    resource: .linkml/CONTRIBUTING.md
    title: Before opening a pull request
generated:
  by: process:ktl-librarian
  at: "2026-12-15T22:02:30Z"
  revision: "125f0440666dc540bef874aa3db068564b627f46"
status: draft
---

# Regenerate and test after a schema change

From `.linkml/`, run `just gen-project`, `just gen-calm`, `just gen-doc` and `just lokf-adapt`, and commit the output.[^contributing.md] Then run the pre-commit hooks and `just test`.[^contributing.md]

[^contributing.md]: .linkml/CONTRIBUTING.md, Before opening a pull request

---
type: GlossaryTerm
id: https://w3id.org/lmodel/calm/knowledge/glossary/decorator
genre: reference
title: Decorator (CALM)
description: "A CALM decorator: supplementary information about one or more architectures or flow documents, or about elements of them, kept apart from the documents, which `CalmDecorator` models."
resource: .linkml/src/calm/schema/calm_decorators.yaml
definedBy:
  - https://w3id.org/lmodel/calm/knowledge/references/calm-schema
sources:
  - id: upstream-decorators.json
    resource: .linkml/upstream/calm-schema/v1.4/schema/decorators.json
    title: defs/decorator
    excerpt: "Optional array of the types of CALM document that this decorator can target: architecture, or flow for a flow document that names its architecture in architecture-url. ... A missing or empty applies-to means the decorator applies to the whole target."
generated:
  by: process:ktl-librarian
  at: "2026-12-15T00:14:52Z"
  revision: "sha256:18a0db4d7a5f0f1ce3f54c2d6d6487ce0862be73a0e00b3a0718266c74c6fd00"
status: draft
---

# Decorator (CALM)

CALM's `decorators.json` requires a decorator's `unique-id`, `type`, `target` and `data`, and makes `$schema`, `target-type` and `applies-to` optional. `target-type` names the types of CALM document that the decorator can target: `architecture`, or `flow` for a flow document that names its architecture in `architecture-url`. A decorator with no `applies-to`, or an empty one, applies to the whole target.[^upstream-decorators.json]

[^upstream-decorators.json]: .linkml/upstream/calm-schema/v1.4/schema/decorators.json, defs/decorator

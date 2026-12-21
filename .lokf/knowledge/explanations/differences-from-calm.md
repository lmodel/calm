---
type: Explanation
id: https://w3id.org/lmodel/calm/knowledge/explanations/differences-from-calm
genre: explanation
title: Where the model differs from CALM's files
description: "The differences the parity tests allow between the generated files and CALM's: metadata, a decorator's `data`, a flow document's `architecture-url` and a timeline's root count are wider, since LinkML cannot state CALM's rules there, and a controls map is narrower, since CALM leaves a key outside its pattern unchecked."
resource: .linkml/docs/about.md
about:
  - https://w3id.org/lmodel/calm/knowledge/datasets/parity-allowances
sources:
  - id: about.md
    resource: .linkml/docs/about.md
    title: Where the model differs from CALM's files
  - resource: .linkml/parity
generated:
  by: process:ktl-librarian
  at: "2026-12-21T12:38:25Z"
status: draft
---

# Where the model differs from CALM's files

`metadata` accepts any value, and a decorator's `data` may be empty, because LinkML cannot state CALM's rules there. The same holds for a flow document's `architecture-url`, since LinkML cannot state `minLength`, and for a timeline whose moments name predecessors, since LinkML cannot count how many name no predecessor, as CALM's `minContains` and `maxContains` do.[^about.md] A controls map holds a control under every key, where CALM leaves a key outside its pattern unchecked.[^about.md]

[^about.md]: .linkml/docs/about.md, Where the model differs from CALM's files

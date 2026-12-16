---
type: Reference
id: https://w3id.org/lmodel/calm/knowledge/references/calm-schema
genre: reference
title: CALM Meta Schema (finos/calm-schema)
description: FINOS's calm-schema repository, which publishes CALM's eleven JSON Schema files by release; release 1.4 is the edition this schema renders, served at CALM's release addresses.
resource: .linkml/upstream/calm-schema/v1.4
sources:
  - id: linkml-readme.md
    resource: .linkml/README.md
    title: What it models
  - id: notice-calm-schema-pin
    resource: .linkml/NOTICE
    title: CALM
    excerpt: upstream/calm-schema/v1.4/ holds calm-schema's files at the tag v1.4 (commit 100187620ff1c874d865f75b5a0422b70ddf69a4), unchanged
  - id: about.md
    resource: .linkml/docs/about.md
    title: Where it comes from
sameAs:
  - https://github.com/finos/calm-schema
generated:
  by: process:ktl-librarian
  at: "2026-12-15T00:14:52Z"
status: draft
---

# CALM Meta Schema (finos/calm-schema)

FINOS publishes CALM's schema in finos/calm-schema, and serves each release at the address in its files' `$id`.[^linkml-readme.md] This project pins the tag v1.4, commit `100187620ff1c874d865f75b5a0422b70ddf69a4`. It holds that release's files unchanged under `.linkml/upstream/calm-schema/v1.4/`.[^notice-calm-schema-pin] FINOS moved the schema there from architecture-as-code in October 2026.[^about.md]

[^linkml-readme.md]: .linkml/README.md, What it models
[^notice-calm-schema-pin]: .linkml/NOTICE, CALM
[^about.md]: .linkml/docs/about.md, Where it comes from

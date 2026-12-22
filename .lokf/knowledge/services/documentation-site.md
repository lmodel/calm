---
type: Service
id: https://w3id.org/lmodel/calm/knowledge/services/documentation-site
genre: reference
title: Documentation site
description: The knowledge website on GitHub Pages, built from `website/` with a page per concept, the docs pages, the changelog and the schema's pages.
resource: website/site.toml
dependsOn:
  - https://w3id.org/lmodel/calm/knowledge/workflows/knowledge-website
sources:
  - id: site.toml
    resource: website/site.toml
    title: the site's address, title and redirects
generated:
  by: process:ktl-librarian
  at: "2026-12-21T12:38:25Z"
status: draft
---

# Documentation site

The site takes its home page from `.linkml/README.md`, its docs from `.linkml/docs/` and its schema pages from gen-doc.[^site.toml] It redirects `about` to `.linkml/docs/about.md` and `schema/*` to itself.[^site.toml]

[^site.toml]: website/site.toml, the site's address, title and redirects

# Change Log

## 2026-12-15

* **Changed**: CONTRIBUTING.md's checklist now asks for the pre-commit hooks before opening a pull request, not `just lint`; `just test` stays.
* **Changed**: the skill version now lives in `.lokf/pyproject.toml`'s `ktl==` pin, moved weekly by `knowledge-sync.yaml`; the workflow itself names no version.
* **Changed**: Security policy now names, by `references`, the eight workflows SECURITY.md's 'What executes here' table lists.
* **Changed**: added `.github/workflows/scorecard.yml`, a new FINOS workflow, to the paths left out on purpose.

## 2026-11-15

* **Changed**: sources and text follow the move of `.github/release` to `.release`.
* **Changed**: The concepts that cite the knowledge website describe the Hugo site that replaced the Astro one, set by `website/site.toml`.

## 2026-11-06

* **Changed**: revision pins to the squashed branch's commits now name `ebc3ad96`, the squash commit, where it holds the same files, and are dropped where it does not.
* **Changed**: the adapt copy and LOKF's schema moved to `.lokf/schema/calm.yaml` and `.lokf/schema/lokf.yaml`.
* **Changed**: `.linkml/meta/` also holds `calm.context.jsonld`, a JSON-LD context with CALM's keys, since 580d3053.
* **Changed**: Where the model differs from CALM's files no longer says the model avoids all three of CALM's faults; it keeps CALM's cron pattern and records that fault.
* **Changed**: Alias and Modelling choices name the five keys the renamed slots hold, since LOKF does not define `destination`.
* **Prose**: reworded 26 concept bodies in plain English. No fact, link, number or frontmatter changed.
* **Changed**: the descriptions of the CALM Meta Schema and the documentation site name no bare web address, which the index bullets repeat and markdownlint refuses.
* **Changed**: How the model keeps CALM's form; it now names all six slots that list CALM's key under `aliases`, as `.linkml/docs/about.md` does.
* **Changed**: Knowledge sources map; FINOS's own paths are listed as left out on purpose, with their reason.
* **Added**: CALM Meta Schema (finos/calm-schema).
* **Added**: FINOS Architecture as Code (finos/architecture-as-code).
* **Added**: The CALM LinkML schema.
* **Added**: CALM's JSON Schema files, generated.
* **Added**: Pinned copy of calm-schema v1.3.
* **Added**: FINOS's tree.
* **Added**: [The schema's adapt copy](datasets/adapt-copy.md).
* **Added**: Parity allowances.
* **Added**: Example data.
* **Added**: Neighbour copies.
* **Added**: Generated artefacts.
* **Added**: CALM's own architecture.
* **Added**: CALM CLI.
* **Added**: CALM Hub API.
* **Added**: CLI to CALM Hub.
* **Added**: Publish Architecture.
* **Added**: Access Control (CR-001).
* **Added**: How the fork is laid out.
* **Added**: How CALM's files are generated from the model.
* **Added**: Where the model differs from CALM's files.
* **Added**: How the model keeps CALM's form.
* **Added**: What the model leaves out.
* **Added**: CALM.
* **Added**: Pattern (CALM).
* **Added**: Decorator (CALM).
* **Added**: Alias (of a slot).
* **Added**: Regenerate and test after a schema change.
* **Added**: Take a new release of CALM or FINOS's tree.
* **Added**: Release the schema.
* **Added**: AI covenant.
* **Added**: Licence and attribution.
* **Added**: Security policy.
* **Added**: Documentation site.
* **Added**: Build and test (main.yaml).
* **Added**: Lint and docs (lint-and-docs.yaml).
* **Added**: Upstream watch (upstream-watch.yaml).
* **Added**: Semantic release (semantic-release.yml).
* **Added**: Knowledge librarian (knowledge-librarian.yaml).
* **Added**: Knowledge registrar (knowledge-registrar.yaml).
* **Added**: Knowledge release (knowledge-release.yaml).
* **Added**: Knowledge sync (knowledge-sync.yaml).
* **Added**: Knowledge website (knowledge-website.yaml).
* **Added**: Knowledge sources map.
* **Removal**: the sidecar's example service, now that real concepts stand in its place.
* **Initialization**: Scaffolded the LOKF bundle for calm with placeholder
  services. Real concepts to follow.

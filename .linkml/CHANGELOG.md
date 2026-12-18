# Changelog

All notable changes to this project are documented here. The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/), and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

The `v0.0.0` tag is a baseline, not a release: it marks where versioning starts so the first real release is `0.1.0` rather than `1.0.0`. The schema stays below 1.0.0 until its shape settles, so a breaking change is a minor release.

## [Unreleased]

### Changed

- **The sidecar copies and the skills pin are at Knowledge Trust Ladder [v0.78.0](https://github.com/noelmcloughlin/knowledge-trust-ladder/compare/v0.77.0...v0.78.0).**

## [0.4.1] - 2026-12-16

### Fixed

- **The upstream watch fails only on a calm-schema release tag; a standard's tag, such as `standard-c4-v1.0`, is reported for information.**

## [0.4.0] - 2026-12-16

### Added

- **`CalmFlowDocument`, CALM's flow in a document of its own, and a moment's `predecessor`, `decision-status` and `decision-reason`, with which a timeline branches.**

### Removed

- **A relationship's `protocol` and the `CalmProtocol` enum, which CALM 1.4 removed; a relationship is open, so a document that still sets `protocol` validates.**

### Changed

- **The schema follows calm-schema's v1.4 release: a decorator may target a flow document and leave out `applies-to`, a cron expression may hold steps, ranges and names, and evidence documents are deprecated.**
- **The sidecar copies and the skills pin are at Knowledge Trust Ladder [v0.73.0](https://github.com/noelmcloughlin/knowledge-trust-ladder/compare/v0.71.0...v0.73.0), which mends the failing daily sync and brings the new website style.**
- **The sidecar copies and the skills pin are at Knowledge Trust Ladder [v0.75.0](https://github.com/noelmcloughlin/knowledge-trust-ladder/compare/v0.73.0...v0.75.0).** The release changed `.github/workflows/knowledge-registrar.yaml`, `.github/workflows/knowledge-librarian.yaml`, `.github/workflows/knowledge-release.yaml`, `.github/workflows/knowledge-sync.yaml`, `.lokf/scripts/knowledge-conventions.sh`, `.lokf/scripts/knowledge-conventions.py`, `.lokf/scripts/knowledge-preflight.sh`, `.lokf/scripts/knowledge-apply.py`, `.lokf/scripts/knowledge-report.sh`, `.lokf/scripts/knowledge-sync.sh`, `.lokf/justfile`, `website/assets/css/site.css`, `website/assets/js/site.js`, `website/content/browse/_content.gotmpl`, `website/hugo.toml`, `website/layouts/_partials/icon.html`, `website/layouts/_partials/nav-key.html`, `website/layouts/_partials/pager.html`, `website/layouts/_partials/sidebar.html`, `website/layouts/_partials/vendor.html`, `website/layouts/baseof.html`, `website/layouts/browse/section.html`, `website/layouts/home.html`, `website/layouts/home.llms.txt`, `website/pyproject.toml`, `website/scripts/prepare.sh`, `website/scripts/vendor.sh`, `website/uv.lock`, `.github/workflows/knowledge-website.yaml`, `website/assets/js/browse-worker.js`, `website/assets/js/browse.js`, `website/layouts/_partials/browse-classes.html`, `website/layouts/_partials/browse-named.html`, `website/layouts/_partials/quick-start.html`, `website/layouts/browse/page.html` and `website/scripts/data-db.py` here.
- **The sidecar copies and the skills pin are at Knowledge Trust Ladder [v0.76.0](https://github.com/noelmcloughlin/knowledge-trust-ladder/compare/v0.75.0...v0.76.0).** The release changed `.lokf/scripts/knowledge-preflight.sh`, `.lokf/scripts/knowledge-sync.sh`, `website/.gitignore`, `website/hugo.toml`, `website/layouts/_markup/render-codeblock-mermaid.html`, `website/layouts/_partials/vendor.html`, `website/scripts/build.sh`, `website/scripts/prepare.sh`, `website/scripts/vendor.sh` and `.github/workflows/knowledge-website.yaml` here.
- **The sidecar copies and the skills pin are at Knowledge Trust Ladder [v0.77.0](https://github.com/noelmcloughlin/knowledge-trust-ladder/compare/v0.76.0...v0.77.0).** The release changed `.github/workflows/knowledge-librarian.yaml`, `.github/PULL_REQUEST_TEMPLATE/knowledge-sync.md`, `.lokf/scripts/knowledge-preflight.sh` and `.lokf/scripts/knowledge-sync.sh` here. The sync also wrote the template over a local edit of `.github/workflows/knowledge-website.yaml`.

## [0.3.3] - 2026-11-30

### Fixed

- **An upstream-watch report too long for an issue is cut below GitHub's limit, and the whole report goes on the run's summary page.**

### Changed

- **The sidecar copies and the skills pin are at Knowledge Trust Ladder [v0.71.0](https://github.com/noelmcloughlin/knowledge-trust-ladder/compare/v0.66.0...v0.71.0).** The sync also brings the release's workflows, which a scheduled sync holds for a person.

## [0.3.2] - 2026-11-16

### Fixed

- **Each GitHub release carries its changelog section as its body**: semantic-release asks for the notes again after the changelog commit, and `changelog-release.mjs notes` now answers with the promoted section instead of the empty Unreleased one.

## [0.3.1] - 2026-11-16

### Changed

- **The release tools are in `.release/`**, outside `.github/`, where Dependabot's pull requests for them were refused.

## [0.3.0] - 2026-11-15

### Added

- **`scorecard.yml` publishes this repository's OpenSSF Scorecard.**

### Changed

- **The knowledge website is built with Hugo from the ktl-website templates**, set by `website/site.toml`, in place of the Astro site.
- **The bundle's sidecar and the website's tools require Python 3.11 or later**, as KTL's templates do.

### Security

- **The sidecar copies are at Knowledge Trust Ladder [v0.66.0](https://github.com/noelmcloughlin/knowledge-trust-ladder/blob/v0.66.0/CHANGELOG.md), and `.lokf/pyproject.toml` pins `ktl==0.66.0`**, which the librarian installs its skill from.

## [0.2.0] - 2026-11-07

### Added

- **The schema as RDF Turtle and the merged schema**, in `project/rdf/` and `project/linkml/`, from `just gen-rdf` and `just gen-merged-schema`.

## [0.1.3] - 2026-11-07

### Fixed

- **Dependabot no longer opens pull requests on FINOS's tree.** It had opened one to move FINOS's `@sveltejs/kit` from 2.70.2 to 3.0.0, which could only fail the test that holds FINOS's files to the merged commit. `.github/dependabot.yml` now ignores every dependency in each directory where FINOS keeps an npm or Maven manifest, and two tests hold those directories, and the github-actions entry's exclusions, to FINOS's tree.

## [0.1.2] - 2026-11-07

### Fixed

- **The knowledge librarian workflow can install its skill.** KTL v0.62.0's install step lists the skill in the checkout's `.git/info/exclude`, so FINOS's root `.gitignore` stays as upstream has it. Under v0.61.0 the workflow stopped before the agent ran.

### Security

- **The sidecar copies and the skills pin are at Knowledge Trust Ladder [v0.62.0](https://github.com/noelmcloughlin/knowledge-trust-ladder/compare/v0.61.0...v0.62.0).** The release changed the librarian, registrar, release, sync and website workflows, `.lokf/scripts/knowledge-librarian.sh`, `.lokf/scripts/knowledge-sync.sh` and the site's `package.json` and lockfile here.

## [0.1.1] - 2026-11-06

### Fixed

- **The knowledge bundle's revision pins name commits on `main`.** The squash merge of #1 left 37 concepts naming the branch's commits, so the knowledge release failed and 0.1.0 has no bundle or schema attached. Fifteen now name the squash commit, which holds their cited files unchanged, and 22 carry no pin, since their files changed after they were read. This release carries the assets.

## [0.1.0] - 2026-11-06

### Added

- **A schema of CALM 1.3**, one module per file of calm-schema's v1.3 release, with `Calm` classes that keep CALM's keys as aliases and CALM's descriptions word for word.
- **CALM's JSON Schema files, generated from the schema**, in `meta/` at CALM's addresses, which `scripts/calm_meta.py` writes.
- **A JSON-LD context with CALM's keys**, `meta/calm.context.jsonld`, so a CALM document expands to RDF under the schema's IRIs without renaming.
- **Parity tests** that hold `meta/` to CALM's own files: every address CALM's files name, the same verdict on each CALM document in FINOS's tree and calm-schema's release and on their mutations, and each remaining difference listed with its reason in `parity/`.
- **A weekly watch** of calm-schema's tags and FINOS's main, against calm-schema's v1.3 files under `upstream/` and a list of every file of FINOS's merged commit.
- **`.lokf/schema/calm.yaml`, the schema's `lokf adapt` copy.** The knowledge release attaches it as `schema-<tag>-calm.yaml`.
- **The repository's Knowledge Trust Ladder (KTL) knowledge bundle and its sidecar automation**, from the KTL v0.61.0 templates with the lokf floor at 0.9.0, and a knowledge website that replaces the mkdocs site.
- **The governance files**: SECURITY.md, AI_COVENANT.md, NOTICE and the CONTRIBUTING checklist.

### Changed

- **The bundle's schema files sit in `.lokf/schema/`**: `lokf.yaml` and the adapt copy, as KTL's main branch lays them out. The knowledge release workflow and the sidecar preflight carry KTL #325's change to read that folder until a KTL release does, and the next sync replaces them.
- **The schema project moved from `linkml/` to `.linkml/`**, the sidecar layout, and `linkml_schema` at the root links to the schema's folder.
- **The schema follows calm-schema's v1.3 release.** The converter read CALM 1.2 from the monorepo's `calm/release/`, which FINOS has since moved to calm-schema.
- **Pin linkml and linkml-runtime at 1.12.1.** PyPI publishing and the docs preview stay off.

### Removed

- **The converter, its overlay, the patched generators and the twelve SSSOM sets.** Every SSSOM row was marked `semapv:LLMBasedMatching`, and none stated a mapping CALM makes. `git show 7d5c4f33` holds what went.

## [0.0.0] - 2026-11-06

### Added

- **The baseline**: this fork's merge of FINOS's tree, which the `v0.0.0` tag marks.

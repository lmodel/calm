---
type: Service
id: https://w3id.org/lmodel/calm/knowledge/workflows/scorecard
genre: reference
title: Scorecard (scorecard.yml)
description: The workflow that runs the OpenSSF Scorecard analysis on a push to `main`, every Tuesday, and on dispatch, and uploads the findings to code scanning.
resource: .github/workflows/scorecard.yml
sources:
  - id: scorecard-schedule
    resource: .github/workflows/scorecard.yml
    title: the schedule
    excerpt: 'cron: "17 5 * * 2" # Tuesdays at 05:17 UTC'
  - id: scorecard-upload
    resource: .github/workflows/scorecard.yml
    title: the upload step
    excerpt: Add the findings to code scanning
generated:
  by: process:ktl-librarian
  at: "2026-12-15T21:40:48Z"
status: draft
---

# Scorecard (scorecard.yml)

The workflow runs on a push to `main`, every Tuesday, and on dispatch.[^scorecard-schedule] It publishes the OpenSSF Scorecard result and uploads the findings to code scanning.[^scorecard-upload]

[^scorecard-schedule]: .github/workflows/scorecard.yml, the schedule
[^scorecard-upload]: .github/workflows/scorecard.yml, the upload step

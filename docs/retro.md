# Retrospective decisions

## Kept

### 2. Make mechanical rules executable
- Evidence: `docs/log.md:15` records Sonar finding missing `<title>` tags; `docs/log.md:16` records the PR #20 fix; commit `fde6f49` added explicit title tags. `docs/log.md:24` records a UTF-8 BOM breaking the build; commit `8e1b0a9` removed the BOM; commit `a19e28d` added the prose rule.
- Applied: `SourceEncodingTests` scans every file under `src/` and proves the detector with a `@TempDir` file that starts with a BOM. `PageTitleTests` already enforces titles. The BOM and title prose rules were removed from `AGENTS.md`.

### 5. Hand off before WIP when context runs out
- Evidence: `docs/log.md:23` records the Big Pickle limit reached mid-ticket and a WIP commit; commit `64e355d` is that WIP. `docs/log.md:24` records the model switch.
- Applied: `AGENTS.md` now requires `@handoff` first, with tests run, failing state and exact next step, saved under `docs/handoffs/` before any WIP commit.

## Rejected

- 1. Red-first TDD was rejected because it would edit Pocock's shared skills.
- 3. Commit authority was rejected because it did not cost the most time.
- 4. Superseded ADR filtering was rejected because it would edit Pocock's shared skills.
- 6. Visual acceptance was rejected because it did not cost the most time.
- 7. Maven wrapper checksum was rejected because it adds a checksum risk to CI.

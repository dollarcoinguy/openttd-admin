---
name: doRelease
description: Generate a CHANGELOG.md entry, README badge updates, and a semantic commit message for the next tagged release. Use when the user runs /doRelease or asks to prepare a release.
disable-model-invocation: true
---

Generate `CHANGELOG.md` and a semantic commit version message for the next tagged release.

Use only `sgrep` to read project code context (do not use `sed`, `cat`, `head`, `tail`, or similar).
Never open `.csv` files unless the filename contains `_sample`.

1. Determine the semantic commit type (Conventional Commits) from the changes since the last tag
   (`git describe --tags --abbrev=0`; include staged and unstaged changes).
2. Update badges and version references appropriately in `README.md`.
3. Add a new entry (version, date, one-line blurb, and Added/Changed/Fixed bullets) at the top of
   `CHANGELOG.md`, matching the existing format.
4. Generate a full-length semantic commit description, including the full commit message, as part of
   the output.
5. Format the commit message ready to be committed, with a title and each major change as a bullet point,
   wrapped at 80 columns.
6. If this is going to be a tagged release (currently working on the `main` branch), prepend the text
   `release <x.x.x> --` before the commit description and after the commit type, replacing `x.x.x`
   with the next expected semantic version matching the commit type.
7. Write the commit message to `commit-description.md` at the repository root, overwriting any previous
   version. Write the raw message only (no code fence, heading, or other Markdown wrapper), so the file can
   be used directly with `git commit -F commit-description.md`. The file is gitignored; never stage it.
8. Also show the commit message in the final output as a formatted text block, and mention that it can be
   committed with `git commit -F commit-description.md`.

Do not commit or tag unless asked.

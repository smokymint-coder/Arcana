# ARCANA — Illustrated Redesign Branch

Branch: `arcana/redesign-illustrated`

This branch is the dedicated visual rebuild track. It does not replace `arcana/development`.

## Approved art direction
- Painterly, hand-illustrated high fantasy; storybook warmth and elegant western fantasy character design.
- No anime, manga, chibi, anime facial conventions, or photorealism-first visuals.
- Deep plum / midnight blue / violet environments, warm antique gold, muted parchment and botanical accents.
- Rich but readable UI: ornamental framing for major moments, restrained surfaces for dense tracker data.
- Life Tracker remains the primary product; RPG presentation supports, never obstructs, daily tracking.
- Russian and English must both fit without clipping.

## Screen-by-screen production targets

### Today
- A true painted environment as the adaptive diary hero.
- Keep greeting, character name, level and XP legible over a subtle dark scrim.
- Compact completion metrics; goals, daily steps, focus and plan remain practical, scannable and functional.
- The illustrated header must not push the working plan too far down the screen.

### Journal
- Magical archive / grimoire treatment with paper-like reading surfaces.
- Calendar remains the visual anchor; activity markers, selected day and analytics must remain clear.
- Notes and habit history stay editable and persisted.

### World
- Painted atlas / regional map with distinct region art and clear locked/unlocked states.
- Walking distance remains the unlock input; expeditions and rewards stay functional.
- Avoid presenting unavailable campaigns, NPC systems or social features as implemented.

### Hero
- Original illustrated portrait and configurable appearance; equipment, attributes, resources and progression shown in clear data panels.
- Portrait choices must be actual illustrated assets, not only generic icons.

### Sanctum
- Painted tower / cozy magical workshop environment with distinct room illustrations.
- Existing backup, language and sound controls remain easy to reach.
- Locked or future systems must be labelled honestly.

## Implementation record
- [x] Created a separate branch from the current development branch.
- [x] Added an original painterly moonlit citadel / valley artwork as an Android drawable resource.
- [x] Replaced the geometric Today header placeholder with the painted artwork, preserving dynamic name, level, XP and RU/EN text.
- [x] Refined shared tracker cards, metric tiles and section headers.
- [ ] Create and integrate separate original illustrations for Journal, World map, Hero portrait, Sanctum interior, NPCs, familiars and artifacts.
- [ ] Complete screen-specific layouts and states across all five tabs.
- [ ] Verify on a physical Android device at small and large screen sizes.
- [ ] Run visual regression and interaction checks; confirm local tracker data survives upgrades.
- [ ] Publish a new APK only after the branch build succeeds and the visual pass is reviewed.

## Important
The first artwork integration is a real in-app resource, not a mockup. It is not yet a complete production art pack or a finished redesign of every screen. Keep this status accurate in future updates.

# ARCANA — The Living Grimoire
A world shaped by your actions.

## Product principles
- Life Tracker first; RPG is an optional layer over real-life actions.
- Life Mode remains useful without quests, lore, rewards, or sound.
- Adventure Mode can be enabled at any time; both modes share the same activity data.
- Russian and English are first-class languages.
- Offline-first by default. No health-provider integration or health permissions in the current scope.
- Every visible control must have a real action; unfinished systems must be clearly labelled rather than presented as working.

## Approved experience
- Visual direction: stylized high fantasy with beautiful painterly illustration as the primary look, a measured storybook/cartoon influence, and realistic material/lighting details only as accents.
- Art direction guardrails: no anime, manga, chibi, anime-style eyes, or anime character proportions; avoid photorealism as the dominant look. Prefer expressive western-style fantasy illustration, rich painted environments, elegant stylized characters, ornate illustrated objects, and a cohesive premium RPG interface.
- Visual balance target: roughly 65% painterly fantasy illustration, 25% storybook/stylized cartoon influence, and 10% realistic material/lighting detail. This is an art-direction guide, not a literal asset quota.
- Audio: optional music and sound effects, independently switchable.
- Economy: resources, rarity, crafting, recipes, and merchants.
- Story: adaptive campaigns, free exploration, and user-authored quest lines.
- Character: customizable appearance, clothing, equipment, skills, and companions.

## Product areas
1. TODAY — tasks, habits, daily steps, focus timer, goals, schedule, and quick capture.
2. JOURNAL — notes, calendar, habit history, activity history, and analytics.
3. WORLD — map, travel progress, expeditions, campaigns, locations, NPCs, and events.
4. CHARACTER — appearance, equipment, attributes, disciplines, skills, and familiars.
5. SANCTUM — tower rooms, crafting, alchemy, collections, inventory, settings, and audio.

## Approved world systems
- Campaigns: The Shattered Atlas; The City That Forgot Time; The Wildroot Covenant; The Academy of Ashes; The Sea of Stars.
- Disciplines: Arcana, Alchemy, Exploration, Wisdom, Crafting, Companionship.
- Collectibles: artifacts, bestiary, herbarium, recipes, and relic sets.
- Social/story: NPC relationships, branching dialogue, guilds, seasonal events, weather, and calendar.
- Player creativity: custom stories, quest lines, and a world-map editor.
- Home: a customizable mage tower with library, laboratory, observatory, treasury, garden, portal, and companion rooms.
- Long-term concepts: Dream Realm, Fate System, Memory Palace, and Legacy System.

## Delivery plan and status
### Foundation — in progress
- [x] Kotlin + Jetpack Compose Android application.
- [x] Russian/English language toggle.
- [x] Local persistence for core tracker data.
- [x] Task, habit, and quest check-ins with XP.
- [x] Focus timer.
- [x] Manual daily step entry, map-distance conversion, and milestone XP.
- [x] No Huawei Health SDK, provider permissions, or Huawei app registration requirement.
- [x] Optional built-in sound effects with an in-app toggle.
- [ ] Verify a clean Android build and install/run the APK on a physical device.
- [x] Add a confirmation step before deleting tasks, habits, and quests.
- [ ] Harden date rollover, editing, validation, backup, and data migration.

### Life Tracker — next
- [x] Habit recurrence options (daily, weekdays, weekly, and user-selected weekdays) with schedule-aware streak calculation.
- [x] Persistent per-habit completion dates and current streak display (initial history foundation).
- [x] Monthly habit calendar with completion-day indicators and overview counts; full task calendar/schedule view remains pending.
- [x] Task/habit/quest categories, priority levels, and optional due dates in the create flow; editable metadata, goals, and reminders remain pending.
- [x] Activity history for habits, tasks, and quests, with selectable-day calendar agenda and weekly/monthly completion summaries (initial analytics).
- [x] Local JSON export/import backup for the app preference data, with restore confirmation.
- [ ] Reliable background focus timer and notification controls.
- [x] Clarify Today plan: undated, due-today, and overdue tasks stay in today's list; future-dated tasks appear in a separate Upcoming section.

### RPG foundations
- [x] Character attributes, level-based attribute points, and progression disciplines.
- [x] Persistent inventory, equipment slots, item rarity, consumables, merchant purchases, and expedition rewards.
- [x] World atlas with named regions, distance-based unlock conditions, and travel milestones.
- [x] Persistent expeditions, three-stage encounters, rewards, and a short chained story arc.
- [x] Persistent gold/crystal resources, merchant prices, crafting recipe, and encounter reward loop.

### World and narrative
- [ ] Campaign chapters and branching choices.
- [ ] NPC profiles, dialogue, affinity, and companion quests.
- [ ] Seasonal events, world calendar, and dynamic encounters.
- [ ] Custom story and quest editor.

### Sanctum and crafting
- [ ] Functional tower rooms and upgrades.
- [ ] Crafting recipes, ingredients, alchemy, and merchants.
- [ ] Artifact, bestiary, and herbarium collections.
- [ ] Familiars, pets, and companion progression.

### Polish and release
- [x] Establish the visual art direction and mixed-palette / rich-density / hybrid-interface design system in `VISUAL_ART_DIRECTION.md` and `DESIGN_SYSTEM.md`.
- [x] Specify all five destination screens (Today, Journal, World, Character, Sanctum), including layout, interaction states, and accessibility requirements.
- [x] Define shared draft color tokens, typography direction, component language, responsive rules, brand identity, and visual QA criteria.
- [x] Add the visual asset inventory and production sequence in `DESIGN_ASSET_PLAN.md`.
- [x] Create a unified five-screen concept showcase for design discussion; it is a visual reference, not an implemented UI.
- [x] Specify detailed screen-by-screen mockup layouts and interaction states for all five destinations in `DESIGN_MOCKUPS.md`.
- [ ] Create separate high-fidelity visual mockups for Journal, World, Character, and Sanctum, then refine Today; produce original painterly fantasy assets / illustrated environments; keep cartoon influence elegant and avoid anime/manga conventions.
- [x] Define and document the approved art direction in `VISUAL_ART_DIRECTION.md`.
- [x] Begin UI polish with layered fantasy card surfaces and ornamental section headers.
- [ ] Original visual assets, illustrations, animation, and accessibility pass.
- [ ] Licensed/original ambient music and separate music/effects controls.
- [ ] UI, persistence, and progression tests.
- [ ] Release signing, privacy review, and installable release APK.

## Visual art direction — approved
- Primary style: polished painterly/stylized high fantasy; beautiful drawn illustration rather than photorealistic rendering.
- Secondary influence: tasteful storybook and western-cartoon expressiveness, especially in silhouettes, creatures, props, and environmental storytelling.
- Realism is limited to supporting material cues (metal, leather, stone, fabric, lighting); it must not dominate the overall image.
- Explicit exclusions: anime, manga, chibi, anime facial conventions, and photorealism-first presentation.
- Apply consistently to the app icon, onboarding, Today/Journaling UI accents, map, locations, character portraits, NPCs, familiars, artifacts, and campaign illustrations.

## Current implementation note
The current Android app is an early foundation, not a finished game. Sound effects use Android's built-in tone generator; background music is not yet implemented. Manual step rewards use the highest recorded daily total to avoid duplicate distance and XP when the user edits the entry downward and later corrects it upward.


## RPG foundations implementation note
The first playable RPG foundation is now connected to the Character and World tabs. Character progression uses one attribute point per level; equipment modifies attack and defence; inventory and equipped slots persist locally. The World atlas unlocks five named regions from accumulated walking distance, and a three-encounter expedition grants gold, materials, gear, crystals, XP, and exploration discipline progress. A crossroads merchant sells gear and consumables; a simple potion recipe consumes herbs and ore. This is a functional first RPG loop, not yet the full campaign, tactical combat, or complete economy. UI/device testing remains required.


## Life Tracker implementation note
Habit completions are recorded as date-keyed history in local preferences, independently of the current checked/unchecked state. The Journal displays completion totals, schedule-aware streaks (daily, weekdays, weekly), a monthly calendar highlighting days with at least one habit completion, and overview counts. Tasks, habits, and quests can store a category, priority, and optional due date at creation. The Journal calendar now includes due dates and recorded activity for all entry types, selectable-day agenda, and initial weekly/monthly summaries. Measurable goals and local JSON backup/restore have been added. Notifications, custom tracker types, advanced analytics, and expanded scheduling remain outstanding pending build and device validation.


## Design progress update
- [x] Record user approval of the overall visual direction and five-screen concept.
- [x] Add individual art-direction briefs for Journal, World, Character, and Sanctum to `DESIGN_MOCKUPS.md`.
- [x] Expand the reusable illustration and icon asset briefs in `DESIGN_ASSET_PLAN.md`.
- [ ] Create separate high-fidelity mockup images for each of the four remaining screens and refine Today at production dimensions.
- [ ] Produce the original reusable illustration and UI asset library.
- [ ] Complete small-screen RU/EN visual QA and accessibility review.


### Concept-art batch status
- [x] Generate a wide world-atlas terrain reference.
- [x] Generate a five-screen visual / asset-family showcase reference.
- [x] Record concept-art scope and production caveats in `DESIGN_ASSET_PLAN.md`.
- [ ] Create separate canonical hero, familiar, and tower-room illustrations at production aspect ratios.
- [ ] Redraw/export individual icons and map markers as clean reusable assets.
- [ ] Validate final assets at target Android densities and integrate only after design QA.


### Individual master concept references
- [x] Generate a dedicated canonical hero portrait reference.
- [x] Generate a separate familiar family concept reference.
- [x] Generate tower / room concept references within the combined art boards (individual room masters still outstanding).
- [ ] Prepare production-ready isolated icon and item assets; concept sheets are not final exports.

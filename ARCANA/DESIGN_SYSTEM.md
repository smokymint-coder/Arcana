# ARCANA — Design System
## Approved visual and interaction specification

Status: approved design direction; implementation intentionally paused until screen designs are reviewed.
Product priority: Life Tracker first, RPG as an optional motivational world layer.
Languages: Russian and English.

## 1. Design pillars
- Rich, illustrated fantasy atmosphere with a practical, modern productivity core.
- Mixed palette: each product area has its own color mood, while shared typography, spacing, controls, iconography, borders, and illustration treatment keep the app coherent.
- Rich visual density: layered cards, ornaments, emblems, textures, and contextual illustrations; never sacrifice scanability or touch usability.
- Mixed illustration approach: painterly environments + storybook/cartoon character and creature design + selective detailed material rendering.
- Hybrid interface: modern, fast tracker patterns inside a fantasy visual language. Avoid making routine actions feel like navigating a role-playing game.
- No anime, manga, chibi, anime facial conventions, or photorealism-first art.

## 2. Color architecture
Use semantic tokens rather than hard-coded colors. The following are starting palette families, not final hex values.

| Area | Mood | Main surfaces | Accent |
|---|---|---|---|
| Today / Life | Warm parchment, muted plum | Soft parchment and deep ink cards | Antique gold, sage |
| Journal | Archive / spellbook | Aged paper, ink, muted violet | Brass, botanical green |
| World | Enchanted landscape | Deep forest, dusk blue, atmospheric gradients | Luminous teal, gold |
| Character | Heroic / personal | Plum, midnight blue, warm neutral | Gold, jewel tones |
| Sanctum | Cozy magical workshop | Deep aubergine, wood, stone, candlelit neutrals | Amber, emerald, crystal |
| Seasonal events | Rotating seasonal palette | Shared base surfaces | Seasonal accent only |

Rules:
- Light and dark treatments may coexist by section, but each screen must have consistent contrast.
- Keep status colors semantic and consistent (success, warning, overdue, locked); never rely on color alone.
- Gold is a highlight, not the default color for every control.
- Preserve a restrained neutral surface for dense data and long reading.

## 3. Typography and information hierarchy
- Primary data font: highly legible modern sans serif.
- Display font: distinctive fantasy serif or elegant display face for world names, chapter titles, and major section headings only.
- Numeric values (XP, steps, streaks, duration, goal progress) use stable, highly legible numerals.
- Hierarchy: screen title → section title → item title → supporting metadata.
- Avoid decorative fonts for task names, dates, instructions, or small labels.
- RU/EN layouts must be tested for text expansion and line wrapping.

## 4. Layout, density, and surfaces
- Rich does not mean crowded: use clear grouping, whitespace between sections, and predictable alignment.
- Cards may use layered borders, subtle texture, shallow depth, corner ornaments, and small emblem illustrations.
- Keep key daily actions visible without scrolling where practical.
- Use compact rows for repeatable tracker items; reserve large artwork for headers, world locations, character, and meaningful rewards.
- Maintain consistent spacing scale, corner radii, elevation, and touch target sizes.
- Avoid decorative frames around every single control.

## 5. Shared component language
- Primary action: clear filled control with strong contrast and one obvious action.
- Secondary action: quieter outlined or tonal control.
- Destructive action: distinct warning treatment and confirmation for irreversible deletion.
- Tracker row: completion control, title, optional due date/priority, and concise progress or recurrence metadata.
- Progress: labeled bar or ring with numeric value; always communicate what is being measured.
- Reward: show XP/resource delta, reason, and whether it has already been claimed.
- Empty state: small contextual illustration + plain-language explanation + one useful next action.
- Locked content: visibly locked and labelled as future/unavailable; never imply it is functional.
- Dialogs and bottom sheets: short, focused, dismissible, and consistent across sections.

## 6. Navigation and screen architecture
Five persistent destinations remain:
1. TODAY — daily tasks, habits, steps, focus, goals, quick capture.
2. JOURNAL — calendar, activity history, habit history, summaries, analytics.
3. WORLD — illustrated atlas, travel progress, expeditions, campaign, events.
4. CHARACTER — portrait, appearance, equipment, attributes, disciplines, companions.
5. SANCTUM — tower, crafting, collections, inventory, settings, audio.

Navigation rules:
- TODAY is the default landing screen and fastest route to core tracker actions.
- Tracker data is shared between Life and Adventure contexts; do not create duplicate task/habit records for RPG.
- Adventure content must never block access to daily tracking.
- Use a clear back path and preserve tab context when opening details.

## 7. Screen specifications

### TODAY — the daily command center
Purpose: understand the day and complete actions quickly.

Approved composition:
- Illustrated diary layout: the screen feels like opening a personal magical daily journal, not a generic dashboard.
- Adaptive header changes its greeting, lighting, and decorative mood by time of day (morning / daytime / evening / night). It must not infer weather or location.
- The character appears integrated into the header illustration as a small cameo, not as a separate oversized portrait competing with the tracker.
- Date and greeting remain clear; level and XP are present but visually secondary.
- A compact, optional “Focus of the day” block sits below the header. It can be edited or dismissed and must never be required to use the planner.
- “Plan for today” is the main working area: tasks and habits with clear completion controls, due time, priority, and recurrence metadata. It must be obvious what the phrase means and what needs doing next.
- Quick actions: add task, add habit, start focus.
- Daily steps entry shows the entered step count, converted map distance, and XP in a transparent, understandable way.
- Goals show measurable progress and an explicit completion reward state.
- Optional compact adventure prompt appears after tracker essentials, never above the daily plan.

Content order:
1. Adaptive illustrated diary header with date, greeting, character cameo, compact level/XP.
2. Optional compact Focus of the day.
3. Plan for today — tasks and habits.
4. Quick actions.
5. Daily steps and map progress.
6. Goals and reward status.
7. Optional adventure prompt.

Required states and behavior:
- Empty day, partially complete, all done, overdue item, no goals, goal achieved/reward claimed.
- Focus of the day can be edited, collapsed, or hidden without affecting tasks and habits.
- “Plan for today” must explain its contents with clear section labels, counts, and empty-state guidance.
- Goal completion grants its reward once only; claimed state persists and is visible.
- Header decoration and character artwork must not push the main tracker content too far below the fold.
- On small screens, preserve the order and make the tracker usable without excessive scrolling.

### JOURNAL — the personal archive
Purpose: help the user understand progress over time, notice patterns, and reflect without turning the screen into a wall of charts.

Approved visual direction:
- The screen resembles a beautifully kept magical archive / spellbook: warm paper surfaces, ink-like text, muted violet details, brass markers, and restrained botanical accents.
- The calendar is the main visual anchor. Decorative details stay around its edges and never reduce date legibility.
- Use a hybrid layout: illustrated section header, practical calendar and filters, then compact analytical cards.
- Keep the same component language as Today, but make Journal calmer and more reflective.

Content order:
1. Archive header with month/year and a small changing seasonal or botanical motif.
2. Month calendar with clear navigation and a visible selected date.
3. Compact legend and filters: All, Habits, Tasks, Goals, Notes.
4. Selected-day activity list, grouped by time or type when useful.
5. Period summary switch: Week / Month.
6. Analytics cards: completion rate, habit consistency, focus time, steps, and goal progress.
7. Habit insight/detail entry and journal notes.

Calendar behavior:
- Each date cell remains uncluttered; use small dots, corner marks, or subtle fills to show activity types.
- Distinguish completed habits, completed tasks, due items, and days with notes without relying on color alone.
- Selecting a date updates the agenda below without leaving the screen.
- Today and the selected date have distinct treatments.
- Month navigation must preserve the selected day where possible and explain when a date is outside the visible month.
- Provide a clear empty state for dates with no activity and a one-tap route to add a note or task.

Selected-day agenda:
- Show the date in a human-readable heading and a concise completion count.
- Each entry links back to its source task, habit, goal, or note.
- Completion state and timestamps are visible where relevant.
- Filters must be reversible and must not hide the fact that other activity exists.
- Editing or deleting an entry follows the same confirmation and persistence rules as elsewhere.

Analytics:
- Week / Month is a clear segmented switch; every chart states its period, unit, and what is counted.
- Use simple bars or lines with readable labels, not decorative chart effects.
- Completion rate must define its denominator (scheduled items, not every item ever created).
- Habit consistency respects each habit's recurrence schedule; unscheduled days are not failures.
- Focus time shows total duration and, where possible, session count.
- Steps show daily totals and period trend; map distance and XP can be shown as secondary RPG context.
- Goal progress shows current value against target and whether the completion reward was claimed.
- Avoid misleading averages when there is insufficient data; explain “not enough data yet”.

Habit detail:
- Show recurrence schedule, current streak, best streak, completion history, and a calendar heatmap or compact history grid.
- Missed days count only when the habit was scheduled.
- Allow switching between habits without losing the selected period.
- Show a short, factual insight only when supported by recorded data; do not invent motivational diagnoses.

Journal notes:
- Notes are readable on a calm paper-like surface with minimal decoration behind text.
- Notes can be associated with a date and optionally linked to a task, goal, or habit.
- Empty state invites a short reflection but never forces daily journaling.

Required states and quality:
- No activity yet, date with no entries, partially completed day, fully completed day, filtered-empty result, and insufficient analytics data.
- Support long Russian labels, small screens, large text, and accessible chart descriptions.
- Do not fabricate historical records; imported backup data and locally recorded events must be distinguishable when needed.

### WORLD — the living atlas
Purpose: turn real-life movement and completed actions into a sense of travel and discovery, while keeping the map a motivating layer rather than a replacement for the tracker.

Approved visual direction:
- A large, painterly illustrated atlas: layered forests, mountains, lakes, ruins, coastlines, distant towers, hand-painted paths, and small storybook details.
- The world should feel like a cohesive place with geography and atmosphere, not a collection of unrelated fantasy cards.
- Use deep forest greens, dusk blues, muted stone, luminous teal, and antique-gold route markers.
- Region labels, current position, route, and unlock status must remain readable above the artwork.
- Avoid anime styling and photorealistic landscapes; use the established painterly/storybook art direction.

Content order:
1. World title and a compact travel summary: total distance, current region, next milestone.
2. Main atlas with current position and visible routes.
3. Selected region panel with illustration, name, short lore, progress, and available action.
4. Active expedition / campaign card, if one is underway.
5. Discovery log and recently unlocked places.
6. Optional events or side-story entry points.

Map and travel behavior:
- Walking steps entered in Today remain the source of travel progress; do not ask the user to enter the same steps again.
- Show the conversion from steps to distance in a transparent, configurable rule, with the current value and next milestone visible.
- Explain exactly how XP and any travel rewards are earned; avoid hidden multipliers.
- Distinguish explored, currently reachable, locked, and discovered-but-not-visited places with both icon/shape and text.
- Tapping a region opens its detail without losing the map position or current route.
- Routes show progress toward the next destination and do not imply GPS tracking.
- If there is no step data for a day, show a neutral prompt to add steps in Today; never invent movement.
- Milestone rewards are granted once and have a persistent claimed state.

Region detail:
- Show a prominent original environment illustration, region name, concise lore, unlock condition, travel progress, and what can be done there.
- Clearly separate available actions from future/locked content.
- Show discovered points of interest as named locations with short descriptions.
- A locked region explains the exact requirement to unlock it and how to make progress.
- No fake “Explore” action: if a location is decorative or not implemented yet, label it as a preview / coming later.

Expeditions and story:
- Active expedition card shows chapter/expedition title, current stage, completed stages, and next action.
- Before starting, explain estimated effort or stages, possible rewards, and any resource cost.
- Adventure progress may be linked to tracker activity, but must never require the user to complete arbitrary real-life tasks to access core app features.
- Story choices should be clear, meaningful, and saved; show consequences before irreversible choices where practical.
- Provide pause/resume and a clear completion summary with earned rewards.
- Side quests and seasonal events appear as optional content and never displace the travel map.

Discovery log:
- Record actual unlocked regions, completed expeditions, found artifacts, and story milestones.
- Each entry includes a date and a route to revisit its location or related collection.
- Empty state explains how discoveries happen without pretending the user has already found anything.

Required states and quality:
- First visit / no steps yet, active travel, approaching milestone, region unlocked, expedition active, expedition complete, no active story, and locked destination.
- Ensure map labels and controls remain usable on small screens; offer a list view of regions as an accessible alternative to map-only navigation.
- Do not require network access or location permissions for step-based travel.
- Preserve the same progress and reward rules across Today, World, and Journal.

### CHARACTER — the hero's journal
Purpose: make the character feel personal and rewarding to develop, while keeping statistics, equipment, and progression easy to understand.

Approved visual direction:
- A beautifully illustrated character portrait is the visual anchor: painterly fantasy rendering with expressive storybook proportions, detailed clothing and materials, and a coherent original art style.
- No anime/manga facial conventions, oversized anime eyes, chibi proportions, or photorealistic portrait treatment.
- The hero is shown against a restrained atmospheric backdrop that changes subtly with chosen theme or progression; the backdrop must not compete with controls.
- Use warm parchment and muted neutral panels for information, with plum, midnight blue, antique gold, and jewel-tone accents.
- Character art should feel like a personal illustrated RPG profile, not a generic avatar picker.

Content order:
1. Hero portrait panel with character name, chosen title, level, XP progress, and a clear edit-appearance action.
2. Compact progression summary: available attribute points, current discipline, and key derived stats.
3. Section navigation: Appearance / Equipment / Attributes / Disciplines / Companions.
4. Contextual content for the selected section.
5. Recent level-up, equipment, or companion activity where useful.

Appearance:
- Allow the user to choose from coherent original options: face/portrait base, hairstyle, hair color, skin tone, eye color, clothing, and a small set of accessories, as the asset library supports them.
- Present choices as visual thumbnails with names or accessible labels; selected choices have a clear outline/check state.
- Preview changes before applying and provide a reset-to-saved-look action.
- Keep the character recognizably consistent across portrait, map cameo, expedition scenes, and reward moments.
- If a choice category has no actual art assets yet, show it as unavailable or coming later; never present a non-functional picker.
- Avoid implying unrestricted character creation if the available options are a limited preset set.

Equipment:
- Use clear slots with illustrated item thumbnails: head, body, hands, accessory, and other supported slots.
- Each equipped item shows rarity, name, and relevant effect in plain language.
- Selecting an item opens a comparison against the currently equipped item, with exact stat deltas and any set or special effects.
- Equip/unequip actions require clear feedback and update derived stats immediately.
- Locked slots and unavailable item types are explicitly labelled rather than appearing interactive.

Attributes and progression:
- Show level, current XP, XP needed for the next level, and available attribute points.
- Explain each attribute in plain language and show both base value and any equipment bonus where applicable.
- Spending a point previews the resulting value before confirmation; prevent spending more points than are available.
- Level-up feedback lists the points or unlocks received and offers a clear next action.
- Keep progression history factual and persistent; do not silently reset or overwrite a build.

Disciplines and skills:
- Present magical disciplines as a small, readable set of paths with distinct iconography and color accents.
- Each skill card states its effect, requirement, current rank, and next-rank cost.
- Locked skills explain the exact level, item, or prerequisite required.
- Do not show a skill as usable until its effect is implemented and its state can be saved.

Companions:
- Give each available companion an original storybook-style portrait, name, short personality description, and role.
- Show relationship/progression only when supported by saved interactions.
- Companion abilities and bonuses must state their exact effect and whether they are active.
- Empty state introduces how companions may be found later without pretending one has already joined.
- Keep familiars and pets visually distinct from human NPC companions where both systems exist.

Required states and quality:
- First character setup, default appearance, editing preview, saved appearance, no available points, unspent points, empty equipment slots, item comparison, level-up, and no companions.
- All sections must work with keyboard/screen-reader navigation and readable labels; do not rely on portrait color alone to communicate selection.
- Support small screens with portrait above the section controls and compact stat summaries.
- Character appearance, equipment, and progression must persist across app restarts and remain consistent wherever the hero appears.

### SANCTUM — the personal tower and magical workshop
Purpose: make the tower a rewarding personal space for long-term progression, collections, and optional creative play. It must remain secondary to the Life Tracker and must not hide essential settings or routine actions behind RPG systems.

Approved visual direction:
- A cozy, richly illustrated wizard's tower: warm timber, aged stone, shelves, books, glass vessels, plants, candlelight, and views onto the surrounding world.
- Use aubergine shadows, wood and parchment neutrals, amber light, emerald botanical accents, and restrained crystal highlights.
- Rooms should feel like parts of one believable building, with a consistent architectural language and clear spatial navigation.
- Use painterly room backgrounds with storybook object illustrations; avoid anime styling and photorealistic interiors.
- Keep navigation, costs, inventory counts, and actions on readable panels above the artwork.

Content order:
1. Tower overview: name, level or upgrade tier, current resources, and a concise next-upgrade preview.
2. Illustrated room map / floor selector with each room's availability and current state.
3. Selected room detail with purpose, current upgrade, benefits, and available actions.
4. Workshop shortcuts: crafting, alchemy, and collections.
5. Recent discoveries, crafted items, and room milestones.
6. Settings and accessibility entry, always reachable independently of tower progression.

Rooms and upgrades:
- Start with a small set of meaningful rooms, for example: Study, Workshop, Greenhouse, Trophy Gallery, and Familiar Nook.
- Each room card states what the room does, its current tier, next-tier cost, exact benefit, and any prerequisite.
- Show a clear preview of the next visual change when art assets exist; otherwise describe the benefit without pretending a visual upgrade is available.
- Upgrade confirmation shows the resource cost and resulting effect before spending.
- Prevent purchases when resources are insufficient and explain the shortfall.
- Upgrade state and purchase history persist across restarts; prevent duplicate rewards from repeated taps.
- Locked rooms explain their unlock condition and offer a route to make progress; do not make a locked room appear usable.

Crafting and alchemy:
- Recipes show required ingredients, quantities owned, output item, rarity if applicable, and any currency or time cost.
- Clearly distinguish craftable, missing ingredients, locked recipe, and completed states.
- Before crafting, show the exact items that will be consumed and what will be created.
- Confirmations must prevent accidental double crafting; inventory changes are atomic and persistent.
- Crafted items enter the same shared inventory used by Character, World, and expeditions.
- Recipe discovery is recorded in the collection; do not show recipes as discovered until they have actually been unlocked.
- If crafting time is introduced later, it must be optional, transparent, and must not block basic tracker functionality.

Collections:
- Provide separate, filterable catalogs for artifacts, bestiary, herbarium, and recipes.
- Each entry has an illustration or clearly labelled art placeholder, name, category, rarity where relevant, and a concise description.
- Distinguish discovered, owned, equipped, crafted, and not-yet-found states; these are not interchangeable.
- Completion progress uses a clear denominator and counts only entries in the current collection scope.
- Unknown entries may appear as silhouettes only if the user can understand how discovery works; never imply an undiscovered item is already owned.
- Artifact details show actual effects and whether an effect is active; purely decorative artifacts are labelled as such.
- Bestiary entries record creatures actually encountered; herbarium entries record plants actually found or harvested.

Inventory and resources:
- Show gold, crystals, and supported materials with clear names, icons, and concise explanations of how each is earned or spent.
- Inventory filters and sorting must be predictable; item quantity and stack behavior are explicit.
- Item details show use, equip, sell, or discard actions only when those actions are implemented.
- Important or unique items require confirmation before destructive actions.
- Resource balances update consistently wherever displayed and have a transaction/history view when the economy becomes more complex.
- Do not introduce paid currency, random paid loot, or opaque reward odds.

Familiar nook:
- Present recruited familiars with storybook portraits, names, roles, and care/progression state only where those systems exist.
- Explain any active bonus and its exact effect; no hidden passive multipliers.
- Empty state explains how a first familiar may be discovered without inventing an existing companion.
- Keep companion management consistent with the Character screen rather than creating duplicate profiles.

Settings and audio:
- Language, sound effects, music, notifications, privacy, backup/export, and accessibility controls remain available even if the tower is locked or incomplete.
- Sound effects and music have separate controls; sound is optional and off-state is respected immediately.
- Do not autoplay music or require sound to understand an action.
- Explain notification permissions and provide an in-app state when system permission is unavailable.
- Backup and restore must be discoverable here as well as through any existing Life Tracker route; restoring data requires clear confirmation.

Required states and quality:
- First visit, default tower, room locked, room available, upgrade affordable, insufficient resources, crafting ready, missing ingredients, recipe locked, empty collection, newly discovered entry, and no familiars.
- All resource costs and rewards are shown before confirmation; all successful actions provide visible feedback.
- Tower upgrades, crafting, collections, inventory, and settings must persist and remain synchronized with Character and World.
- Provide a compact list view of rooms as an alternative to an illustration-led floor map.
- On small screens, keep resource balances and primary actions readable without forcing horizontal scrolling.
- If a room or system is only planned, label it as a preview / coming later and do not expose fake interactive controls.

## 12. Unified visual language — draft tokens for review

These values are a first coherent palette proposal derived from the approved mixed direction. They are design tokens, not a claim that the Android UI already uses them. Final contrast must be checked in both themes and across RU/EN text before implementation.

### Shared foundation

| Token | Draft value | Intended use |
|---|---|---|
| Ink / primary text | `#292331` | Main text on light surfaces |
| Parchment / primary light surface | `#F3EBDD` | Main reading and tracker surfaces |
| Deep plum / dark surface | `#292235` | Dark panels, navigation, evening mood |
| Muted plum | `#75627D` | Secondary emphasis and selected states |
| Antique gold | `#B58A4A` | Important highlights, rewards, route markers |
| Sage | `#82927A` | Habit and nature-related accents |
| Mist / neutral divider | `#D8D0C5` | Separators and quiet borders |
| Success | `#477B62` | Completed / confirmed states |
| Warning | `#A96D36` | Caution and approaching limits |
| Error | `#A94F55` | Errors and destructive confirmation |

Area accents:
- Today: parchment, plum, sage, and restrained gold.
- Journal: parchment, ink, muted violet, brass, botanical green.
- World: deep evergreen `#203D39`, dusk blue `#34465F`, luminous teal `#70AFA6`, antique gold.
- Character: midnight blue `#30364D`, plum `#57445F`, warm linen `#E9DDC8`, jewel accents.
- Sanctum: aubergine `#35283B`, timber brown `#74533F`, candle amber `#D39A4D`, emerald `#557C63`.

### Typography proposal

- UI and data: Manrope (or a similarly legible sans-serif fallback) for task names, labels, dates, values, controls, and body text.
- Display: Cormorant Garamond (or a similarly restrained serif fallback) for major screen titles, chapter names, region names, and occasional decorative headings.
- Use tabular numerals for XP, steps, timers, quantities, dates, and progress values where supported.
- Do not use display serif for dense instructions, small labels, or long-form notes.
- Bundle fonts only with compatible open-font licences and retain robust system fallbacks.

### Shared component styling

- Cards: softly rounded corners, warm neutral or deep-plum surfaces, thin low-contrast borders, restrained shadow; use textured or illustrated headers only on major sections.
- Buttons: consistent height and corner radius; primary actions use a solid high-contrast surface, secondary actions use tonal/outlined styling, destructive actions use semantic error styling.
- Chips and filters: compact pill or softly rounded rectangular controls with clear selected state and text labels.
- Progress indicators: one consistent geometry per context; always pair a visual indicator with a numeric value and label.
- Icons: one coherent line/filled family with consistent stroke weight; use bespoke illustrated emblems only for major world, character, and collection concepts.
- Bottom navigation: five stable destinations with icon plus short label; selected tab uses both shape/fill and text emphasis, not color alone.

### Screen identity without visual fragmentation

- Today and Journal share parchment, ink, typography, tracker rows, and action controls; Journal becomes quieter through more whitespace and archive motifs.
- World changes the surrounding atmosphere to a dark illustrated atlas, but keeps the same button, dialog, progress, and navigation behavior.
- Character uses a portrait-led hero panel while all statistics and equipment remain on familiar neutral information cards.
- Sanctum uses warmer materials and room illustrations while retaining the same inventory rows, cost labels, confirmation sheets, and settings controls.
- A user should recognize the same app from any tab even when the area palette changes.

### Responsive composition rules

- On narrow phones, use one main content column; avoid side-by-side dense cards and horizontal data tables.
- Keep primary actions near the content they affect; avoid floating decorative buttons.
- Artwork may crop responsively, but must never cover labels, values, or touch targets.
- Use progressive disclosure for secondary RPG details; never bury Today task completion, timer controls, or step entry.
- Every screen must remain usable with illustrations disabled or unavailable.

### Visual review checklist

- Check the five screens together as one product, not as isolated posters.
- Confirm that Today and Journal remain the clearest and fastest screens for daily tracking.
- Check text contrast, selected states, disabled states, and status meaning without color.
- Check long Russian labels and English text expansion.
- Verify that decorative density does not reduce scan speed or tap accuracy.
- Replace all draft token values only after a side-by-side palette review; do not silently treat draft colors as final approval.


## 13. Brand identity and visual production direction

### Brand character
- ARCANA is a practical personal tracker wrapped in a warm, illustrated fantasy world.
- Emotional tone: inviting, quietly magical, adventurous, encouraging, and mature enough for everyday use.
- The product should feel like a beautifully illustrated personal journal that gradually opens into a larger fantasy adventure.
- Avoid an overly dark, intimidating, childish, or aggressively game-like presentation.
- The tracker is always the clearest and most immediately usable part of the product.

### Logo and wordmark
- Wordmark: ARCANA in an elegant high-contrast serif, with generous spacing and restrained antique-gold treatment.
- Supporting emblem: a simple compass / star / arcane seal that remains legible at small sizes.
- Use the emblem alone for app icon, small badges, and loading mark; use wordmark plus emblem for splash and promotional compositions.
- Avoid tiny intricate symbols, thin details, or text embedded in the app icon.
- App icon should use a deep plum field, a clear gold emblem, and a subtle illustrated glow; no lettering is required at icon size.

### Illustration treatment
- Environments: painterly fantasy landscapes with layered depth, atmospheric perspective, hand-painted edges, and readable points of interest.
- People and creatures: expressive storybook illustration with believable anatomy, clear silhouettes, tactile fabrics, and warm facial expression.
- Objects: illustrated props with selective material detail, readable at card-thumbnail scale.
- Lighting: soft cinematic ambient light with warm focal highlights; avoid excessive bloom and neon.
- Texture: subtle paper grain, painted surfaces, and restrained ornamental linework; never place strong texture behind dense text.
- Character continuity: maintain the same hero design, clothing silhouette, color accents, and companion identity across all screens and scenes.
- Explicit exclusions: anime, manga, chibi, oversized anime eyes, photorealism-first rendering, generic emoji art, and unrelated stock fantasy assets.

### Screen-specific art direction
- Today: one compact atmospheric diary illustration with the hero cameo; keep the main task list dominant and visible.
- Journal: botanical corner ornaments, archival stamps, pressed-flower motifs, and calm paper surfaces; calendar numerals remain crisp.
- World: one coherent illustrated atlas with connected geography, route markers, distant landmarks, and a clear current-position marker.
- Character: one consistent hero portrait with a small number of genuinely selectable appearance variants; do not imply layers or customization options that do not exist.
- Sanctum: one coherent tower exterior/interior language, then distinct room illustrations for Study, Workshop, Greenhouse, Trophy Gallery, and Familiar Nook.
- Rewards: small original item illustrations, rarity frame, exact reward quantity, and a clear earned/claimed state.

### Component and icon asset families
Create and reuse a consistent asset family for:
- Five primary navigation destinations.
- Task, habit, goal, focus timer, steps, journal note, and reminder.
- XP, level, gold, crystal, crafting material, map distance, and milestone.
- Equipment slots, rarity tiers, magic disciplines, companion roles, and status effects.
- Region states: current, reachable, locked, discovered, completed.
- Room states: available, upgraded, locked, upgrade-ready.
- Collection states: undiscovered, discovered, owned, equipped, crafted.
- Common UI states: empty, success, warning, error, disabled, loading, offline, and reward claimed.

Use a shared stroke weight, corner logic, and optical size. Icons communicate function; illustrations communicate mood. Do not substitute decorative illustrations for standard action icons.

### Motion and feedback direction
- Use short, calm transitions for tab changes, opening cards, calendar selection, and progress updates.
- Reserve more expressive animation for meaningful moments: level-up, goal reward, region unlock, expedition completion, and crafting.
- Motion must not delay a tracker action or hide a newly updated value.
- Respect reduced-motion settings; every animation has a static equivalent.
- No autoplay video, no mandatory animation, and no sound-dependent feedback.

### Deliverable checklist before visual implementation
- [ ] Final light and dark semantic color tokens with contrast verification.
- [ ] Typography specimens in Russian and English, including numerals.
- [ ] App icon, emblem, wordmark, splash composition.
- [ ] Five screen mockups at the target Android phone size.
- [ ] Component sheet: buttons, cards, tracker rows, filters, progress, dialogs, bottom navigation.
- [ ] Empty / loading / error / locked / disabled / completed / reward-claimed state examples.
- [ ] Original hero portrait and a small set of consistent appearance options.
- [ ] Original atlas and first region illustrations.
- [ ] Tower exterior and first room illustrations.
- [ ] Equipment, artifact, material, and companion icon/illustration sets.
- [ ] RU/EN layout review, accessibility review, and small-screen review.
- [ ] Asset licensing and source-file inventory.

### Mockup interpretation
A multi-screen promotional concept may be used to communicate the overall atmosphere and screen relationships. It is not a pixel-perfect specification, a proof of implemented functionality, or a replacement for individual screen layouts. Before implementation, each screen and its interactive states must be specified separately.

## 8. Illustration and asset rules
- Painterly environments establish mood and world identity.
- Storybook/cartoon influence makes characters, familiars, creatures, and objects approachable and expressive.
- Detailed materials add richness to armor, books, glass, metal, stone, and fabrics without becoming photorealistic.
- Every major area should have a distinct visual motif but share line quality, lighting logic, palette discipline, and shape language.
- Create original art assets; do not use placeholder emoji or generic icons as final character art.
- Reserve animation for meaningful feedback: level-up, reward claim, map unlock, crafting completion. Respect reduced-motion settings.

## 9. Interaction, sound, and feedback
- Every visible control must perform its labelled action.
- Provide immediate visual feedback for completion, saving, reward claim, errors, and disabled states.
- Sound is optional and independently controllable; core actions must remain understandable with sound off.
- Avoid forced sound, autoplay music, or animation that delays routine tracker actions.
- Focus timer behavior and notifications must be reliable independently of decorative presentation.

## 10. Accessibility and quality gates
- Comfortable touch targets, readable text, strong contrast, and scalable layouts.
- Status is communicated through text/icon/shape as well as color.
- Support reduced motion and sound-off.
- Test long Russian labels, small screens, large font settings, and screen reader descriptions.
- Validate empty, loading, error, disabled, locked, completed, and reward-claimed states.
- No new APK build is requested until the visual direction and screen designs are reviewed and approved.

## 11. Design review sequence
1. Approve palette family and typography samples.
2. Review Today and Journal screen layouts first (Life Tracker priority).
3. Review World and Character visual language.
4. Review Sanctum and collections.
5. Produce original illustrations and component assets.
6. Only after approval, implement the visual system and schedule a device build.

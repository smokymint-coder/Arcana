# ARCANA — Screen-by-screen visual mockup specification

Status: detailed design specification for high-fidelity mockups. The images discussed in chat are visual concepts only; this document defines the actual layout and interaction intent. No Android UI implementation or APK build is included.

## Global composition

- Target: narrow Android phone first, with one primary vertical content column.
- Safe areas: respect status and navigation/system bars; app bottom navigation remains above the system gesture area.
- Global navigation: Today, Journal, World, Character, Sanctum; icon and short label; selected destination uses icon treatment and text emphasis, not color alone.
- Surfaces: parchment for practical tracker content; deep plum for navigation, dark panels, and fantasy sections; antique gold for restrained emphasis.
- Typography: highly legible sans-serif for controls and data; elegant serif only for major titles and chapter/location headings.
- Illustration: painterly fantasy / western storybook influence, expressive but believable anatomy, warm light, rich environments; no anime, manga, chibi, or photorealism-first style.
- All screens share the same button, card, chip, dialog, progress, and navigation geometry.
- Art is subordinate to function. A screen must remain understandable if artwork fails to load.

## 1. TODAY — daily control centre

### Above the fold
1. Adaptive diary header with date, greeting, compact hero cameo, and optional level/XP.
2. Optional focus-of-day prompt, editable and dismissible; never blocks daily actions.
3. “План на сегодня” summary: completed / scheduled count and percentage.
4. Tracker rows with completion control, title, type, due time, priority, and recurrence as applicable.
5. Quick actions: add task, add habit, start focus.

### Below the fold
6. Steps card: manually entered daily count, add/edit action, transparent XP and map-distance conversion.
7. Goal card: progress, target, reward state; at first completion show reward details and a claim/automatic-award confirmation state as designed.
8. Optional adventure dispatch card; visually secondary to the tracker.

### States and interactions
- Empty day, partially completed day, completed day, overdue item, no goals, no steps entered, timer running, timer paused, reward available, reward already claimed.
- Completion updates the row and daily summary immediately.
- Every reward shows exact XP/resources and cannot be granted twice.
- Header mood can vary by time-of-day, but must not infer weather or location.
- Do not let the illustration push the first useful tracker action below the fold.

## 2. JOURNAL — history and reflection

### Layout
1. Archive-style title and selected month / period.
2. Month calendar as the primary anchor; clear previous/next month controls.
3. Activity markers distinguish habit completions, task/goal activity, and notes using accessible shapes or symbols.
4. Filters: All, Habits, Tasks, Goals, Notes.
5. Selected-day agenda with time, type, status, and source navigation.
6. Compact weekly/monthly insight cards: completion rate, habit consistency, focus time, steps, goal progress.
7. Habit detail/history and dated journal notes accessible from the relevant row.

### States and interactions
- Month with activity, month without activity, selected day without entries, no analytics data, filtered empty state.
- Metrics state their period, units, and denominator; scheduled opportunities only are used for completion rate.
- Unscheduled habit days are not treated as failures.
- Calendar remains usable with text-only cells and screen readers; color is never the sole marker.

## 3. WORLD — atlas and adventures

### Layout
1. Atlas header with current region and travel progress.
2. Illustrated map occupying the main visual area; route markers, current position, discovered destinations, and locked regions.
3. Region detail card with name, description, distance/progress, unlock condition, and next milestone.
4. Expedition card with chapter title, short synopsis, reward preview, and a clear start/continue action.
5. Compact list alternative for regions and destinations.

### States and interactions
- First visit, current region, reachable region, locked region, discovered region, expedition available, expedition in progress, expedition complete.
- Manual step totals feed the documented distance conversion; show the conversion clearly.
- Locked destinations state the exact unlock requirement.
- Never imply a location is unlocked or an expedition is active unless persisted data confirms it.
- Map artwork can be simplified on small screens; route and state information must remain clear.

## 4. CHARACTER — hero and progression

### Layout
1. Portrait-led hero header with name, level, XP, and edit appearance action.
2. Appearance section with only actually available choices and an immediate preview.
3. Attribute panel with values, available points, and explicit effects.
4. Equipment grid with slot, item icon, rarity, equipped state, and comparison.
5. Skills / magical disciplines with level and unlock requirement.
6. Companions / familiars summary linking to shared profile details.

### States and interactions
- Default portrait, appearance picker, no equipment, equipped item, upgrade available, no attribute points, new level, no companion.
- Equipment changes show stat deltas before confirmation.
- Attribute spending is confirmed and persisted; no hidden stat bonuses.
- Character and companion identity remains consistent across Today, World, and Sanctum.
- Avoid presenting unavailable portrait layers or customization options as selectable.

## 5. SANCTUM — tower, workshop, collections

### Layout
1. Tower overview with tier, resource balances, and next-upgrade preview.
2. Room map / floor selector: Study, Workshop, Greenhouse, Trophy Gallery, Familiar Nook.
3. Selected room card with purpose, tier, cost, prerequisites, and benefit.
4. Workshop shortcuts for crafting and alchemy.
5. Collections: artifacts, bestiary, herbarium, recipes.
6. Familiar nook summary.
7. Settings access for language, sound, notifications, privacy, backup, and accessibility.

### States and interactions
- First visit, room locked, room available, affordable upgrade, insufficient resources, craftable recipe, missing ingredients, empty collection, new discovery, no familiar.
- Show all costs and resulting benefits before spending.
- Crafting consumes ingredients once and adds the output to the shared inventory.
- Distinguish discovered, owned, equipped, and crafted states.
- Settings remain accessible regardless of tower unlock progression.

## Shared component specification

| Component | Required variants | Behaviour |
|---|---|---|
| Primary button | Default, pressed, disabled, loading | High-contrast action; clear label |
| Secondary button | Default, pressed, disabled | Lower emphasis; same hit target |
| Destructive button | Default, confirmation | Never destructive on a casual tap |
| Tracker row | Open, completed, overdue, disabled | Completion and detail actions distinct |
| Summary card | Normal, empty, loading, error | Title, value, unit, period / context |
| Filter chip | Selected, unselected, disabled | Text label always visible |
| Progress | Normal, complete, unavailable | Numeric value plus label |
| Reward panel | Available, awarded, claimed | Exact reward and duplicate protection |
| Dialog / sheet | Confirm, cancel, validation error | Clear consequence and escape route |
| Navigation item | Selected, unselected | Icon plus text label |

## Final visual QA checklist

- [ ] Five screens feel like one product and share the same component geometry.
- [ ] Today and Journal are more practical and visually quieter than the RPG screens.
- [ ] Main tracker actions are visible without navigating through game content.
- [ ] Russian and English strings fit without clipping.
- [ ] Text contrast and touch targets are usable on a small phone.
- [ ] Selected, disabled, warning, error, and success states do not rely on color alone.
- [ ] Artwork is consistent in style and character continuity.
- [ ] Empty, loading, error, locked, completed, and reward-claimed states are designed.
- [ ] Motion and sound are optional and have accessible alternatives.
- [ ] No static mockup is mistaken for a working interactive screen.


## Visual mockup review notes — first pass

### Today visual concept
- Approved direction for exploration: illustrated diary header with a warm sunrise landscape, consistent hero cameo, and a compact companion.
- Parchment “Plan for today” panel is the functional focal point; task rows and quick actions should remain visually dominant.
- Steps and goal cards sit below the main plan; the adventure dispatch remains secondary.
- Keep XP, daily completion, and steps readable without decorative overlays.
- The concept image is not a final layout: the actual implementation must use live data, dynamic date/time, and real task states.

### Shared visual review notes
- Deep plum / antique gold is the unifying frame, not the background for every dense information block.
- Parchment surfaces are reserved for high-frequency reading and editing.
- Illustrated backgrounds need a subtle dark or light scrim behind text when contrast requires it.
- Screen concepts must not hardcode sample dates, progress, currencies, or character stats into production UI.
- The five-screen showcase communicates the overall visual relationship; individual mockups and component states remain the source of detailed layout decisions.


### Journal visual concept — composition target
- Header: “Журнал” with month navigation and a restrained archive emblem.
- Calendar: a clean seven-column grid on a parchment or muted-plum surface; selected day is outlined and filled, activity markers use distinct symbols.
- Filters: compact chips for All / Habits / Tasks / Goals / Notes, with clear selected state.
- Selected-day agenda: legible rows with completion state, type, and time; avoid placing text over illustration.
- Insights: two or three compact cards below the agenda, using one chart style and clear period labels.
- Decoration: subtle botanical corners, pressed-flower motifs, archive stamps; no large hero artwork competing with the calendar.
- The calendar and selected-day list must remain the dominant, fully usable elements.


## Design approval

The user approved the overall ARCANA visual direction and the five-screen concept showcase on 2026-12-16. Treat the shared visual language, illustrated-diary Today direction, mixed palette, rich information density, hybrid interface, and painterly/storybook fantasy art direction as approved baselines for subsequent screen mockups. Individual screen details and original asset production remain in progress. This approval does not itself authorize Android feature implementation or APK builds.

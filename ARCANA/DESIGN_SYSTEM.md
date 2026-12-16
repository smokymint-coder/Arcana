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

### JOURNAL — review and understand patterns
- Calendar with clear markers for habit completion, task due dates, and logged activity.
- Selected-day agenda with filters by item type.
- Week/month summaries and readable charts with labels and units.
- Habit detail: recurrence, streak, completion history.
- Keep notes/journal writing calm and readable; avoid excessive ornament behind text.

### WORLD — illustrated exploration
- Large painterly map with legible region names, paths, current position, locked/unlocked states.
- Walking progress translates into distance with a transparent conversion and milestone reward explanation.
- Location detail includes illustration, short lore, unlock requirement, and available action.
- Expedition/campaign cards show duration or stages, risk/reward, and clear start/continue state.
- Map artwork must not obscure labels, route, or progress.

### CHARACTER — identity and progression
- Prominent illustrated portrait; selectable appearance options should eventually use coherent original portrait art, not only generic icons.
- Separate appearance, equipment, attributes, skills/disciplines, and companions into understandable sections.
- Equipment comparison shows exactly what changes (attack, defence, bonuses).
- Level-up and reward moments explain what changed and what can be selected.
- Do not imply full visual customization until actual assets and options exist.

### SANCTUM — personal magical space
- Illustrated tower/home overview with rooms as navigable destinations.
- Room upgrades show cost, benefit, and locked requirements.
- Crafting/alchemy show ingredients, quantities, result, and affordability before confirmation.
- Collections (artifacts, bestiary, herbarium, recipes) use consistent catalog cards and completion progress.
- Settings include language, sound effects, music, and accessibility controls as those features become available.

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

# ARCANA — Visual Asset Production Plan

Status: design planning; no APK or app UI implementation is being performed in this phase.
Branch: `arcana/development`
Product principle: Life Tracker first; fantasy RPG is a supporting motivational layer.

## Visual north star
ARCANA should feel like opening a beautifully illustrated personal journal that leads into a coherent fantasy world. The UI is practical, legible, and modern; the art is painterly, warm, and storybook-inspired. The five destinations share one visual language while retaining their own atmosphere.

## Non-negotiable art direction
- Painterly fantasy environments and storybook character / creature illustration.
- Beautiful illustrated finish; moderate stylization and expressive but believable anatomy.
- No anime, manga, chibi, anime facial conventions, or oversized anime eyes.
- No photorealism-first imagery, generic stock fantasy packs, or emoji as final artwork.
- Artwork never obscures tracker data, labels, progress, or touch targets.
- No decorative control that looks interactive but has no action.

## Five-screen art direction
| Screen | Visual anchor | Palette mood | Practical priority |
|---|---|---|---|
| Today | Illustrated diary header and small hero cameo | Parchment, plum, sage, antique gold | Tasks, habits, focus, steps, goals |
| Journal | Archive calendar and botanical details | Aged paper, ink, muted violet, brass | Date selection, history, useful analytics |
| World | Connected hand-painted atlas | Evergreen, dusk blue, teal, gold | Current position, route, next milestone |
| Character | Consistent hero portrait | Midnight blue, plum, linen, jewel accents | Appearance, equipment, stats, progression |
| Sanctum | Tower and warm workshop rooms | Aubergine, timber, candle amber, emerald | Room status, upgrades, crafting, collections |

## Brand assets
1. ARCANA wordmark and standalone arcane-compass emblem.
2. Android app icon, splash composition, and loading emblem.
3. Shared navigation icon family for Today, Journal, World, Character, Sanctum.
4. Semantic UI icon family for tracker actions, resources, progress, status, and accessibility.

## Illustration inventory
### Life Tracker
- Today diary header: morning, daytime, evening, and night variants, with a compact hero cameo.
- Journal archive header and a small set of botanical / archival motifs.
- Empty-state illustrations for no tasks, no habits, no notes, and insufficient analytics data.

### World
- One coherent world atlas with connected regions and routes.
- First playable region environment illustration and destination thumbnails.
- Region-state markers and expedition chapter artwork.

### Character
- One canonical hero portrait and consistent full-body reference.
- A limited, clearly disclosed initial set of appearance variants.
- Equipment item thumbnails, discipline emblems, and companion portraits.

### Sanctum
- Tower exterior and room navigation illustration.
- First room art for Study, Workshop, Greenhouse, Trophy Gallery, and Familiar Nook.
- Artifact, bestiary, herbarium, recipe, ingredient, and crafting-result art families.

## Shared UI component library
- Buttons: primary, secondary, quiet, destructive, disabled, loading.
- Cards: tracker, summary, reward, item, location, room, collection, empty state.
- Inputs: text, numeric, date, time, recurrence, search, filters.
- Feedback: progress bar/ring, status chip, toast, confirmation sheet, error panel.
- Navigation: five-tab bottom bar, back navigation, section tabs.
- Every component must have normal, selected, pressed, disabled, loading, and error states where relevant.

## Layout and accessibility
- One-column composition on narrow phones; no dense horizontal tables.
- Artwork crops responsively without covering content.
- Minimum comfortable touch targets, scalable text, readable contrast.
- Selected and status states use text or shape in addition to color.
- Russian and English strings are checked for wrapping and expansion.
- All charts state period, unit, and denominator; provide a text summary.
- Reduced-motion and sound-off modes retain full functionality.

## Production order
1. Lock shared brand tokens, typography, and navigation components.
2. Finish Today and Journal mockups first because Life Tracker is the product core.
3. Finish World and Character mockups using shared tokens.
4. Finish Sanctum and collection mockups.
5. Produce original art and icon families with consistent style references.
6. Review all screens side by side at phone size and in RU/EN.
7. Only after design approval, implement the visual system in the Android app and test on device.

## Honest scope labels
- A concept image communicates mood and composition only.
- A static mockup is not an implemented screen.
- A visible control must not be presented as functional until its action and persistence are implemented.
- No APK build is part of this design-planning deliverable.


## Screen-specific asset briefs

### Journal
- Archive emblem, calendar month arrows, activity markers for habit/task/goal/note, wax-seal selected-date treatment, pressed-flower note marker, compact chart symbols.
- Texture set: warm parchment, fine paper grain, muted violet ink, thin brass rules.
- Keep calendar glyphs and markers high contrast and visually distinct without relying on color alone.

### World
- Painted region tiles and a connected atlas background with consistent terrain scale.
- Landmark set: forest, lake, mountain pass, academy, ancient ruin, coastal observatory.
- Route nodes and destination badges for discovered, reachable, current, and locked states.
- Region cards, quest banner art, compass emblem, map/list toggle icons.

### Character
- One canonical hero portrait and consistent full-body reference; expressions and clothing variants must preserve identity.
- Customization layers planned separately: hairstyle, hair color, eye color, outfit, cloak, accessories.
- Equipment icon family: head, cloak, chest, gloves, boots, weapon, charm, ring, book, potion.
- Attribute and magic-discipline symbols; companion portraits and familiar growth states.
- Character art direction is illustrated painterly fantasy, expressive and non-anime.

### Sanctum
- Tower exterior and room thumbnails for Study, Workshop, Greenhouse, Trophy Gallery, Familiar Nook.
- Interior props: books, desk, shelves, cauldron, glass vessels, herbs, trophy plinths, familiar bedding.
- Crafting ingredient icons, recipe outputs, resource icons, collection item frames, room upgrade badges.
- Warm lighting and material references must match across rooms.

## Production sequence
1. Establish canonical hero, familiar, and item icon style sheets.
2. Produce reusable UI icon set and state markers.
3. Produce World atlas landmarks and region tiles.
4. Produce Sanctum exterior and room illustrations.
5. Produce Journal botanical/archive decoration.
6. Produce screen-specific hero/background illustrations and responsive crops.
7. Validate contrast, file sizes, localization fit, and reuse before app integration.

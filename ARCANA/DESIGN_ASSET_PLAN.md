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


## Original concept-art batch — visual production pass

Approved direction: painterly storybook fantasy, rich but readable, mixed plum/evergreen/blue/amber palettes, antique-gold ornament, no anime/manga/chibi styling. The following are concept-art briefs and reusable visual references, not production-ready transparent sprites or Android resources.

### Canonical world atlas
- One coherent hand-painted continent/region map with readable coastlines, rivers, forests, mountains, lakes, roads, and distinct landmarks.
- Core landmarks: Wayfarer's Crossroads, Whispering Woods, Glasslake, Academy of Ashes, Sea of Stars, and ancient ruins.
- Use one consistent map perspective and terrain scale; reserve clear negative space for labels, route markers, and progress overlays.
- Produce a clean map plate separately from UI labels so localization does not require repainting artwork.

### Canonical hero
- Establish one consistent original mage protagonist in a three-quarter bust portrait and full-body reference.
- Maintain the same facial identity, hair silhouette, cloak design, and emblem across screens.
- Appearance customizations should be separable design layers in later production: hairstyle, hair color, eyes, outfit, cloak, accessories.
- Avoid anime facial proportions and chibi anatomy; use expressive illustrated realism with soft painterly edges.

### Canonical Sanctum
- One exterior tower illustration and a consistent interior architectural language.
- Room concepts: Study, Workshop, Greenhouse, Trophy Gallery, Familiar Nook.
- Keep silhouettes and lighting coherent so room thumbnails feel like the same building.

### Familiars
- Create a small original companion family with consistent proportions and material rendering: fox, owl, small dragon, and woodland spirit.
- Each companion needs a neutral portrait, full-body pose, and a simple progression-stage variation.
- Companion designs must remain legible at small card sizes and must not imitate recognizable copyrighted characters.

### Shared icon and object language
- UI icons: tracker, calendar, focus timer, steps, goal, reward, map, compass, quest, equipment, skill, familiar, tower room, crafting, collection, settings.
- Item icons: book, cloak, staff, ring, potion, herb, crystal, artifact, key, ingredient pouch.
- State symbols: available, selected, completed, locked, new, equipped, insufficient resources.
- Icons should use a consistent silhouette, outline weight, lighting direction, and restrained metallic accent.

### Production caveat
Concept-art images are visual references only. Before app integration, assets need individual crops/redraws, transparent exports where appropriate, consistent dimensions, compression, localization-safe composition, and licensing/ownership review. Do not treat generated concept sheets as ready-to-ship UI assets.


## Concept-art review — first reusable reference batch

Generated concept references now cover:
- A wide atlas plate with a central academy/castle, forested regions, mountain pass, desert ruins, coastal settlements, observatory, waterways, and route-like paths.
- A five-screen feature/asset showcase that includes Journal, World, Character, Sanctum, a hero portrait direction, tower room thumbnails, familiar concepts, and a first icon-family direction.
- A dedicated Journal visual direction with calendar, activity history, filters, and analytics.

These are approved as style references for further refinement, not final production assets. Text, UI labels, dates, map markers, and tiny icon details in generated sheets may be inaccurate and must be recreated as native app UI or individually redrawn assets. The atlas should be treated as a background/terrain reference; live route and unlock markers must be separate app elements.


## Batch completion note — 2026-12-16

The first broad visual-reference batch is complete:
- World atlas terrain reference generated.
- Combined five-screen and reusable asset-family showcase generated.
- Hero portrait direction, owl/fox/dragon familiar concepts, tower exterior/interior direction, room thumbnails, equipment, collectible, resource, and UI icon families are represented in the showcase references.
- The visual direction remains consistent with the approved illustrated fantasy brief.

Still required before implementation:
- Separate high-resolution master illustrations for the canonical hero, each familiar, tower exterior, and individual rooms.
- Individually exported icons, markers, and item sprites (not cropped from a dense concept collage).
- A localization-safe, text-free map plate and separate live map overlays.
- Production asset naming, dimensions, density variants, compression, and Android integration QA.

No app source code or APK build was changed as part of this design batch.


## Individual asset refinement batch — design notes

### Canonical hero portrait (master reference)
- The hero is an original young adult mage with chestnut-brown wavy hair, warm expressive features, a deep-plum cloak with antique-gold fastenings, and a subtle star/compass emblem.
- Keep anatomy and facial proportions natural and illustrated; avoid anime styling, oversized eyes, or chibi proportions.
- Portrait lighting: soft warm key light with restrained violet magical rim light.
- The hero's appearance is a reference baseline only; future customization should preserve identity while allowing hairstyle, hair color, eyes, outfit, cloak, and accessories to change.

### Familiar family (master reference)
- Establish distinct silhouettes and personalities for an observant snowy owl, curious russet fox, small violet-blue dragon, and gentle woodland spirit.
- Use the same painterly rendering, warm light direction, and accessory language across all companions.
- Avoid excessive micro-detail so each familiar remains recognizable in a small portrait and a compact UI card.

### Sanctum exterior and rooms (master reference)
- Exterior: a tall, welcoming wizard tower with warm lit windows, stone and timber structure, observatory details, plants, and a clear recognizable silhouette.
- Study: bookshelves, writing desk, maps, candlelight.
- Workshop: cauldron, glass vessels, tools, glowing ingredients.
- Greenhouse: arched glass roof, herbs, vines, botanical tables.
- Trophy Gallery: artifact plinths, framed discoveries, display shelves.
- Familiar Nook: soft bedding, perches, toys, warm safe lighting.
- All rooms share the same architectural materials, window shapes, and lighting palette.

### Export / implementation handoff
- Each master illustration must be delivered as its own file, with a clean focal crop and no baked-in labels.
- UI text, item counts, costs, level labels, and progress overlays must be native app elements, never embedded in the illustration.
- Keep both a full composition and a phone-safe crop; test at the smallest supported device width.


### Canonical hero portrait concept generated
A dedicated portrait reference has been generated: chestnut-brown wavy-haired mage, purple-and-gold cloak, compass/star insignia, glowing violet-blue orb, and magical academy at sunset. This is the current canonical visual direction for the hero, subject to future user review; it is a concept illustration, not yet a set of separated customization layers.

### Canonical hero portrait concept generated
A dedicated portrait reference has been generated: chestnut-brown wavy-haired mage, purple-and-gold cloak, compass/star insignia, glowing violet-blue orb, and magical academy at sunset. This is the current canonical visual direction for the hero, subject to future user review; it is a concept illustration, not yet a set of separated customization layers.


### Hero concept reference — generated
The dedicated hero portrait establishes the canonical brown-haired mage, purple-and-gold cloak, compass insignia, and violet-blue magic orb. Use it as the identity reference for future portraits and customization variants; do not treat it as separated or production-exported character layers.


### Familiars concept reference — generated
A dedicated companion-family reference has been generated with a snowy owl, russet fox, small violet-blue dragon, and woodland spirit. Use the same painterly light and accessory language across companion portraits; individual transparent sprites, poses, and progression stages remain future production work.


### Canonical Sanctum concept reference — generated
A dedicated tower-and-rooms reference has been generated: welcoming multi-storey mage tower with warm lit windows, stone and timber architecture, observatory details, and five coherent interior spaces (Study, Workshop, Greenhouse, Trophy Gallery, Familiar Nook). Use this as a visual consistency guide; each room still needs its own clean, text-free master illustration and production crop.


### Latest visual reference batch
- Dedicated hero portrait generated as the canonical identity reference.
- Additional concept boards generated to refine hero customization, familiar silhouettes, tower exterior/interiors, regional environment thumbnails, and the reusable icon / UI family.
- These concept boards are reference sheets only; they contain multiple assets in one image and are not production-ready sprite exports.

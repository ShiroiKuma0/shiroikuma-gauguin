# 白い熊 GNU Gauguin — changelog

This file carries **two** histories. This fork's releases come first, newest first; upstream
Gauguin's own changelog follows below it, unchanged.

Fork versions read `<upstream version>+<NNN>`, where `NNN` is the fork build counter — it restarts
at 1 on every new upstream release.

---

## 白い熊 GNU Gauguin 0.53.4+028 — 2026-12-02

Built on upstream **0.53.4** (versionCode 81); fork versionCode `810028`. Two follow-ups to `+027`.

* **The eraser clears every selected cell.** With several cells selected together, the bottom bar's
  "×" clears the numbers and possible numbers of all of them, as one undo step; revealed cells are
  left alone. With one cell selected it works as before.
* **The help text matches the keys in every language.** The instructions now say that a tap enters
  the number and a long-press a possible number in Arabic, German, Spanish, French, Russian,
  Ukrainian and both Chinese as well; `+027` had reworded English and Japanese only. A typo for
  "tap" in the Traditional Chinese text is corrected on the way.

---

## 白い熊 GNU Gauguin 0.53.4+027 — 2026-12-02

Built on upstream **0.53.4** (versionCode 81); fork versionCode `810027`. The game screen of a large
upright screen is rearranged around a one-row number pad, several cells can be selected at once,
and the app-language picker takes its settled form. Builds `+016` to `+026` were steps on the way
and were not released.

### The number pad on a large upright screen

* **One row of keys instead of three rows of three**, at the very bottom of the screen, on one line
  with the bottom bar's three actions, which are raised a few dp to the keys' centre line. The keys
  are drawn and touched above the bar.
* **The row shows exactly the grid's digits**, the zero as the first key. Upstream's filler keys,
  greyed out to fill a row of three, are gone. Smaller screens and landscape keep upstream's pad,
  with the zero last.
* **The "?" button sits at the right end of the row**, in its small size, instead of riding on the
  bottom bar's upper edge.
* **The menu button moves down beside the row**, the top of its three lines level with the keys'
  top; the lines stay above the system's gesture strip.
* Keys and "?" are centred on the screen as one group; where a grid has so many digits that the
  group would reach the menu button or the bar's actions, it is pushed into the room between them
  and the keys are narrowed to fit.
* **The grid takes the freed height**: the gaps above and below it are tightened (4 dp under the top
  line, 8 dp above the keys).
* **Fix — the cell-size cap came back at 96 dp.** The "maximum cell size" slider was still declared
  with upstream's maximum, so opening the settings page clamped the stored 240 dp back to 96. The
  slider is declared up to 240 dp now, and the stored value is lifted once more.

### Keys

* **Round keys with a thin frame** — the defaults of the Keypad section's two sliders are now a
  1 dp frame and a 32 dp corner (before: 2 dp and 10 dp), on every screen size. Values stored under
  the old look are dropped once, on the first start of this build.
* **A tap enters the number, a long-press a possible number** — the other way round from upstream.
  New switch in the Keypad section, *Tap enters the number, long-press a possible number*, on by
  default; off gives upstream's order. The help text is reworded in English and Japanese.

### Selecting several cells

* **Slide** over the board: every cell the finger passes is selected.
* **Long-press** a cell: from then on a tap adds the tapped cell to the selection, or takes it out
  again; a second long-press ends that and leaves the one cell.
* **With two or more cells selected, a key puts its number into all of them as a possible number**
  — or takes it out of all, where all have it. Cells holding a number are left alone. The whole
  entry is one undo step.
* New switch in the Grid section, *Select several cells: slide across them, or long-press one and
  tap the others*, on by default. While it is on, upstream's long-press on a cell (enter the only
  possible number, copy the last possible numbers) is not available.
* **A selected cell carries a dim shade** up to its cage's frame, and selected cells side by side in
  a cage form one band — instead of a thick frame around each. The shade is the Grid section's
  *Selected cell* role, whose default is now `#454500`.

### App language

* **The picker in its settled form**: the title with the globe; 日本語, then English, as two
  full-width pills that never scroll (the current one thick and bold); under them one framed box
  that scrolls by itself, with *System default* first and the other languages by their own name,
  hairlines between the rows, the current row in a thick pill; a Cancel pill below.
* **Flags**: every pill and row carries a bundled image (Noto Color Emoji), never emoji text. A
  language declared without a country shows the flag, country and tag of its likely country
  (`ja` → `ja-JP`, 日本); *System default* shows a globe.
* **A short list**: 日本語, English, and the languages translated to four fifths or more of
  upstream's 194 strings — العربية, Deutsch, español, français, русский, українська, 中文 (简体),
  中文 (繁體). Polski, italiano, Nederlands and the eleven languages upstream declares with no
  strings are no longer offered. A language chosen earlier stays in force and is shown.

### Japanese

* Every new string — the two switches and the reworded help text — is translated; the key sets of
  the default and the Japanese strings match.

---

## 白い熊 GNU Gauguin 0.53.4+015 — 2026-11-24

Built on upstream **0.53.4** (versionCode 81); fork versionCode `810015`. The first release on the
0.53 line: the black-yellow look rebuilt so that it survives every upstream release, a full Japanese
translation, an app-language section, a Diagnostics section, and a menu button that answers at once.

### Upstream 0.52.1 → 0.53.4

* The new-game screen is redesigned: one vertical scroll area, the options grouped in cards.
* Main-screen layout corrections for edge-to-edge, including the missing insets below the app bar
  that made three-button navigation unusable.
* Fixes: the undo button missing on the game after a solved one; an occasional crash on opening the
  new-game screen; the preview grid not following a changed grid size.
* Upstream's unfinished statistics screen is hidden in release builds.

### The black-yellow theme, rebuilt the mixed way

* **Upstream's layouts and themes are no longer edited for colour.** A theme overlay points every
  colour attribute upstream uses at a role colour, and a resources loader lays the stored colours
  over those resources at run time (Android 11 and later; older systems show each role's default).
  A rebase onto a new upstream release no longer conflicts over colours.
* **101 colour roles in 19 sections**, each settable on the UI page, each with a reset, and all of
  them resettable at once. The table is generated from one script, `tools/shiroikuma/gen_roles.py`.
* **Widgets are drawn as they are inflated**: buttons as outlined pills (the main action 3 dp and
  bold, the others 1.25 dp), number-pad keys from the Keypad section's knobs, checkable buttons as
  segments, switches as outlined pills with a dot, check boxes and radio buttons, cards, floating
  buttons, and every dialog.
* **Popup menu rows are full-width outlined pills** with their icon inside, toggles as outlined
  switches.
* **The UI page is a folding accordion with a chip index**: a thick pill to the app's own settings,
  one chip per section with its icon in the section's colour, drag a chip to reorder the sections,
  every section folded by default, fold state and order remembered and exported.
* **Every row has an icon**, coloured by what the row does; each of upstream's fourteen settings rows
  has an icon of its own.
* The page's old preview at the top is removed; it did nothing.
* The “Use 白い熊 GNU Gauguin UI” switch stays: off, the app shows upstream's Material themes.

### Japanese

* **A full Japanese translation**, which upstream does not have: upstream's 194 strings, the fork's
  143 and the 120 role and section labels.

### App language

* **A new first section of the UI page, “App language”**, with one pill, “Language: ‹current›”.
* It opens a list of the 24 languages the app ships, “System default” first: each language in its
  own language with its region beneath, its tag at the right, and only the current one in a pill.
* The choice applies at once, for this app only. It is kept in the fork's own preferences, travels
  in the export, and is put back when the app starts, because the phone's system does not keep a
  per-app language across an update installed from a file.
* The diagnostics notification and the labels answered to the backup automation follow the choice.

### The menu button

* **The menu button is lifted out of the bottom bar and sits right above its left end.** The bar and
  its other buttons stay where they were.
* **A long-press on it opens the UI page.**
* Why it moved: raw touch recordings on the phone showed that the system's gesture window covers the
  bottom 40 dp of the screen, and that a touch landing inside it reaches the app about 300 ms late,
  while one landing just above it arrives within 10–27 ms. The bar is 48 dp tall at the very bottom.
* The long-press keeps its own clock of 200 ms, counted from the moment the finger landed and not
  from the touch's late arrival, and the UI page opens without a window animation.

### Diagnostics

* **A new Diagnostics section on the UI page.** Every diagnostic sits behind its own switch, off by
  default; so far one, the menu button's touches and the UI page opening.
* Files go to the app's own `files/diag` directory, one per kind per day, never named `.log`.
* Stored size and day span, keep for N days, export to a chosen directory, share, and purge behind a
  warning that says what will be deleted.
* While a switch is on, a notification says so, with Mark and Turn all off.

### Main screen

* **On a large upright screen the number pad sits below the grid** instead of beside it, so the grid
  takes the full width.
* **The cell-size cap is lifted**: the setting's slider now reaches 240 dp instead of 96, and the
  stored value is raised to it once.
* The navigation drawer's text-size and icon-size sliders now take effect.

### Packaging

* Fork version `0.53.4+015`, versionCode `810015`. Toolchain: JDK 21, Android SDK 37, Gradle 9.7.0,
  AGP 9.4.1.
* One universal APK: `shiroikuma-gauguin_0.53.4+015.apk`.

---

## 白い熊 GNU Gauguin 0.52.1+006 — 2026-09-05

Built on upstream **0.52.1** (versionCode 77); fork versionCode `770006`. A crash fix for the
automation contract shipped in `0.52.1+004`, which could take the app down instead of answering.

### Four unguarded foreground starts

Starting the export's foreground service from a broadcast, or from inside a provider call, is a
**background start**. On API 31+ the system refuses one unless the app has been interacted with
recently, and an exception escaping `onReceive` takes the whole process down.

The exposure was exactly inverted from when it mattered: open the app and run a backup by hand and
the allowance is there, so every hands-on test passed. Leave the app cold for an unattended batch —
or restore onto a freshly wiped phone, which is the case this contract exists for — and it threw.

* All four promotion sites are now guarded and **answer** rather than dying: the receiver's
  `startForegroundService`, the export service's own `startForeground`, the data service's
  `startForeground`, and the provider's start of the data service. The two pairs are spelled
  differently, so a search for either name alone finds only half of them.
* **A refusal is now this request's one terminal reply.** Catching one silently would have been no
  better from the caller's side — a no-export it could only report as a timeout, indistinguishable
  from an app that never implemented the contract. Since the service never ran, nothing else can
  fire, so the refusal is safely the single reply the request is owed.
* The export service now reads **where to reply before** going foreground. Its `startForeground` sat
  above those extras, so a refusal there had nothing to answer with and died silently.
* The data service's refusal now replies too. It previously closed the descriptor and stopped
  quietly, but the provider had already handed the caller an `OK:<job_id>` — so the caller was left
  waiting out its timeout on a job that no longer existed.

### A refusal you can act on

* A refused start answers **`ERROR:no-foreground-start`**, a keyed string the caller matches to put
  a battery-optimisation button on the failed row — but **only when this app is not already exempt**
  from battery optimisation. When it is exempt the cause must be something else (on EMUI, typically
  アプリ起動管理 left on 自動管理, which no app can change for itself), and the caller gets the real
  exception text instead: a button that cannot fix the fault is worse than one that names it.
* Reply text is flattened to a single line, since a reply is one line and `LIST_CATEGORIES` answers
  are newline-delimited.

**Being straight about what this does and does not do:** on a cold phone the foreground start is
still refused, and the export still does not run. What changed is that the app now reports why
instead of dying, so the failure is visible and repairable rather than silent.

---

## 白い熊 GNU Gauguin 0.52.1+004 — 2026-09-04

Built on upstream **0.52.1** (versionCode 77); fork versionCode `770004`. The 保存復元 automation
contract moves to **v2**: the token becomes optional, and a new data door lets 白い熊 応用管理 back
this app up *with its data* and put that data back on a wiped phone.

### The gate is open out of the box

* **`automation_enabled` now defaults to on**, and a new **`automation_require_token` defaults to
  off.** v1 shipped the app closed — automation off, and a caller had also to present a token 白い熊
  had pasted from this app's settings into the caller's. A pasted secret cannot survive a wipe, and
  restoring a clean phone is precisely the case where nothing has been configured yet: a gate that
  only works once the phone is set up is no gate for setting the phone up.
* **A token sent to the app while it is not asking for one is ignored, never refused.** Tokens
  outlive the settings they were pasted for, and refusing them would turn one switch being off into
  half a backup batch mysteriously failing.
* **Both checks live in one `AutomationAuth.refuse()`**, which answers either nothing or the exact
  `ERROR:` line to reply with, so "automation disabled" and "bad token" cannot drift apart across
  the three broadcast actions and the provider.
* **The UI page gains 「Use authorization token?」**, below the automation switch and inside the
  existing Export/Import section rather than in a section of its own. The token and Regenerate rows
  appear only while a token is actually being asked for — and none is generated until then, since a
  48-character secret sitting under an off switch only invites pasting it somewhere it does nothing.

### A data door that knows who is calling

* **A `ContentProvider` at `shiroikuma.gauguin.automation`** answering `describe`, `export`,
  `import` and `cancel`. A broadcast cannot say who sent it, which is what the shared secret used to
  paper over; a provider gets the caller's identity from the framework.
* **The caller is checked three ways**: an **exact** package name — never a prefix, which is not an
  identity, since any sideloaded app may call itself `shiroikuma.evil` — a uid cross-check answered
  by the kernel rather than by the caller, and a **pinned signing certificate**, which is what
  covers a caller package being absent from a device that has just been wiped.
* **The backup travels through a `ParcelFileDescriptor` the caller opens**, never a path or a URI.
  The caller can then encrypt and checksum the archive as one of its own files, and a descriptor is
  a capability that expires when it is closed. It is duplicated inside the provider call and closed
  on every path out, including a background start the system refuses.
* **`describe` answers a header without exporting anything** — app id, version, archive format, the
  oldest format this build can still read, and the human names of what it would export — so a caller
  can judge compatibility before streaming tens of megabytes at an app that would reject them.
* **Restoring exists only here**, and never as a broadcast action: the broadcast receiver is
  exported with no permission, so an import there would let any app on the phone wipe any other.
* **Long work runs in a foreground service** that goes foreground before every decision, including
  the decision to do nothing — a caller retrying a stale job id has to be quietly ignored, not kill
  the app.
* The app now advertises its capabilities as manifest metadata, which a caller can read without
  waking it, so it can be listed for backup even while frozen.

### Fixes

* **The app had no `<queries>` element at all**, so every automation reply it has ever sent was
  `setPackage()`d at a package it was not allowed to see. On Android 11+ that resolution fails
  **silently**: the export ran, wrote its ZIP correctly, and was never heard of.
* **Preference edits from an import are committed rather than posted.** The caller force-stops this
  app the instant an import reports success — deliberately, because a live process flushes its
  cached preferences at shutdown and would undo the restore — but a posted write has no orderly
  shutdown left either, so the very kill that protected the import was what truncated it.
* **An automated import is spooled to a file** instead of read into memory, since the backup carries
  every font 白い熊 has imported and nothing bounds how many.

---

## 白い熊 GNU Gauguin 0.52.1+001 — 2026-08-31

Built on upstream **0.52.1** (versionCode 77); fork versionCode `770001`. The first fork build on
the 0.52.1 line. This is a sync release: the fork's own features are unchanged from `0.52.0+006`,
and every customization was carried across the rebase intact.

### Inherited from upstream 0.52.1

* **The grid-size slider on the New Game screen was unusable on some displays.** The width and
  height sliders and the square/rectangular toggle were constrained on top of one another, so on
  some screen sizes the slider could not be grabbed at all. The toggle group now sits below the
  sliders instead of beside them.
* **The pre-computed next grid was discarded in some circumstances**, so starting a new game
  recalculated the grid from scratch instead of using the cache.
* The New Game screen's landscape layout is now qualified by width (≥ 500 dp) rather than by
  orientation alone, so narrow landscape devices get the sane layout.
* The New Game screen's grid-size controls use a filled card rather than an elevated one.
* Toolchain: Gradle 9.7.0 and Android Gradle Plugin 9.3.1; ktlint is applied per module rather than
  from the root build script. Kotest, Roborazzi, KSP and SonarQube version bumps, and internal
  Kotlin tidying across the core, human-solver and merge modules.

### Fork

* Rebased onto upstream 0.52.1 — all 85 patched files intact, no conflicts.
* Build counter reset to 1 for the new upstream line.
* Toolchain documentation brought in line with Gradle 9.7.0 / AGP 9.3.1.

---

## 白い熊 GNU Gauguin 0.52.0+006 — 2026-08-02

First release of the fork, built on upstream **0.52.0** (versionCode 76); fork versionCode `760006`.
Everything below is what this fork adds on top of stock Gauguin.

### Fork identity & packaging

* `applicationId` changed to `shiroikuma.gauguin` so the fork coexists with upstream; the namespace
  `org.piepmeyer.gauguin` is deliberately left alone, so leading-dot manifest entries keep resolving.
* App label **白い熊 GNU Gauguin**.
* Fork versioning: `versionName = <upstream version>+<NNN>`, `versionCode = <upstream code> * 10000 + N`.
  The upstream base is read out of upstream's own `AndroidManifest.xml`, so it flows in on every
  rebase and is never hand-edited. The counter is zero-padded to three digits, so APK names, tags and
  release lists sort in build order.
* Own release signing through a gitignored `keystore.properties`, using upstream's existing
  `keystoreExists` block.
* `buildFork` Gradle task: signed release build, APK copied out as `shiroikuma-gauguin_<versionName>.apk`,
  build counter bumped. No ABI suffix — the app has no native code, so the APK is universal.

### The 白い熊 GNU Gauguin UI page

A house settings page reachable from Settings, or directly by long-pressing the Settings cog in the
main screen's navigation drawer.

* **~60 knobs** over Global, Grid, Keypad, Top panel, Drawer, Dialogs and Lists, declared once in
  `GauguinUiConfig.SPECS` — the page, the backup and "reset to defaults" are all generated from that
  one list, so a knob is added in exactly one place.
* **Live preview pinned at the top**, redrawn on every change: a miniature board with cages, cell
  lines, a filled number, a cage clue, pencil marks and a selected cell, plus a keypad row and a
  sample text line.
* **Colour picker** with A/R/G/B sliders, a live hex readout, and one-click swatches prefilled with
  previously chosen colours.
* **Font picker** listing the built-in families plus every imported `.ttf`/`.otf`, each row rendered
  in its own glyphs, with an import button; imported fonts land in the app's private `files/fonts`.
* Every size, weight, thickness and roundness is a slider, and every thickness and radius bottoms out
  at 0, so a border can be removed entirely.
* Visual grammar: a big bold heading per top-level group with a word-width underline, a thin
  full-width hairline between groups, a sub-heading one indent in, rows indented again under that,
  tight vertical padding throughout.
* Per-section fonts fall back to the global font when unset.

### The house look, applied

Defaults are pure black and pure `#FFFF00` yellow — never Material's amber — with no user action
needed on a fresh install.

* `GauguinUi` paints every activity's view tree from `ActivityUtils.configureRootView`: backgrounds,
  text colours, fonts, size scale, and button borders, colours and corner radii.
* The **board** reads the config directly: `GridPaintHolder` for colours and fonts,
  `GridLayoutDetails` for line weights and clue size, `GridCellUI` for number size.
* **Top panel** — its own background, foreground, font, text scale and logo toggle. It is tinted
  rather than backgrounded, so a text colour alone left the theme's tertiary container showing
  through; the tint is set too, and the global pass steps over the subtree.
* **Navigation drawer** — black panel with an accent border drawn as a foreground (a stroke on the
  background would sit under the row list). The header shows the fork's mark, name and version on
  black rather than upstream's Gauguin painting, which the accent tint flattened into one solid
  yellow block. Row colours and font are set on the drawer items, so they survive every rebind.
* **Bottom bar** — house surface, accent navigation, action and overflow icons.
* **Overflow menu** — black, yellow border, yellow text and icons. Themed in XML, because a popup's
  context is fixed when the toolbar inflates its menu and `setPopupTheme` afterwards comes too late.
* **Dialogs** — black fill, accent border of the configured width, configured corner radius, accent
  text throughout.
* **Hint flash** ("0 mistakes") — a Balloon in a window of its own, out of reach of any view walk, so
  it takes the house dialog colours directly: black fill, yellow text, icon and border.
* **Floating action buttons** — black with a border built from the button's own shape appearance.
* **Settings page** — upstream's preference tree is re-laid out through `GauguinPreferences` with the
  same layouts the fork's own page uses: yellow bold underlined headings, tight yellow rows, yellow
  tick boxes, and no list dividers doubling the headings' own hairline.

### Export / Import

* The first section of the UI page: one bordered rounded box, a bordered folder box that is **red
  while unset** and yellow once set, the last-backup line, thin dividers around the category
  checklist, then Cancel alone on the left with Import and Export grouped right as round pills.
* Backups are one timestamped category ZIP, `shiroikuma-gauguin_<yyyy-MM-dd_HH-mm-ss>.zip`, written
  atomically through a `.part` file and deleted on failure or cancel.
* Import merges a backup key by key, skipping unknown or wrongly-typed entries.
* A successful export or import raises a yellow-bordered black dialog whose acknowledgement closes
  the dialog, the panel and the settings page; "Restart now" restarts the app instead; failures leave
  everything open.

### The 保存復元 automation contract

* `EXPORT_STATE`, `LIST_CATEGORIES` and `CANCEL_EXPORT` on one exported receiver, gated by a
  lazily-minted 24-byte token compared in constant time. The switch is **off by default**.
* The receiver only gates and hands off — the export runs in a foreground service, because
  `goAsync()` does not extend the broadcast window. Cancel lives on the exported receiver because the
  service it signals is (correctly) not exported.
* Exactly one terminal reply per request, guarded by an `AtomicBoolean`, sent as a fresh broadcast
  with `FLAG_INCLUDE_STOPPED_PACKAGES`.
* Progress broadcasts carry real counts and the category id, never a percentage.
* No-storage-access is reported by checking the grant with `Environment.isExternalStorageManager()`,
  not by discovering it through a failure.

### Icon & de-branding

* Black-and-yellow traced launcher mark (`#FFFF00` line art on black), across the adaptive
  foreground, the monochrome layer, every `mipmap` density and the Play-store asset; the mark is
  scaled up 20% for optical size.
* The app's name, About and Help screens, and all user-visible links point at this fork; the bug
  report item opens this repo's issue tracker.

### Fixes

* **Tick boxes were boxed in.** A `CheckBox` is a `Button`, so the paint pass's button branch matched
  first and gave every tick box a filled, bordered button background — which also left the branch
  that tints the mark unreachable. Tick boxes now match ahead of buttons, as `CompoundButton`, so
  switches and radio buttons are covered too.
* **The FAB ignored its new colour.** `FloatingActionButton` overrides `setBackgroundTintList` to
  recolour its own shape and never forwards to `View`, so the layout's `android:backgroundTint` kept
  painting over it. The background drawable is now told separately.
* **Settings rows below the fold stayed stock.** The paint pass runs once, when the window attaches,
  so it only ever reached the rows bound at that moment; the settings page now carries its colours in
  its row layouts instead.

---

# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.0.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [Unreleased]

### Added

### Changed

### Deprecated

### Removed

### Fixed

### Security

## [0.53.4] - 2026-11-08

### Fixed

* After solving a game, the new game did not show the undo button.

## [0.53.3] - 2026-10-29

### Fixed

* Main screen: Adds missing insets below the app bar. Fixes 3 navigation mode being unusable.

## [0.53.2] - 2026-10-25

### Fixed

* New game screen: Avoids occasional crash when opening the screen.
* New game screen: Updates layout of preview grid when the grid size changes.

## [0.53.1] - 2026-10-24

### Fixed

* Bumps version code forgotten in 0.53.0.

## [0.53.0] - 2026-10-24

### Changed

* Redesign of new game screen: Uses a vertical scroll area, group options in cards.
* Layout optimizations of main screen, mostly minor edge-to-edge edge cases.

### Fixed

* Hide new statistics screen in release variant. This was visible by fault and is not stable yet.

## [0.52.1] - 2026-08-30

### Fixed

* Fix size selection via slider being unusable on some devices.
* The next grid cache was not used in some circumstances.

## [0.52.0] - 2026-08-01

### Changed

* Enhance readability if a possible number which is already used as a value of a cell in the same 
  row or column. The possible numbers now get a frame and should be visible, including large grids
  like 11x11.
* Changes some core code to use coroutines more heavily.
* Build against SDK 37, that is Android 17.
* Debug variant only: Enhancements of the upcoming history based statistics feature.

## [0.51.0] - 2026-06-11

### Added

* Adds duodecimal numeral system, with base twelve: 0..9, A, B.

## [0.50.0] - 2026-03-27

### Changed

* Split between a 'nishio solution' (using nishio or other probing techniques) and a general
  solution where one can fill all remaining cells via some simple logic. The further solution may be
  converted into an opt-in preference in the future.

### Fixed

* Fixes a crash at start up if the current save game file was corrupt.
* Use multi line titles of preferences, avoids long titles to be cut of.
* Initial pencil marks and filling single cases did not work if a game was restarted.

## [0.49.1] - 2026-02-28

### Fixed

* Fixes the feature "Nishio solution" to treat a solution as valid if it contains errors.
* The preference dealing with broader cage frames does not change the inner cage drawing.

## [0.49.0] - 2026-02-24

### Added

* Added a new preference to draw broader grid cages, to enhance readability and accessibility.

### Changed

* The display of cells whose possible values got changed by filling another cell changed from using
  a frame around these cells to using a slightly highlighted cell background. This should help to
  detect the grid cages without distraction.

## [0.48.3] - 2026-02-07

### Fixed

* Fixed inconsistent Java version of toolchain to always use Java 21 to make F-Droid builds work
 again.

## [0.48.2] - 2026-02-01

### Added

* Adds challenges as new feature (available in debug variant only). Enables the user to play
 pre-calculated grids which are either very easy "zen" grids or the most hard grids which could be
 calculated, but still being solved via the upcoming Human Solver difficulty rating.

### Changed

* Changes internal game lifecycle logic.
* Bump Java version of toolchain from 17 to 21 to make F-Droid builds work again.

## [0.48.1] - 2026-01-24

### Fixed

* Version 0.48.0 APK was not in sync with git, so here comes version 0.48.1 

## [0.48.0] - 2026-01-24

### Added

* The detection of a possible solution to show a button to check this solution was enhanced: It
 supports cells without a possible filled in if this cell is in a row or column which was already
 filled out completely except this single cell. Then, the remaining value of the row or column will
 be checked.
* The upcoming Human difficulty algorithm now detects more variants of nishio (that is solving by
  propagating possible values) when calculating the difficulty of a grid. Currently only available
  in debug builds.

### Changed

* At app start, all saved grids are tested if they need a migration to a newer save game format
  until now. This gets executed in the background to speed up app startup.

## [0.47.0] - 2026-01-17

### Added

* Add a preview when choosing numbers in new game dialog.
* Detect if all remaining unfilled cells contain exactly one possible number and show a button
  to solve the grid if the given values are correct.
* The upcoming Human difficulty algorithm now detects a simple variant of nishio (that is solving by
  propagating possible values) when calculating the difficulty of a grid. Currently only available
  in debug builds.

### Fixed

* Removes unwanted calculation of the upcoming Human Solver when calculating a new grid.

## [0.46.1] - 2025-11-30

### Fixed

* Fix corrupted Android manifest file, leading to an broken CI build.

## [0.46.0] - 2025-11-30

### Added

* All diagrams of the statistic screen now feature maximizing them to a full screen view.

### Changed

* Various optimizations of layout of main screen.
* Upcoming difficulty algorithm got performance speed ups.

### Fixed

* The main screen on large displays may not show all cells of the current grid.
* Loading state aka Ferris wheel animation was distorted at small sizes and has been fixed.
* Loading state aka Ferris wheel animation has been optimized for large size displays.
* The preview in new grid screen gets calculated faster.
* Version number in menu was missing.

## [0.45.0] - 2025-10-02

### Added

- Adds a confirmation dialog if a user requests help by e.g. revealing cells. This should avoid an
 unwanted reset of the current streak. The dialog only gets shown if the action would actually break
 a streak.

### Fixed

- Fixes statistics screen for >999 games played: Avoids unwanted line breaks by using auto size
 texts. This optimizes screen layout for small devices like old phones.

## [0.44.0] - 2025-08-31

### Changed

- Fixes calculation of streaks in statistics.
- Enhances the readability of the math displayed in each grid cage.

### Fixed

- The screen is kept on only if the current grid has not already been solved.

## [0.43.2] - 2025-07-27

### Fixed

- Fixes dynamic colors in combination of plain black as backgrounds: The value of a grid cell was
  not drawn.

## [0.43.1] - 2025-07-17

### Changed

- If the math challenge of a cage overlaps a cells value, the challenge like '5+' gets drawn
  above the cell value to increase its readability.

### Fixed

- Fixes dynamic colors and monochrome mode not supporting plain black as backgrounds.

## [0.43.0] - 2025-07-05

### Added

- Adds new preference to directly dispose the confetti effect when starting a new game. Lets you see
  the new grid without distraction from the first second on.
- Adds link to new homepage under https://gauguin.app.
- Supports Android 16 (SDK 36).

### Changed

- Optimizes performance by saving the possible next grid to file system.
- Optimizes performance of upcoming new difficulty algorithm.
- Enhances upcoming new difficulty algorithm to solve more games.

### Fixed

- Fixes rare occurrences of 'kotlin.PropertyUninitializedPropertyAccessException'.
- Loading an already solved game no longer gets handled as its to be solved (running timer, enabling
  undo etc.)

## [0.42.0] - 2025-06-14

### Added

- Adds new 'monochrome theme', featuring a strict monochromatic main screen. This is not 100%
  polished, feel free to report problems or suggestions.

### Changed

- Optimize layout of main screen for tablets.

## [0.41.0] - 2025-05-17

### Added

- Adds support for an OLED friendly plain black background of remaining screens. This contains only
  the change of the background to plain black. Further modifications to support OLED displays may
  come in the future.
- Highlights duplicates contained in possible numbers if the cells column or row already contains
  a cell with the value put into it.

### Changed

- Changes save game format. (Uses null-able field to store the user value of a cell.)
- Small theming enhancements like using dynamic color for the hint button.
- Reword preference 'Pencil marks in 3x3 grid' to 'Layout of pencil marks' to clarify its purpose.

### Fixed

- Fixes missing menu if the theme gets changed by the using via theme chooser.

## [0.40.0] - 2025-04-27

### Added

- Adds possibility to select multiple difficulty levels when creating a new grid.
- Adds support for an OLED friendly plain black background of the main screen (first iteration).
- Grid difficulties get persisted, avoids recalculation of difficulties when loading a grid.

### Changed

- Introduces versioning of the save game format with on-demand migration to the latest version.
  Caused by supporting multiple difficulty levels at once.

### Fixed

- Activate workaround with the new edge-to-edge layout on Android 10.
- Fix layout issues regarding edge-to-edge layout, mostly dealing with tablets.

## [0.39.1] - 2025-04-16

### Fixed

- Avoid consuming key presses while playing when the key press is not related to Gauguin. Fixes
  devices not reacting on pressing the volume keys.

## [0.39.0] - 2025-04-14

### Added

- Adds translation into Russian.
- Lets you fill a cell of a single cage by long pressing onto the cell.
- Supports Android 15 via target SDK version.
- Implements edge to edge support. Please report any issues caused by this, as there are many
  dimensions and device types out in the wild.

## [0.38.0] - 2025-04-09

### Added

- Make the grid playable via physical keyboards:
  - '<Digit>' (0..9): Add or remove a possible value
  - '<Meta>' + '<Digit>' or '<Shift>' + '<Digit>' Fill in a value directly via 
  - '<Space>' or '<Enter>': Fill single possible via 
  - '<Del>': Delete all possibles of selected cell
  - '<Backspace>': Undo last step
  - '<?>' show hint popup

## [0.37.2] - 2025-04-08

### Fixed

- Fixes inconsistent release preparation.

## [0.37.1] - 2025-04-08

### Fixed

- Fixes inconsistent release preparation.

## [0.37.0] - 2025-04-08

### Added

- Statistics: Highlight last game in scatter plot and streaks diagram.

### Changed

- Statistics: Compress streak diagram to show one streak per column. Avoids redundant entries when
  showing long streaks.

## [0.36.0] - 2025-03-30

### Changed

- Optimize for split screen on phones.

### Fixed

- Avoid sliding in the menu into the main screen by dragging from one side of the screen. This
  ensures that while interacting with the grid, the the menu does not start to slide in from the
  side. To open the menu, use the menu button located at the corner below.

## [0.35.0] - 2025-03-17

### Changed

- Speeds up new difficulty algorithm (only available in debug variant).
- Speeds up creation of preview grid.

### Fixed

- Disable undo functionality if the current grid has already been solved.
- Avoid change of focus when revealing the cells of the current cage.

## [0.34.1] - 2025-02-03

### Added

- More info if an exception occurs while loading grids.

### Changed

- Downgrade JSON dependency to hopefully fix exceptions when loading grids.

## [0.34.0] - 2025-01-26

### Added

- Adds separate choosing of the theme and night mode to use. Enables using dynamic colors in dark
  mode or using the system setting of the light/dark mode.
- Debug version only: Adds new difficulty classification algorithm. It needs balancing and
  performance optimizations.

### Fixed

- Fixed a bug crashing the app if the settings dialog was opened and the device does not support
  dynamic colors.
- Avoid setting dynamic color mode if the device is not capable of this feature.

## [0.33.0] - 2024-12-21

### Changed

- Moved UI for theme switching from preferences screen to the main menu. Just open the burger menu
  and find the button straight on top.

### Removed

- Remove the `DependencyInfoBlock` from Gauguin APK. Avoids Google cipher magic.

### Fixed

- Fix theme switching if either the old or the new theme is the dynamic theme from Material You.

## [0.32.0] - 2024-11-10

### Added

- The undo steps a a grid are included when it gets saved. This means that the undo steps get lost
  no longer it the grid gets loaded, including auto-saved grids.

### Changed

- Show the game solved dialog if the grid shown at the start of the app has already been solved.
- Build against Android 15 (that is SDK 35). Proper edge to edge support has still to come.

## [0.31.3] - 2024-10-19

### Fixed

- Main screen did not update when starting a new game in some circumstances.
- Fix missing average marker in statistics.

## [0.31.2] - 2024-10-13

### Fixed

- Fix crash during start if the app has never been started before.

## [0.31.1] - 2024-10-10

### Fixed

- Fix crash using Android 8 and 9 by not reusing font builder instances.

## [0.31.0] - 2024-09-30

### Changed

- Change font to display numbers in grid from Lato to Inter.
- Upgrade Kotlin from 1.9.x to 2.0.20, including dependencies.

### Fixed

- Fix Ferris Wheel animation by re-adding Ferris Wheel lib using our own fork, see
  [https://github.com/meikpiep/Ferris-Wheel](https://github.com/meikpiep/Ferris-Wheel).
- Fix too high similarity between mathematical symbol '×' for multiplication and '+' for addition by
 switching the font from Lato to Inter.

## [0.30.3] - 2024-09-16

### Fixed

- Temporary remove any usage of the Ferris Wheel lib. This means no animation when generating a new
  grid. The lib was only deployed via JCenter which was shutdown recently, lacking any repository
  to download the lib for a build.
  We will work to get the lib/animation back soon.

## [0.30.2] - 2024-09-16

### Fixed

- Fix F-Droid build by using a local copy of the Ferris Wheel lib contained in the code repository.
  Caused by a overseen hard shutdown of the deprecated JCenter servers. This is a workaround,
  the libs last update was 2018, we will see if any new artifacts can be published in a convenient
  way.

## [0.30.1] - 2024-09-14

### Fixed

- Adds missing changelog entries in metadata.

## [0.30.0] - 2024-09-14

### Added

- Scatter plot visualizing the difficulty and duration of the grids played.

### Changed

- Complete overhaul of the statistics UI, using bento grids. Further improvements of gathering
 statistics are likely to come.

## [0.29.1] - 2024-08-07

### Changed

- Cells with a revealed value are immutable.

### Fixed

- Fixed bug where one could reveal cells even if the current game was already solved.
- Avoid overlapping bottom app bar items if the main screen is in landscape mode.

## [0.29.0] - 2024-07-22

### Added

- Adds changelog info via F-Droid by using Fastlane metadata format.

### Changed

- Use Fastlane instead of Triple-T Gradle Plugin to upload releases to Play Store.

### Fixed

- Fix layout of new game screen for small devices in landscape mode.

## [0.28.0] - 2024-07-07

### Added

- Translation into Traditional Chinese.

### Fixed

- Fix missing grid preview in new game screen, which occurred for some popular screen types.
- Fix generating rectangular grids.
- Fix equalizing best time to no longer be handled as a new best time.

## [0.27.0] - 2024-06-12

### Added

- Add possibility to share application log via button at about dialog.

## [0.26.0] - 2024-06-12

### Changed

- Pencil marks using with 3x3 preference have a layout consistent to the number key pad layout.
- Optimize layout of pencils marks via 3x3 preference if using a maximum of 6 values.

### Removed

- Remove code deleting legacy save games at start up. Old save games were migrated to the new format
 from quite few versions on. Recent versions did not contain the migration code anymore and just
 deleted the old games. From know on, these old games get ignored at all.
 If you ever did install a non-ancient version of Gauguin, your games will already have been
 migrated.

### Fixed

- Avoid rare exception on game initialization.
- Fix main screen being stuck if a new game has not been calculated yet.

## [0.25.0] - 2024-05-10

### Added

- Translation into Arabic.
- Adds difficulty ratings of most variants of square grid sizes from 8x8 to 11x11. Includes a slight
  change of existing difficulty ratings. For background information about the difficulty ratings see
  [separate documentation](docs/calculating-difficulties.md).

### Changed

- Replaces the about dialog with a more modern one, using a regular activity to cover the whole
 screen.
- Updates Android Material to version 1.12 (Beware of the slider!).

### Fixed

- Try to fix the bug where the hint popup shows an obviously wrong number of mistakes, once again.

## [0.24.2] - 2024-04-13

### Fixed

- Fixes failing unit tests which were overseen. Affects F-Droid build only which would fail if a
 test fails. Play Store and the APK at GitHub are not affected as they do not relate to test code.

## [0.24.1] - 2024-04-11

### Fixed

- Try to fix the bug where the hint popup shows an obviously wrong number of mistakes.
  This is done by cleaning up the code regarding to the state of the game in the hope this may
  solve the issue.

## [0.24.0] - 2024-04-03

### Added

- Translation into French.
- Add language choosing per system settings from Android 13 on.

## [0.23.0] - 2024-03-19

### Added

- Translation into Simplified Chinese.
- Switch to compact key pad buttons and alter the layout automatically if a grid with size greater
  than 9 gets played and the display dimensions are phone wise limited.
- New option the allow grids with size greater than 9 to obtain most of the screen, which means
  getting a rectangular (that is a non-square) grid layout. This may look a bit less elegant than
  the usual one, but features more space to display readable pencil marks and so on.

### Fixed

- The info box shown when finishing a game gets no longer squeezed if there is not enough space left
  for it. Instead of, the box may overlap the grid.
  This is not pretty, but a kind of workaround especially when using a rectangular grid shape,
  minimizing the space left to be used by e.g. this info box.

## [0.22.1] - 2024-03-11

### Fixed

- Fixed popup showing difficulty ratings in colors missing necessary contrast to be readable.
- Fixed hint popup not showing when using landscape orientation on a phone.

## [0.22.0] - 2024-03-10

### Added

- Added all difficulty levels of 7x7 and 8x8 grids.

### Removed

- Removed migration of old save file format. The new format has been introduced in version 0.18.0
  in January 2024. Every version from 0.18.0 until including 0.21.1 migrates all saved games at app
  start automatically.
  If you update from <= 0.18.0 to >= 0.22.0, all games will be deleted.

### Fixed

- Fixed restarting a solved game.
- Fixed display of the chosen numeral system in new game screen.
- Fixed minor layout issues.

## [0.21.1] - 2024-03-01

### Fixed

- Fixed the hint popup blocking the following tap in the way that the game seems to not respond.

## [0.21.0] - 2024-02-24

### Added

- Added all difficulty levels of 6x6 grids.
- Adds a icon on the main screen to indicate if the current game values are not calculated via the
  usual decimal numeral system. The icon will show the larger digit of that numeral system, that is
  2, 4, 8 or F (indicating the hexadecimal system).

### Changed

- Re-implements the hint popup: It got more colorful and should indicate at first sight if there are
  any errors by different background color and icon. The popup is disposable via a single tap at
  any place on the screen.
- A long tap on a empty cell now copies common pencil marks of the cells in the same cage.
  Works on an empty cell (no value set and no pencil marks) if all non-empty pencil marks of the
  other cells of the cage contain the same or a similar set of pencil marks. 

### Fixed

- A solved game could not be restarted.
- Avoids statistics diagrams to show only a part of the data.

## [0.20.0] - 2024-02-06

### Added

- When solving a game, the keypad gets swapped by a card view which states the win of a game. It
  also shows if it was the first game solved ever, or the first kind been solved, or a best time
  which could be made.
- Added more detailed statistics. After solving at least one game, three diagrams visualize
  - The difficulty of the games solved.
  - The play time of the games solved.
  - The streak history of all games.
  There is currently no statistics by game variant. Feedback warmly welcome.

### Changed

- Move the popup messages of the main screen to the absolute bottom of the screen, now covering the
 bottom app bar. Avoids covering the bottom row of number buttons when checking if there are errors.
- Mark 'Fast Finishing Mode' as stable.
- Show hours of play time only if the game lasts longer than one hour.

### Removed

- Removed message when cheating/revealing cells. It seemed to be not motivating at all.
- Removed the possibility to shift the keypad from center to the left and right.

## [0.19.1] - 2024-01-23

### Fixed

- Avoid static color at main top frame when using dynamic colors.
- Fix pencils marks of new games when auto filling single cell cages.
- Fix restarted games to show recently modified cells of the previous game.

## [0.19.0] - 2024-01-21

### Added

- Added all difficulty levels of 4x4 and 5x5 grids.
- Added support of dynamic colors.
- Added new preference to set the maximum size of a grid cell, from 24 dp to 96 dp.

### Changed

- Converted images from PNG to WebP to reduce download and app size.

## [0.18.0] - 2024-01-05

### Added

- Added all difficulty levels of 3x3 grids.
- Added new preference to automatically fill single cages when starting a grid.

### Changed

- Limit maximum size of a grid cell to 96dp. Avoids overly huge cells.
- Grids now get saved via Yaml files. A migration of the old XML files will be triggered
  automatically when starting the app.
  This enables further development of grid types, removes a lot of legacy code, a relevant technical
  dept and makes the main developer sleep better.

### Removed

- Removed grid size 2. From now on, the minimum size of a grid is 3. This is due to three facts:
  - Not all variants of 2x2 grid could be calculated successfully.
  - The difficulty values of 2x2 grids were nearly all < 1.0 which would turn into misleading
    difficulty levels reaching from 0 to 0 or such things.
  - I think nobody actually plays such small grids.
  If you had faith in 2x2 grid, give me a ping and thus motivation to include such grids.

### Fixed

- Fixed load screen loading the wrong grid when clicking directly on the card surrounding the grid.
- When saving a grid and loading it, the current options where not saved until now. From now on, you
  can save a grid, go to the new game screen and alter any option you like. If you load your saved
  grid, all options where taken from that saved game. Previously, you could be stuck with e.g. a 6x6
  grid with the values 1..6, but altering the values between saving and loading to values 0..5 lead
  to a loaded grid, demanding values 1..6, but showing the key pad values 0..5.
- Loading a saved game via directly clicking on the grid area loaded the wrong game. 
- Fixed Fast Finishing Mode to display the value of the selected cell.
- Fixed grids showing binary, negative numbers to display proper values.
- Fixed old grid flashing when a new grid was started.

## [0.17.0] - 2024-01-02

### Added

- Added a popup displaying the difficulty levels and their respective boundaries. May be reached by
  - Tapping at the difficulty info at the top bar on the main screen.
  - Using the info icon near the difficulty choice in the new game screen.

### Changed

- Changed appearance of cells dealing with cheating and errors:
  - Revealed cells appear in gray scale.
  - If a cage a filled but does not match its math result, all cells get an red background and the cage gets a red outline.
  - If two cells in a row or column get filled with the same value, both cells get a red background.
  - When using the menu item 'Show errors', all wrongly filled cells get a red background and the value is displayed in a red color, too.
  This should clarify if a cell was revealed (grayscale), if there is an error regarding the cell (red background) or if the value itself is wrong (red value).

### Fixed

- Fixed 'Show errors' which did not work at all.
- The popup to inform that a game was won gets dismissed as soon as the user starts another game.
- Fixed deactivated number button colors in light theme which used the same colors as active ones.
- Fixed inconsistent appearance of the hint button of the main screen.

## [0.16.1] - 2023-12-25

### Fixed

- Fixed F-Droid build by ignoring a local key store if it does not exist.

## [0.16.0] - 2023-12-20

### Added

- Add option to display number in other number systems as the usual decimal system. Enables using
  number systems with a base of 2, 4, 8, 10 and 16. The cage text now spans over the hole cage if
  needed. Furthermore, the cage text got an adaptive size. When playing with huge numbers like the
  Fibonacci sequence, there is a good chance that not all numbers are readable on a classic phone
  screen.
- Add separate tab containing options regarding to numbers in new game screen.
- Add badges to tabs in new game screen indicating if the tab contains options which were moved from
  the default options.
- Add confirmation dialog when resetting statistics.

### Changed

- Rework light theme to use the colors of Gauguin more directly and enhance readability.
- Optimize Fast Finishing Mode:
  - Only activate it if there are cells with a single pencil mark left.
  - Exit the mode as soon as there is no cell with a single pencil mark.

### Fixed

- When revealing a cell or cage, the pencil marks get updated, too.
- Avoids breaking the streak if a new game has not been played yet.
- When playing with a tablet sized device in landscape mode, the app bar did not use the full width of the screen.

## [0.15.1] - 2023-12-11

### Fixed

- Fix bug where the top area of the main screen is squeezed to the right and thus unreadable.
- A restarted game now no longer shows a non-zero count of mistakes.
- A new game now no longer shows a non-zero number of filled cells and mistakes in rare circumstances.

## [0.15.0] - 2023-12-06

### Added

- Beta feature: 'Fast Finishing Mode' to rapidly fill cells at the end of the game. This is an opt-in beta feature, feel free to try out via preferences and report any feedback.
  The core feature (rapidly entering numbers) should already work, the mechanism to activate it is still in flow. Currently, entering three single pencil marks via long tapping consecutively will activate it.
  The ui elements blocking the keypad are far from finished, but functional and highly visible.
  The grid ui with yellow contrast color will likely not be changed.
- Add a bunch of calculated difficulties to let the user choose which difficulty he/she wants to play.
  Calculated til now: All square game variants up to 9x9 with advanced settings untouched.

## [0.14.0] - 2023-11-27

### Changed

- Optimize layout of both the main screen and the new game screen. The underlying variants of the layouts stay the same, but there should be now a better chance to display a consistent layout which matches the current window size.
- Optimize scrolling in new game screen.

### Fixed

- Fix layout of the main screen when using a 8' tablet with aspect ratio of e.g. 16:10.

## [0.13.1] - 2023-11-24

### Added

- Add translation of one forgotten string.

### Fixed

- Fix cages with division and result '0' to be always shown as filled wrong

## [0.13.0] - 2023-11-21

### Changed

- UI optimization: Change position of '0' on the key pad to only be positioned as the last number if it is the first and lowest possible number. This retains 1, 2, 3 as the first row of numbers.

### Fixed

- Fix statistics about started, hinted and solved puzzles which were stuck at 0.
- Avoid showing the "undo" option while displaying the errors if there is no error or no move to be undone.
- Fix behavior of the "undo" option while displaying the errors to behave completly the same as use the undo button of the app bar.
- Fix padding of the grid on the new game screen.

## [0.12.1] - 2023-11-18

As Google play refuses to accept this version code after an aborted creation of a release, this is technically the same as 0.12.0 with an increased versin code and version number.

## [0.12.0] - 2023-11-18 [YANKED]

### Added

- Add German localization.

## [0.11.0] - 2023-11-18

### Added

- Add monochrome launcher icon to be used with e.g. Android 13 and Themed Icons.

### Fixed

- Possible numbers were overlapping with other UI elements and popping out of the cells bounds.
- If there are two values entered in one row or column, only count the wrong value as a single mistake.
- When revealing the value of a cell, the possible numbers of this cell are now cleared.
- Revealing of selected cell or selected cage was not working reliable.

## [0.10.1] - 2023-11-12

### Fixed

- Fix bug where the difficulty of game variants may not be chosen even thought the difficulty is known of the game variant.
- Fix bug where a restart of a game does not clear the possible numbers.
- Fix layout bug where the main screen and other screens were using a tablet like layout but being modern smartphones having >480dp wide displays.

## [0.10.0] - 2023-11-06

Bumps used Java version from 1.8 to 11 as needed by Material Drawer from Mike Penz.

### Added

- Show drawing 'The Siesta' from Paul Gauguin when opening the navigation drawer.

### Changed

- Use third party navigation drawer, enabling badges to display the number of saved games.

### Deprecated

### Removed

* Remove the `DependencyInfoBlock` from Gauguin APK. Avoids Google cipher magic.

### Fixed

- Fix new preference values which were ignored. From now on, dark mode gets activated and the settings of possible numbers are changed.
- Fix initial help dialog was not showing up.

### Security

## [0.9.4] - 2023-10-31

### Changed

- Update forgotten version number to 0.9.4 and version code to 4

## [0.9.3] - 2023-10-31

### Security

- Use matching version of Gradle wrapper jar and ensure that the wrapper in use matches the SHA256 hash of the original one. 

## [0.9.2] - 2023-10-30

### Added

- Add changelog.

## [0.9.1] - 2023-10-29

### Added

- Add a privacy policy demanded by the Google play console.

### Removed

- Remove running SonarQube as it breaks the F-Droid build. Will be re-enabled soon.

## [0.9.0] - 2023-10-29

Initial release.

Main differences to HoloKenMod 1.6.1, from which this project was forked:
- Adds more grid options and more flexible grid sizes, including non-square grids
- Migrates code from Java to Kotlin
- Uses Android Material Components
- Overhauls complete UI overhaul, using theme based on a picture from Paul Gauguin

# Changelog

What people using LiteDash notice, in English. The full history (in Spanish) is in [CHANGELOG.md](CHANGELOG.md).
Format [Keep a Changelog](https://keepachangelog.com/en/1.1.0/), versions [SemVer](https://semver.org/).

## [Unreleased]

### Added
- **Head unit CAN box** (new module, off by default): on SPD head units where it's verified (for now, with the BMW
  MINI profile), the speedometer and the fuel and battery gauges read the car through the head unit's CAN box, with no
  OBD or GPS. Turn it on in Settings → Modules, which only shows it on those head units.

## [1.14.14] - 2026-12-17

### Changed
- **"App in a window" widget:** the app now fills the whole widget, without the frame that was left around it.

## [1.14.13] - 2026-12-17

### Added
- **"App in a window" widget** (Arrange your home → Add → Navigation): Waze, Maps or any app, live inside a widget on
  your home, next to your car, your music and the rest. Tap the widget while arranging to choose the app.
  - It uses Android's free-form windows: it needs Android 10 or newer and a screen that allows them. If they are off,
    the widget tells you how to turn them on (Developer options) and lets you try anyway.
  - The window steps aside when you open Settings, the app drawer or another page, and comes back to its place
    afterwards. If you close the app, one tap on the widget opens it again.
  - One app in a window per page.

## [1.14.12] - 2026-12-17

### Changed
- The report and the anonymous screen count now say whether your screen can open apps in Android's free-form window
  (one word, nothing about you), to learn on how many screens another app could be shown inside the home. The privacy
  policy explains it.

## [1.14.11] - 2026-12-17

### Added
- **App drawer columns** (Settings → Home & look → Bar): choose how many apps go in each row, from 4 to 8, or leave it
  on Auto (as before).

### Fixed
- **The map no longer wobbles when driving straight.** Small changes in the GPS heading (a few degrees) no longer turn
  the map, the Auto view or the compass; it still turns in curves.

## [1.14.10] - 2026-12-17

### Added
- **Music on start** (Settings → Apps → Music, off by default): when you start the car, if nothing is playing, LiteDash
  presses play on your music a few seconds later. The screen's own radio and Bluetooth are left alone: they resume by themselves.

### Fixed
- **Bluetooth OBD no longer stays on "Connecting" forever.** If the adapter doesn't answer in 20 s, LiteDash drops that
  attempt and tries again; and if an attempt has been stuck for a long time when you come back to the screen, it starts
  over.
- The Music report says what Z-Link and NowaLink send (their broadcasts and notifications, without the text), to tell
  whether the Android Auto or CarPlay song can be shown.

## [1.14.9] - 2026-12-17

### Fixed
- **Speed cameras are announced without a route too.** With "Speed cameras" and voice guidance on (Settings → Apps →
  Navigation → Guidance), LiteDash says "Speed camera ahead" as you get near one from your downloaded maps even when
  you aren't navigating; before, they only showed on the map. Once per camera, only the ones ahead of you, and while
  the GPS is in use (for example, with a map on screen).

## [1.14.8] - 2026-12-16

### Fixed
- **Sun-based theme and brightness use where you really are.** On screens that don't keep a last location, LiteDash
  worked out sunrise and sunset from a spot in Mexico, so in other countries the theme never switched on time (#133). It
  now gets a location (the weather's or one quick reading) and remembers it.
- **The speed-limit beep no longer silences the factory radio on NWD screens** (#134): if the radio was playing and the
  screen took its sound away to beep, LiteDash gives it back.
- **Smarter parked mode** (#132): it only shows up after the car has been still the whole time (not at a traffic light
  after driving without touching the screen), only with the home screen in view, and it goes away by itself when the car
  moves.
- Problem reports now include the screen's volume before and after pressing + or − on NWD screens, to fix the volume
  buttons that do nothing on some of them.

## [1.14.7] - 2026-12-16

### Changed
- In Workshop → Adapter and trips, "Top bar" now sits below Engine hours: when you turn it on, its button is right there.

## [1.14.6] - 2026-12-16

### Added
- **Engine hours in the top bar:** with the engine hours meter on, its hours can go next to the time (in red when a
  service is due). Pick them in Workshop → Adapter and trips → Top bar → Engine hours.

## [1.14.5] - 2026-12-16

### Added
- **Engine hours:** counts how long the engine has been running while the OBD scanner is connected and, if you want,
  reminds you on the home screen every 100, 150, 200 or 250 hours for a service ("Remind me later" or "Done"). It is
  in Workshop → Adapter and trips → Engine hours; off by default.

## [1.14.4] - 2026-12-16

### Added
- **Car readings in the top bar:** up to three readings from the OBD scanner (engine temp, battery, trip economy…)
  next to the time. Tap them to open the Workshop. Pick them in Workshop → Adapter and trips → Top bar; off by default.

## [1.14.3] - 2026-12-16

### Changed
- The fuel economy gauges say which is which ("NOW" or "TRIP") next to the unit when they are small.

## [1.14.2] - 2026-12-16

### Added
- **Trip economy:** a new gauge with your average economy (km/L or mpg) since you started the car, next to the
  instant one. It starts over when the car has been off for half an hour. Needs the OBD scanner; add it like any gauge
  (Arrange home → Add → Gauge).

### Changed
- The OBD scanner report says when each failure happened, to find out why it disconnects.

## [1.14.1] - 2026-12-15

### Added
- **More useful reports:** a problem report now says how much free memory the head unit has, how much LiteDash uses and
  the app's last crash. It tells us whether Android closed LiteDash (or your music app) for lack of memory, or whether
  something failed.

## [1.14.0] - 2026-12-15

### Added
- **Lanes:** before each turn the guide tells you which lane to use. The card shows one arrow per lane (the ones that
  work are highlighted) and, on highways, the green exit sign ("Exit 12 · Toluca"). In the Car view the lane lines are
  painted on the road and your car moves to the right lane in the last 300 m. With arrows from the map or the online
  route, the voice says it too ("use the right 2 lanes"). It comes from your downloaded maps (where the map has no
  arrows, it is worked out from the turn) and from the online route. Turn it off in Settings → Apps → Navigation →
  Guide → Lanes.

## [1.13.4] - 2026-12-15

### Added
- **TopWay head units:** when you send a "Day and night / headlights" report, LiteDash notes what the screen sends while
  you write (shift into reverse, turn the lights on, open a door). With that we will learn to read headlights, reverse
  and doors on each TopWay.

## [1.13.3] - 2026-12-14

### Changed
- **Theme and brightness:** "When is it night?" now sits right below Brightness, and "Keep the screen on" goes last.
- **Radio with "Return to LiteDash after opening it" off:** while you pick a station in the radio app, LiteDash no longer calibrates the
  sound; it does so when the radio goes back to home on its own.
- **Offline maps:** if you download the map from the route card and the network drops, the download no longer keeps
  waiting all session once you close it; resume it with its button.

### Fixed
- **Allow notifications:** on head units without Android's notification access screen, the button now opens Android
  Settings (before, it did nothing).

## [1.13.2] - 2026-12-14

### Changed
- **Jeep Renegade tires:** the "My adapter reaches the body network" switch moved from the Workshop to Tires → Sensors,
  next to "Car (OBD)", where it's used. It only shows up on cars that need it.
- **Speed limit beep:** clearer options: "Beep plays through" and "Silence repeated beeps after" with "Keep beeping".
- **Brightness:** the "In all apps" help now sits below its selector.

### Fixed
- **Widgets from other apps:** the list sees right away apps that turn their widgets on or off, without restarting
  LiteDash.
- **Offline:** opening "See its states" from a map request always fills the search with what you were looking for.
- **Update:** if a version comes without its checksum, the APK is no longer downloaded for nothing.
- Small smoothness improvements when spinning the car on its platform and when asking for the song on NWD head units.

## [1.13.1] - 2026-12-14

### Changed
- **Go back to home when the screen isn't touched:** it no longer takes you out of the Workshop or Tires, which you
  leave open to watch sensors, charts or diagnostics while you drive.
- **Notification badges:** paused music no longer puts a dot on its app's icon.
- **Screen off:** with "Keep the screen on" turned on, Android no longer goes to sleep while the screen is off with the
  moon button; a tap turns it back on.

### Fixed
- **Roundabout guidance:** if your destination is on the roundabout, it now says "Enter the roundabout" (before, it said
  nothing until you arrived).
- **Cross streets:** the names no longer sit on top of your arrow or your car.
- **FYT head units:** if the head unit is no longer an FYT, the service for its Bluetooth music turns itself off.

## [1.13.0] - 2026-12-14

### Added
- **Cross streets:** while you drive, the map shows the names of the streets you are about to cross next to each
  intersection, without internet: they come from your offline maps. It works on the flat and 3D map, with or without a
  route, and doesn't cover the map's own street names or the buttons. Turn it on in Settings → Apps → Navigation → Map
  look → "Cross streets" (off by default).

### Fixed
- **Offline maps:** sometimes, when LiteDash opened, a map you had already downloaded showed as not downloaded (no offline
  route, search or streets) until the app was opened again.

## [1.12.3] - 2026-12-14

### Added
- **Open doors:** on head units whose CAN box reports the doors (HCN units with CarInfo for now), LiteDash shows on your
  car which door or the trunk is open, and marks it on the top view in the Workshop. Turn it on in Settings → Your car →
  Open doors (it only shows up if your head unit reports them); for right-hand drive, "Swap front doors".

### Fixed
- **Wi‑Fi OBD on head units with mobile data:** the connection to the adapter no longer goes out through the SIM and it
  connects even though the adapter's Wi‑Fi has no internet.

## [1.12.2] - 2026-12-14

### Improved
- **Go back to home when the screen isn't touched:** the time only counts while LiteDash is showing, and it doesn't go
  back while a confirmation question is open.
- **Fuel tank:** the tank size accepts a comma or a point and is shown the way your language writes it.
- **Music on FYT head units:** title and artist arrive together and the play button changes as you tap it.

### Fixed
- **Widgets from other apps:** a widget that showed as "no longer here" when the head unit turned on comes back by itself
  in a few seconds, and the others no longer flicker when another app is installed or updated.
- **Speed cameras on the map:** they show up or go away when you download or delete a map, without restarting.
- **Speed limit beep as navigation:** it no longer gets cut halfway.
- **Radio with "Return to LiteDash when opening it" off:** the widget now shows it as playing.
- **Factory tire pressure:** on cars that don't report it, it no longer flips between "Searching" and "not available".
- **Fuel gauge:** the marks were wrong with tanks of 1000 liters or more.
- **Settings → Your car:** it follows "Interface size".

## [1.12.1] - 2026-12-14

### Added
- **Notification badges:** a dot on the icon of apps that have notifications, in the bar and in the app drawer. Turn it on
  in Settings → Home & look → App bar. Off by default.
- **Keep the screen on:** for those using LiteDash on a phone or tablet, the screen no longer turns off while LiteDash is
  showing. Settings → Home & look → Theme & brightness. Off by default.
- **Go back to home when the screen isn't touched:** if you leave the app drawer or Settings open, LiteDash returns to the
  home screen by itself after 1, 2 or 5 minutes. Settings → Home & look → Home. Set to "Never" by default.
- **The speed limit beep can sound like navigation:** if you can't hear the "Beep when you go over" beep over the factory
  radio, try "The beep sounds like: Navigation" in Settings → Apps → Navigation → Guidance.
- **Stop beeping after 30 s or 1 min:** if you stay over the limit, the beep goes quiet by itself and comes back when you
  slow down and go over again. Set to "Never" by default.

### Improved
- **GPS:** LiteDash also uses the position other apps are already asking for (Waze, Android Auto), and "Finding your
  location…" tells how many satellites the antenna sees.
- **Reports:** they include the satellites and where the last GPS fix came from, and more details about the factory radio
  when it can't be controlled.

### Fixed
- **Jeep Renegade tires:** in 1.12.0 they didn't show even with "My adapter reaches the body network" turned on, because
  the Renegade's engine uses a different network than other cars. They are read now.
- **Glass:** the text on filled buttons and pills (such as "Arrange home") no longer has a shadow.

## [1.12.0] - 2026-12-13

### Added
- **Widgets from other apps:** put your Android apps' widgets (maps, calendar, weather, music…) on your home screen. While
  arranging the home screen, add the "Widget from another app" widget and pick one from the list, with its preview and
  size. They follow LiteDash's light or dark theme, resize like the others, and their gear has "Widget settings" and
  "Change widget". If you uninstall the app, the spot waits and comes back when you reinstall it. Only on head units with
  Android's widget service.
- **FYT head units:** the song, play/pause, next and previous of the factory Bluetooth and USB music now work from LiteDash.
- **Jeep Renegade tires:** factory pressure and temperature over OBD, with adapters that reach the body network (such as
  vLinker MC or OBDLink MX). Turn it on in Workshop → Adapter and trips → "My adapter reaches the body network" (only
  shown for a Renegade).
- **Test the voice and the beep:** buttons in Settings → Apps → Navigation → Guidance.

### Fixed
- **Voice guidance:** a moment of silence before each phrase, so some head units don't swallow the first word.
- **GPS:** released a few seconds after nothing uses it, and right away after 10 minutes parked with the screen off.

## [1.11.5] - 2026-12-12

### Added
- **Speed cameras on the map without a route:** with "Speed cameras" on (Settings → Apps → Navigation → Guidance) they
  show on the map even when you aren't navigating: in the widget, the big map and the map background. Off by default.
- **Fuel in liters:** in Settings → Workshop → Adapter and trips choose percent or, with your tank size, liters
  (gallons with US units).
- **Card background for the car:** in the car widget's options you can give it the same glass card as your other
  widgets, so it doesn't blend into the map background. Off by default.
- **Dacia in the catalog:** the Sandero, Duster, Logan, Jogger, Spring and Bigster also show under Dacia.
- **Radio: return to LiteDash or stay:** a new switch in Settings → Apps → Radio so opening the factory radio doesn't bounce
  you back to LiteDash.

### Fixed
- **Roundabouts:** guidance now says "At the roundabout, take the 2nd exit" instead of one turn per segment.
- **Tires:** no more "no signal" when a sensor dozes off while you're stopped in traffic; only after 30 minutes with
  no data.

## [1.11.4] - 2026-12-11

### Added
- **Display platform:** your car on a round base, like at a dealership, on the home screen and in Settings → Your
  car. Pick its color (match theme, graphite, silver, white or gloss black), thickness (thin, medium or thick) and a
  light along its bottom edge, in the interface color or any color you like. Off by default.

### Changed
- **In Settings → Your car the car stays in view while you edit it:** in landscape it sits on the left and the
  options scroll on their own on the right. In portrait everything stays in one column.

## [1.11.3] - 2026-12-10

### Fixed
- **You requested a map that was already there and didn't know:** when you type in "I want my country's map",
  LiteDash checks whether it already exists and tells you right there, with a button to download the state, or
  "See its states" if you typed the country.
- **The map search didn't find your state** if you wrote its local name (Melaka) or with one letter too many or too
  few (uttrakhand). Now it does, and when nothing matches it says so instead of staying blank.
- **Weather no longer leaves the map without precise location:** turning it on also asks for exact location, so the
  map finds you on head units with no network location.

## [1.11.2] - 2026-12-09

### Added
- **10-band equalizer** on NWD screens that have it: 32 Hz to 16 kHz, with + and −, in Settings → Apps → Music →
  Equalizer, below bass, mid and treble. Moving a band switches the preset to Custom. Codes documented by
  CleanLauncher (@jhontandazo008). Thanks to whoever asked for it on Facebook.
- **HCN CAN box diagnostics** in the report: doors and turn signals as the screen sees them, to start drawing open
  doors on your car. #7.
- **The catalog reaches 26 models:** Jeep Wrangler Unlimited 2018–2024, Audi A3 2004–2012 and Toyota Corolla
  2014–2016, plus new models of the Nissan Tiida, Renault Sandero RS and Jeep Patriot.

### Changed
- **Ukrainian reviewed** end to end, with formal address and Cyrillic units. Thanks to yura253. #89.

### Fixed
- **The map said "Finding your location…" without saying why:** it now tells you if Android location is off (with a
  button to its settings) or if LiteDash only has approximate location (with "Allow").
- **Screens that wouldn't let LiteDash be the home screen** even though the system said yes (Spreadtrum uis8581a):
  LiteDash now notices, tells you, and "Choose LiteDash" opens the screen's home settings.

## [1.11.1] - 2026-12-08

### Fixed
- **Cover art stuck on the previous song** in the Music widget (the full-bleed cover from 1.11) with players like
  Poweramp, which announce the new song with the old cover and send the right one a moment later. It now switches to
  the right cover, and so does the card's color tint.

## [1.11.0] - 2026-12-08

### Added
- **Christmas in LiteDash** (only from December 1 to January 6): the icon wears a Santa hat, and in the startup
  animation the hat drops in place of the last dot. Optional **Christmas lights** over any Design, at the top of the
  screen, on the bar and over the widgets (map included); they come turned off; turn them on in Settings → Home &
  look → Design. A **Christmas Design** with a snowy forest by night and by day (if you applied it, you keep it).
  And a seasonal car in the catalog, the **Christmas sleigh**, downloaded like any other model. With the clock set
  wrong nothing Christmas shows up; once the time is fixed it appears without reopening LiteDash.
- **Notice when your screen has no voice:** voice guidance stayed silent without saying why on screens that ship
  without text-to-speech. Settings → Apps → Navigation → Guidance now says so and takes you to Android's voice
  settings. If the voice didn't start, it tries again on its own with the next phrase. Thanks to wyattissoquiet-byte. #88.

### Changed
- **Glass that's really see-through:** the middle of the glass cards shows your wallpaper almost sharp, the edge blends
  in with no visible line, and white text gets a soft shadow so it reads over bright photos.
- **Full-bleed cover art in the Music widget:** with the glass skin, on a big widget the cover fills the whole card, as
  is, with a shade only at the bottom for the text; on wide ones, the sharp cover sits on the right over a blurred copy.
  Small widgets keep the cover in its square. Idea taken from the StradaOS launcher.
- **Clock and Volume with a card:** the card button on these two widgets finally adds one. The ones you already had
  stay as they were (no card); new ones come with a card, like in the Design thumbnails.
- **Screen off:** with the screen black, guidance, voice, the speed-limit sign and its beep keep going; when you
  reach your destination, guidance closes on its own. With no guidance and 10 minutes without moving it lets go of
  the GPS to rest; tap the screen and it asks for it again.
- **Voice guidance in split screen:** it stays quiet while you have another app next to it (like your maps app), so the two don't talk
  over each other.
- **Trip history:** only recorded with a phone linked through LiteDash Connect (what's already saved stays).

### Fixed
- **Apps when the screen turns on:** while Android hands over the list, the drawer says "Loading apps…", the bar keeps
  your favorites in place and the App widget opens your app right away (before it showed empty or asked you to pick an
  app). Thanks to facenorthpixel. #84.
- **Split screen:** tapping twice in a row no longer counts as the split failing. Thanks to AfromD. #61.
- **Music widget:** finds the song by looking at every app that's playing, not just one.
- **Speed-limit beep:** keeps its 10 seconds even if the sign goes away for a moment, and no longer keeps beeping with
  the home screen stopped.
- **Offline maps:** an interrupted download resumes on its own when you're back on unmetered Wi-Fi (on Android 7 and
  older too) and no longer carries on over mobile data; a passing error or a wrong clock no longer deletes what you
  downloaded; if a region can't be deleted, it tells you.
- **Online search:** if it doesn't answer, it gives up after 15 seconds instead of waiting forever.
- **In miles:** guidance rounds distances the same way as the speedometer.
- **NWD screens:** music and equalizer commands no longer pile up when the screen's service restarts.
- **Bluetooth (BLE) tire pressure:** the sensor search restarts every 25 minutes so it doesn't lose them.
- **LiteDash Connect:** two photos in a row from the phone no longer overwrite each other, and the trip history comes
  through complete.
- **Fewer crashes:** a failure reading the apps, deleting a region with a full disk or a USB OBD cable failing to open
  no longer close LiteDash.

## [1.10.2] - 2026-12-05

### Changed
- **Car catalog:** pick a make first and only its models show up, one make at a time (no more "All" with the whole
  list). Tap the make again to close it; search still looks through every make.

## [1.10.1] - 2026-12-05

### Added
- **Reminders:** the notice now has "Remind me later" next to "Done"; it hides it until tomorrow.
- **Notices you can close:** "Design applied" and the new-car notice have an ✕ to dismiss them right away.

### Fixed
- **Settings → Your car:** the car no longer runs off wide, short screens; it only takes the height that's left.
- **Guidance in a short Map widget:** the speed-limit sign no longer covers the turn arrow or the map credits; when it
  doesn't fit at the bottom left, it moves to the right.
- **Map pills** (street, place, offline map): round corners like the rest, without clipping the text.

## [1.10.0] - 2026-12-05

### Added
- **Phone screen:** a new widget (Navigation group) that shows what's on your phone on your car screen, with LiteDash
  Connect 1.2.0: open Google Maps, Waze or your music on the phone and tap "Show" in Connect. View only (you use it from the
  phone), over the same encrypted phone link, with no cables or extra apps. Fit the whole picture or fill the widget; it
  only runs while the widget is on screen.

## [1.9.4] - 2026-12-05

### Fixed
- **Factory radio on 8227L/AC8257 screens with `com.ts.MainUI`:** LiteDash now finds it on its own as the screen's radio
  (that app is called "Bluetooth", so the Radio widget was left without a radio and you had to search for it or install a
  shortcut app). Settings shows it with its radio's name. Thanks to cristianpaixao-code and abellido. #58, #81.

## [1.9.3] - 2026-12-04

### Added
- **Screen off:** a new bar button (the moon; add it in Settings → Home & look → Bar). It turns the screen black while your music keeps
  playing, and a tap turns it back on. On NWD screens it really switches the backlight off and steering-wheel keys still
  work; there it also wakes up by itself with reverse gear or a call.
- **Factory tire pressure for Jeep** (Wrangler JL, Gladiator and Grand Cherokee) over OBD, with data from
  [OBDb](https://github.com/OBDb). The Patriot and Renegade don't report it over OBD. #82.

### Fixed
- **NWD factory music player:** the Music widget now shows its song (its broadcast couldn't be read before).

## [1.9.2] - 2026-12-04

### Added
- **QF screens (TS10 and similar, `com.qf.bluetooth`):** the Music widget shows your phone's song from the factory
  Bluetooth, and play, pause, next and previous control it without opening its app; "Open app" goes straight to its
  music screen. Using the protocol documented by [Astra H Launcher](https://github.com/Koretion/Astra-H-Launcher).

## [1.9.1] - 2026-12-04

### Added
- **Beep when you go over the limit (optional):** one beep when the sign turns red, and another every 5 seconds if you
  go 5 km/h (3 mph) over that. Off by default; turn it on in Settings → Apps → Navigation → Guidance → Speed limit.

### Fixed
- **TopWay screens with their own Bluetooth chip (`com.tw.bt`):** play, pause, next and previous in the Music widget now
  control your phone's music (before, the song showed but the buttons did nothing). #68.

## [1.9.0] - 2026-12-04

### Added
- **Full guidance with your downloaded maps:** while guiding you see the street's **speed limit** (it turns red if you go
  faster; you choose the margin) and **road alerts**: stop signs, speed bumps, speed cameras and toll booths, with their
  distance. Speed cameras are off by default (in some countries warning about them is not allowed).
- **Voice guidance:** says the turns ("In 300 meters, turn right"), the arrival and the road alerts with your screen's
  voice, lowering the music while it talks. Turn it off in Settings → Apps → Navigation → Guidance, where the limit and
  the alerts are too. Requested in #83.

## [1.8.5] - 2026-12-04

### Added
- **NWD screens (Allwinner T3), more complete:** play, pause, next and previous on the factory Bluetooth without opening
  its app, and LiteDash asks for the song when it arrives without a title; "Calibrate sound" first tries switching the
  screen to Bluetooth music; the volume in the bar and the Volume widget shows the screen amplifier's level; and in
  Settings → Apps → Music, an **Equalizer** for the amplifier (preset, bass, mid, treble, loudness, balance and
  fader). Codes taken from CleanLauncher (@jhontandazo008), with credit.

## [1.8.4] - 2026-12-04

### Added
- **NWD screens (Allwinner T3):** "When is it night?" → Car headlights works without learning, using the screen's own
  headlight signal; "Open LiteDash on startup" also reacts to these screens turning on (and doesn't open when they
  turn off); the Music widget shows the song, artist and play state from the factory Bluetooth. Signal names taken
  from CleanLauncher (@jhontandazo008), with credit.

## [1.8.3] - 2026-12-04

### Fixed
- **Bluetooth OBD on screens with unstable Bluetooth:** if the screen's Bluetooth keeps turning off and on by itself,
  LiteDash stops reconnecting the adapter every time and waits a few minutes, so it doesn't get in the way of your
  phone's Bluetooth. "Connect" in the Workshop still tries right away.

## [1.8.2] - 2026-12-04

### New
- **Volume at a glance:** a Volume widget keeps the music volume bar on the home screen; tap or drag it, and screens with
  key-only volume get + and −. Choose whether it shows + and −, puts the number at the start or the end, and how thick
  the bar is; it fits in a single row or column. Based on the proposal by @pabsan-0 (#76).

### Fixed
- **Routes to pedestrian areas:** routes to places in pedestrian areas (like Bellas Artes) now take you to the closest
  street and tell you to walk the rest, instead of "No route found".
- **Music player crashes:** tapping the notification while LiteDash was closed, and picking a folder on Android 8 screens.
- **Turning Bluetooth on:** if the screen doesn't allow the window to turn it on, its settings open instead of the app
  closing.

## [1.8.1] - 2026-12-04

### New
- **Zoom while guiding:** in Settings → Apps → Navigation → Map look pick Near (as before), Medium or Far to see further
  ahead while guiding; it applies to the Map widget, the full-screen map and the map background (#70).

### Changed
- **Your car while guiding too:** with "Your car" chosen, your car shows in the Map widget and the full-screen map while
  guiding (the map background keeps the arrow) (#78).
- **Frosted over the map background:** it's now matte; before it looked almost the same as Glass (#77).

### Fixed
- **Far streets on the tilted map:** they no longer look wider or "snap" as you get closer; they keep their width up to
  the horizon (#75).

## [1.8.0] - 2026-12-03

From your phone to the screen, without casting anything.

### New
- **Send a place from your phone:** in Google Maps, Waze, WhatsApp or any app tap Share → LiteDash Connect and the screen
  opens the map with the route ready to Go, even if you're in another app. If the phone isn't connected, it's sent when
  it connects (needs LiteDash Connect 1.1.0).
- **Your next Google Maps or Waze turn on the screen:** if you navigate on your phone, the arrow, distance and
  instruction show up in the Map widget (with Connect's notification access).

## [1.7.1] - 2026-12-03

### Changed
- **LiteDash Connect and the new cards:** the screen now tells your phone if you use Frosted cards and the widget border,
  and lets you change them from Connect (with the new Connect version).
- **More useful reports:** the Music report says which factory Bluetooth it found on your screen, and the Radio report on
  HCN screens says how the radio could be muted. This helps fix the screens that still fail sooner (#17).

## [1.7.0] - 2026-12-03

A live map and widgets your way.

### New
- **3D map without a route:** the map tilts, faces where you're going and zooms in or out with your speed, like in
  guidance. Settings → Apps → Navigation → Map look → View: 3D (Flat by default).
- **The street you're on, under your arrow:** while driving, the street name sits right below you (also on the map
  background).
- **Your car on the map:** instead of the arrow, your car seen from behind (Map look → Your position: Your car).
- **Widget border:** thin or thick, in the interface color or your own (Settings → Home & look → Interface → Cards)
  (#66).
- **Frosted cards:** matte glass, lighter than Glass (#65).
- **Turn by itself:** the car on the home screen turns slowly while you're not touching it (Settings → Your car; off by
  default). If the car is too big for the screen's memory, it stays still (#54).

### Changed
- **Compass:** one tap goes Heading up → 3D → Always north.

## [1.6.2] - 2026-12-02

### Fixed
- **Split screen that crashes the system:** on screens where Android can't split (on some, its interface closes), after
  two tries in a row split screen turns itself off and apps open full screen. Settings → Apps → Split screen tells you,
  and you can turn it back on.

## [1.6.1] - 2026-12-02

### New
- **Compass on the map without a route too:** on the Map widget (under the search button) and on the full-screen map
  (above + and −). One tap switches between "Heading up" and "Always north" for every map.

### Fixed
- **The map didn't face where the car was going** on screens whose GPS always sends 0° or sends no speed: the heading now
  comes from how you move.

## [1.6.0] - 2026-11-29

Your own Designs, a different wallpaper on each page and more things from your phone.

### New
- **Your Designs:** save your home as it is (layout, colors and wallpaper) under any name and go back to it in one tap.
  Find them in Designs → "Yours"; you can rename and delete them.
- **A wallpaper per page:** each page can have its own photo or wallpaper (Settings → Home & look → Home → Wallpaper →
  "This page's own wallpaper"). A Design now puts its photo only on the page where you apply it.
- **With LiteDash Connect 1.0** (the phone app): the history of your trips, tires and reminders, changing the theme,
  colors, cards, Design and page from your phone, and sending a photo from your phone as wallpaper. Trips are kept on
  your screen; turn it off in Settings → Phone → "Save my trips".

### Changed
- Settings → Home & look → Home → Wallpaper shows the one for the page you are looking at.
- **Guidance over the map background:** the turn card is smaller and shows the whole instruction, so it fits between
  your widgets (#57).

### Fixed
- **Radio on 8227L screens with `com.ts.MainUI`:** play and "Open app" opened the Bluetooth screen; now they open the
  radio (#58).
- **Phone that would not connect the first time:** if another app on the phone holds the link's port, Connect 1.0 uses
  a fallback one and the screen looks for it there.

## [1.5.30] - 2026-11-28

A new Design and wallpapers by category.

### New
- **Emerald Design:** pure glass over a green aurora at night and mist in the valley by day, with your car in the
  center. Find it in Settings → Home & look → Home → Design.
- **Wallpapers by category:** the LiteDash wallpaper gallery is split into Photos and Colors.

### Changed
- The Designs gallery shows all six in two rows of three.
- **Layouts:** the one recommended for your screen comes first, and of "Car in the middle" and "Cards below", which were
  nearly the same, only one is offered. If you already had either applied, your home doesn't change.

## [1.5.29] - 2026-11-28

Finer glass, and widgets that use their space.

### Changed
- **Speedometer and gauges** (Dial and Gradient styles): the arc fills its widget, with no gap below or above, and the
  ring no longer looks thin at small and medium sizes.
- **Weather** in a tall widget: the next days go in a list, with their high and low.
- **Workshop:** the health ring grows with the widget.
- **Phone and Android Auto / CarPlay** when large: the icon grows and sits in the center with its name.
- **Glass:** each card's shadow is softer and takes the color of your wallpaper; round buttons and pills over the map
  get the same light rim as the cards.

### Fixed
- With very detailed wallpapers, the glass edge left repeated blotches along the rim.
- Over the map background, street names no longer run across the cards.

## [1.5.28] - 2026-11-27

New glass and landscape photos in the Designs.

### New
- **Real glass:** the edge of every card bends your wallpaper like thick glass, with a hint of color, and the rim shines
  depending on where the light comes from. It shows best over a photo rather than a plain background.
- **Glass thickness** (Settings → Home & look → Interface → Cards): Thin, Medium or Thick.
- **Landscape photos in the Designs:** Graphite, Cloud, Track and Neon come with a photo that shows off the glass, one for
  day and one for night. If you already had a Design applied, your wallpaper doesn't change: apply it again to get the
  photo. The previous wallpapers are still in the gallery.

### Changed
- In light theme, glass cards show more of the wallpaper and lift off it with a soft shadow.
- Over the map background, cards get their light rim.
- The Designs gallery shows each one with its photo.
- On low-memory screens the glass doesn't bend the wallpaper, but it does get the new light and outline.

## [1.5.27] - 2026-11-27

Bluetooth music fixes and clearer names.

### Changed
- **Swiping on the Music or Radio widget changes the song or station again.** Swiping from any other widget or from an
  empty spot still changes the page.
- The "Route" layout is now called **"Map and speedometer"** (it was confused with the Route Design).

### Fixed
- **"Open app" on the Bluetooth tab of Music** did nothing when the song came from your phone through Android's
  Bluetooth: it now opens your head unit's Bluetooth app or, if there isn't one, the Bluetooth settings.

## [1.5.26] - 2026-11-26

Layouts are back, fewer Designs and much cleaner wallpapers.

### New
- **Layouts are back** (when arranging the home screen and in Settings → Home & look → Home): they only change how the
  page is laid out, within the theme you have; they don't touch colors, wallpaper or car.

### Changed
- **5 Designs remain:** Graphite, Cloud, Track, Route and Neon. If you had Column, Sand or Forest, your home screen stays
  as it is.
- **Cleaner Design wallpapers:** redone with no grain and sharper, and LiteDash now shows them in full color (they used
  to show dots or bands). If you already had a Design applied, its wallpaper updates by itself.

## [1.5.25] - 2026-11-26

Factory Bluetooth plays by itself in more cases, and a way to help us add your head unit.

### New
- **Export the Bluetooth app** (Settings → Apps → Music → Bluetooth): if your head unit doesn't show your phone's
  music, save a file with its factory Bluetooth app and device details (no personal data) to send to
  support@litedash.dev so we can add it.

### Fixed
- **No Bluetooth sound when the phone was already playing** (Autochips head units like some Essgoo, #13): once you've
  found how your head unit plays, LiteDash asks it for the sound as soon as the phone starts playing, with no need to
  tap ▶. Not during a call, with the radio playing or with the car moving.
- **The "Control the music from your phone" notice did nothing** if LiteDash had left the sound check pending when it
  opened: tapping it now opens the head unit's Bluetooth app.

## [1.5.24] - 2026-11-26

Phone music over Bluetooth shows up in its tab on more head units.

### Fixed
- **Bluetooth: the phone's song didn't show until you switched tabs** (Essgoo and similar head units, #13): if the song
  arrived a moment after the Music widget opened, its buttons did nothing. Now it picks it up as soon as it arrives.
- **Empty Bluetooth tab with the music under "App"** (SPD and other head units whose Bluetooth app LiteDash doesn't
  recognize, #49): the Bluetooth tab now shows and controls the phone's music.

## [1.5.23] - 2026-11-25

Real liquid glass, Designs with day and night wallpapers, and a home screen that's easier to swipe.

### New
- **Liquid glass:** glass cards show your wallpaper sharply and bend it at the edge, like thick glass, with a fine
  glint on the corners. Works from Android 6; on low-memory head units the wallpaper isn't bent.
- **Designs with day and night wallpapers:** each Design has two sibling wallpapers and, with "Day and night",
  LiteDash sets the right one by itself. The wallpapers are new, with color and shapes that show off the glass.
- **Arrow / Car in the Map widget too:** during guidance the switch appears in the widget (when it's at least 240 dp)
  and your choice is kept when you open it full screen and come back.

### Changed
- **Picking a Design asks for confirmation** ("Apply the … design?") instead of the Apply button; Undo is still there.
- **Swiping changes page from any widget** (before, only from an empty spot). The map and your car keep their gesture.
- **Track** shows your car on the road; **Route**, a bigger car; **Cloud**, a much lighter wallpaper.
- Design thumbnails show the factory car.

### Removed
- **Stack widget:** if you had one, the widget that was showing stays in its place.
- **Layouts:** Designs remain. Your home screen doesn't change when you update.
- **"Light edge"** in Cards: the glass now has its own shine.
- **Swipe to change song** on the Music and Radio widgets (it clashed with changing page); it still works full screen.
- **Your car on the map background:** it's always the arrow there.

## [1.5.22] - 2026-11-25

Two things that used to work and had been lost: learning the headlights from brightness, and factory Bluetooth sound.

### Fixed
- **Car headlights from screen brightness:** on many head units the only thing that changes when you turn the
  headlights on is the brightness. "Learn headlights" offers it again (you pick it, as "Brightness") and recognizes it
  even if the brightness doesn't land on the exact same number. Since 1.4.162 it said "No setting changed" on those
  screens.
- **Factory Bluetooth with no sound** (head units with no GPS or OBD in use, like some Essgoo and Autochips units):
  tapping ▶ on the Music widget asks the head unit again to switch its sound to Bluetooth. Before, only tapping the
  "Control the music from your phone" notice did, and that notice went away as soon as the phone started playing.

## [1.5.21] - 2026-11-25

Link your phone without a camera: with a 6-digit code.

### Added
- **Link with a code:** in Settings → Phone, a 6-digit code now shows below the QR code. If your phone can't read the
  QR (broken camera or no permission), tap "Type a code" in LiteDash Connect and enter it. The rest is the same: you
  confirm on the phone and that's it. Needs LiteDash Connect 0.7.0 or later.
- The code changes every 5 minutes, once it's used and after three wrong tries: it can't be guessed by trying.

## [1.5.20] - 2026-11-25

Designs: change your whole home screen with one tap. And online routes now work on screens with Android 9 or older.

### Added
- **Designs:** 8 complete styles (Graphite, Cloud, Track, Route, Column, Neon, Sand and Forest). One tap sets layout,
  wallpaper, theme, cards, colors, map and speedometer, with **"Undo"**; afterwards you edit everything as usual. Find
  them in Settings → Home & look → Home and while arranging. All free.
- **Stack widget:** 2 to 5 widgets in the same spot; swipe or tap the dots to switch.
- **New welcome** in three steps: your Design, your name and your car.
- **Light edge** your way on glass cards: none, thin or bold (Cards).

### Changed
- **New glass:** glass cards show more of your wallpaper, with a reflection and a shadow, and no longer have the
  white edge by default (if you liked it, pick "Thin" or "Bold").
- Templates are now called **"Layouts"**. New installs start with the Graphite Design; if you update, your home screen
  doesn't change.

### Fixed
- **Online routes on Android 9 and older:** it always said "Couldn't plan the route online", because those screens
  can't connect to the routing server. The request now goes through litedash.dev, which only forwards it.
- **Car lights:** learning them is no longer lost if your screen switches modes when you turn the headlights on, the
  state is read again when you come back to LiteDash and, if no setting changed, it tells you what to check and lets
  you send a report.
- A Design keeps your "Day and night" theme if you were already using it.
- **Factory Bluetooth:** tapping ▶ no longer opens the screen's Bluetooth app on its own; only the "Control the music
  from your phone" notice does.

## [1.5.19] - 2026-11-25

Mexico's maps at half the size, ready for what's next (lanes, exits, speed cameras).

### Added
- **Lighter maps:** streets are now stored only once. All of Mexico goes from 825 to ~400 MB (Estado de México from 56
  to 31 MB) and looks the same. Mexico for now; other countries will switch over without you doing anything.
- **"Update"** next to each state you had already downloaded, with its new size: it's optional and your current map
  keeps working.
- A state's map, streets and search come in a single download you can pause and resume.
- Private and gated-community streets are drawn too.

### Fixed
- **Pick an image (Android 11–12):** on screens where storage can't be read, "Recent" now shows your photos instead of
  empty folders.
- A route to a gated community no longer says "no way": it takes you to the nearest street.
- If power is cut in the middle of a map download, what was downloaded isn't lost; "Cancel" always responds.

## [1.5.18] - 2026-11-24

Navigating no longer takes you away from your home screen: guidance lives in your map, with your music and widgets right
where you left them.

### Added
- **Navigation inside the Map widget:** tapping "Go" doesn't change the screen; your widget starts guiding you with the
  turn, the arrival time and "End". It shows more or less depending on its size; tap it to see it full screen.
- **Two views, one button:** on the full-screen map (and the large widget) switch between **arrow view** and **car
  view**.
- **The map background navigates too**, with the guidance cards floating in the gap between your widgets.
- **Next-turn notice** at the top when you're on another page, in Settings or with music full screen; tap it to go back
  to the map. The Navigate button on the bar shows a dot while guidance is on.
- **Closer:** the arrow view gets closer to the street when you're going slowly.

### Changed
- The separate navigation screen (and its player) is gone: music is your usual widget.
- With guidance running, "Navigate" (bar and steering wheel) takes you to it; the magnifier on the full-screen map
  changes the destination.

### Fixed
- "See route" no longer stays open on arrival, and when guidance ends the map centers on you again.

## [1.5.17] - 2026-11-24

New maps: cleaner, with a route even if you haven't downloaded your state, and navigation that looks the way it should.

### Added
- **Online route without downloading the map:** if you don't have your state's map (or you're going to another one),
  the route is drawn online and navigation guides you just the same. On your car's side you'll see "download the map"
  with its button; when it finishes, your car shows up with the blue strip without stopping the guidance. With no
  internet and no map, it asks you to download it, as before.
- **New map colors** (slate blue at night, light by day) and three options in Settings → Apps → Navigation:
  **Default**, **Like my interface** and **My own color**.
- **The route "flows":** soft arrows move along the line toward where you're going (turn it off in "Animate the
  route"; on slow screens they stay still).
- **Closer navigation:** the right-hand map is tilted and at street level, zooms out with speed and flattens before
  each turn. Move it with your finger and "Follow me" brings it back.
- Roundabouts with "take exit N".

### Changed
- Widget, map background and full-screen map are always flat; no buildings, lighter.
- The full-screen map opens straight to search: no compass or "Mark here" (long-press still marks a spot).
- Rounded position arrow.

### Fixed
- The search list closes when you tap outside it or press back.
- When you start navigating while stopped, the map already faces where the route leaves.

## [1.5.16] - 2026-11-24

Tidier Settings that are easier to find things in, and a whole country's maps in one tap.

### Added
- **A whole country's map:** in Settings → Apps → Navigation → Offline, search your country (e.g. "Mexico"): it comes
  first with **"Download all"** and its size, with all its states below. They download one after another, with progress
  and Cancel.
- **"Mark here"** on the full-screen map: tap the pin button, move the map to the crosshair and mark the spot without
  long-pressing.
- **Add widget** right from Settings → Home & look → Home.
- **Reset the trip** from the Trip and Road widget options (with a confirmation).
- A "Use LiteDash Connect" button when your screen's Bluetooth music can only be controlled from the phone.

### Changed
- **Settings reorganized:**
  - Home & look: Home · **Language & units** (km/°C on top, in view) · Bar · Interface · **Theme & brightness**.
  - The background (image or map) is picked in Home; "Hide the Android bar" moved to Bar.
  - **Weather** is now a module (Settings → Modules), like Workshop and Tires.
  - **About & help** (was System): "Report a problem" has its own tab.
  - Modules → Permissions lists every permission and only asks when you tap it.
  - Workshop always has tabs, with "Adapter and trips"; Tires: Sensors · Pressure and alerts · Calibrate · On the home screen.
- **Languages and countries:** a few are shown, with "See all".
- **One map look** for every widget and the full-screen map (Settings → Apps → Navigation); the "Full" map is gone (it
  didn't work for routes or search).
- **Guidance:** back no longer ends it (only the red button), it closes by itself 30 s after arriving, and shows "—"
  without speed.
- **Phone:** the app you pick is used by the widget, the bar and the steering wheel.
- Tapping the car shows it big by default. Same names on the bar and the wheel, and plainer texts.
- New icon for the Android Auto / CarPlay button.
- Light theme: grey texts easier to read. Round scales for mpg and gal/h.

### Fixed
- What you had picked in the Phone or Android Auto / CarPlay widget, or in a Map widget's look, is kept.
- Routes no longer wait on the network while planning; turn restrictions are followed better.
- Old map caches nobody used anymore are cleaned up (up to ~25 MB).

## [1.5.15] - 2026-11-23

This week's full audit: many small fixes across the app. What you'll notice most:

### Added
- **Android Auto / CarPlay button on the bar** (and a steering wheel action). It opens your projection app (ZLink,
  AutoKit, CarLetter, Open Headunit…) or the one you pick in **Settings → Apps → Android Auto / CarPlay**. Like any
  button, you can remove or move it. The Bluetooth button opens only Bluetooth again.
- **"Dim the background"** next to your wallpaper: keep your image cleaner or more subdued (#34).
- **+ and − buttons** on the full-screen map, for head units where the two-finger gesture doesn't respond.
- **Shuffle** for Files music, one tap away in the full-screen player.
- **Map downloads resume:** if the network drops they continue where they were (on their own when internet returns,
  or when you tap "Download"), and you're told beforehand if a map doesn't fit.

### Changed
- **Settings → Apps → Navigation** now works like Music and Radio: pick **"Navigate with"** (LiteDash map or Maps app)
  at the top and its options appear below. "Your maps app" accepts any app with "Other app…".
- **Offline maps are easier to find:** the list says whether it's downloading or failed (with "Retry"), state maps show
  with any map style, and the search finds the state or the country in any language.
- **Languages:** all 21 downloadable languages are visible (before they only showed when typing). With "System" and a
  system that isn't in Spanish, LiteDash shows in English or in the language you already downloaded.
- **Glass cards over the map background** are now smoked glass instead of a flat panel (#32), and the Weather widget
  looks like the other cards (#33).
- Place search sorts better: first what's named exactly like what you typed and what's nearby.
- With the bar hidden, a tap on any free spot brings it up. In the app drawer, "Choose" lets you hide an app or see
  its info without long-pressing. Applying a template over a page with widgets asks first.

### Fixed
- **"Open LiteDash on startup"** failed on some startups; it also recognizes ignition on more head units (TS10 / QF,
  Autochips, Jancar).
- **Music:** the on-screen button always does what it shows (no more pressing play twice); the steering wheel now
  tells radio from music; Bluetooth on Android 6–8 shows the song; on head units whose Bluetooth can't be controlled,
  the widget says so instead of showing a play button that does nothing.
- **Guidance:** it tells you when you leave the route, a recalculated route no longer starts backwards, and when you
  end guidance the route is drawn again from where you are.
- **Weather:** on Android 6–10 it could get stuck on "Looking for the weather…"; offline it shows the forecast
  temperature.
- **OBD:** steadier with clone adapters; it no longer insists on the USB cable permission; "Disconnect" is respected.
- **Tires:** on head units without a clock battery the history is kept, so the slow leak warning can work.
- **Head units without a clock battery:** when the date is wrong, LiteDash says so instead of "check your internet".
- Your car → Models: the catalog no longer says "Checking…" and "Couldn't download" at once, and has "Retry".
- With the light theme and a wallpaper, the Settings menu and what sits outside cards are readable again.
- Over a hundred minor audit fixes (memory, background work, texts and permissions).

## [1.5.14] - 2026-11-18

### Changed
- **Arrange the bar without long-pressing:** in Settings → Home & look → Bar, tap a button on the bar (or one of its two
  lines, or your favorites) and move it with the arrows, or take it off with "Remove". On many head units long-press
  and drag didn't respond well. On the home screen you can still drag as before.

## [1.5.13] - 2026-11-18

### Changed
- **New glass, crystal style:** glass cards now have almost no fill: your wallpaper shows through, less blurred and with
  livelier colors, with an edge of light that starts at the corner. If your image is very bright (or very dark with the
  light theme), the background behind each card is dimmed just enough for the text to stay readable.
- **"How visible" now goes from crystal to solid:** in Settings → Home & look → Interface, all the way left is pure
  crystal and moving right fills the card with its color. Crystal is the default.
- On pages with the map as background, cards keep their previous fill (the map moves and can't be blurred).

## [1.5.12] - 2026-11-18

### Changed
- **The card sample is your real home screen:** in Settings → Home & look → Interface, the sample uses the piece of your
  wallpaper at home-screen scale and the card has the same glass as your widgets (it used to show the whole wallpaper
  shrunk and without blur, so it didn't match what you got).
- **Narrow, tall Music widget:** the buttons are centered when there is no room for the cover on the side; if the widget
  is a bit taller, a small cover shows next to the title.

## [1.5.11] - 2026-11-18

### Changed
- **Route and 3D guidance: clearer about why they ask for the map:** the notice now says they use the downloaded map of
  your state or country even with internet, with a button straight to the download. If there is no map for your area
  yet, the "Available maps" button takes you to the list, where you can also request yours.

### Fixed
- **The volume control with glass cards** no longer shows see-through over the home screen (it was unreadable): it is
  always a solid card.
- **Cut-off cover in the Music widget:** in a narrow, not very tall widget the cover showed as a thin strip on top; when
  it doesn't fit properly it is left out and the title and buttons are centered.

## [1.5.10] - 2026-11-18

### Fixed
- **The steering wheel play/pause button now pauses on the first press:** if music (Spotify or another app, or your
  files) was already playing and the Music widget was off screen or didn't know yet, the wheel button sent "play"
  again instead of "pause", and you couldn't pause without touching the screen. LiteDash now checks whether the app is
  playing at that moment before deciding.

## [1.5.9] - 2026-11-18

### Added
- **Home button on the bar:** takes you back to the dashboard and closes whatever is open or full screen (map, music).
  It shows up at the start of the bar; move or remove it like any other button.
- **Arrange the bar from its settings too:** Settings → Home & look → Bar now shows the bar itself; drag the buttons
  to reorder them, remove them with the x and move the two lines that split it.

### Changed
- **The route fits the screen:** when you tap "Route", the map frames the whole way using all the free space, by
  width or height depending on the route. It used to zoom out too far: the route looked small and sometimes the map
  from that far wouldn't load.
- Your favorite apps, while you haven't picked any, show a star when arranging the bar (they had the same icon as
  "All apps").

## [1.5.8] - 2026-11-18

### Changed
- **"Use an external maps app" now covers everything:** the option in Settings → Apps → Navigation picks a single
  path. Off (the default), everything uses the LiteDash map: a tap on the Map widget, Home, Work, the bar and the
  steering wheel; the maps app button is gone from the widget, and so is "Open in…" on the place card. On, the widget
  still shows the map with your arrow, but a tap opens your maps app directly (Waze, Google Maps…), and so do Home,
  Work, the bar and the steering wheel.
- **Home and Work on the LiteDash map:** with the external app off, tapping them opens the place on the LiteDash map,
  ready to plan the route.
- **The Map widget no longer has a compass:** that belongs to navigation (still on the full-screen map and the guide).

## [1.5.7] - 2026-11-18

### Changed
- **Countries with maps, in plain sight:** Settings → Apps → Navigation → Offline → By state now always shows the
  available countries (Mexico, United States, Puerto Rico, Canada and Colombia); tap one to see its states. They used
  to be hidden behind "Other states" and many people requested a country that was already there.
- **Offline opens on "By state"** even when the screen doesn't know where you are yet (it opened on "By zone" and the
  states weren't even visible), and turns the GPS on while it's open to put your state on top.
- The technical report includes which maps you have downloaded.

## [1.5.6] - 2026-11-18

### Changed
- **The route notice is no longer confusing:** it said "For the route without internet, download your state's map" and
  many read it as having no internet. LiteDash plans routes with your state's downloaded map; the notice now says which
  one is needed ("you need the map of Jalisco") and explains that zones are only for viewing the map.
- **"Download map" button on that notice:** it takes you straight to Settings → Apps → Navigation → Offline.
- If there is no map of where you are yet, the notice says so instead of sending you to download something that doesn't exist.

## [1.5.5] - 2026-11-18

### Changed
- **Natural turns in guidance:** at corners the blue route no longer makes a square corner; it follows the curve a car
  takes when turning, and your car follows it.

### Fixed
- **Tidal and other music apps missing from the list** (Settings → Apps → Music → App): apps that declare themselves
  as music apps now show up even if they don't offer their library, and Tidal, Qobuz, SoundCloud and Pandora always do
  when installed. (Any other app can still be picked with "Other app".)

## [1.5.4] - 2026-11-18

### Fixed
- **The blue route line was missing on Android 8.1 and older:** on many head units the route was not drawn in guidance
  ("Go") or on the map next to it. Now only the visible part is drawn, and it works on any screen.
- **Guidance no longer recalculates endlessly** when you leave a parking lot or the GPS is far from the street (the
  card flickered between "Recalculating" and "Waiting for location").
- The route is calculated again by itself if your real location turned out to be far from the last known one, and when
  the list of states arrives after opening without internet.
- In guidance, the time, the speed and the next turn no longer overlap Android's status bar.
- "View route" picks the right zoom on screens with low or very high density.

### Changed
- **Cleaner, Tesla-style guidance:** the route is a plain blue ribbon (no white edge or glow) and two-way streets get a
  single thin yellow line instead of two.
- **Lighter map:** when stopped it no longer redraws 30 times a second (GPS drifts even when you don't move); map
  pieces are drawn without reading the disk again, on threads with lower priority than the interface, and with a memory cap.
- Every route and recalculation reuses the open router (it used to reopen the streets file each time).

## [1.5.3] - 2026-11-18

### Fixed
- **Android 8 and older:** after picking a place in the map search, the keyboard opened again and covered the place
  card (Route, Favorite, Home/Work). Now the keyboard hides and the card shows up.

## [1.5.2] - 2026-11-18

### New
- **Offline maps for three more countries:** the **United States** (all 50 states, Washington, D.C. and Puerto Rico),
  **Canada** (all 10 provinces and 3 territories) and **Colombia** (all 33 departments). Each state complete in a
  single download; big ones weigh more (California is ~700 MB): download them on a good connection.

### Changed
- **Routing uses far less memory:** only what it explores, not the whole state (in California, a city route goes from
  ~46 MB to ~1 MB), so big states also work on 1 GB screens.
- If a trip doesn't fit in your screen's memory, LiteDash tells you ("This trip is too long…") instead of closing.

## [1.5.1] - 2026-11-17

### Changed
- **One tap on the map opens LiteDash navigation.** The Map widget always opens the LiteDash map full screen (search,
  route and guidance); your maps app (Waze, Google Maps…) is on its corner button.
- The bar's navigate button and the steering wheel button also open the LiteDash map. If you prefer your maps app,
  turn on "Open your maps app from the bar and steering wheel" in Settings → Apps → Navigation (if you had changed it
  before, it stays as you left it).

## [1.5.0] - 2026-11-17

**LiteDash 1.5: Offline navigation.** Everything from 1.4.168 to 1.4.184 in one release: no API keys, no accounts.

### New
- **Download your state or an area** and search, get your route and follow it without internet.
- **Tesla-style guide:** your car in 3D on the blue route, streets with lane lines, 3D buildings, the next turn and
  your music next to the map.
- **Compass** on the Map widget, the full-screen map and the guide.
- **Your country isn't there? Request it** from Settings → Apps → Navigation → Offline.
- Map background and pages on the home screen, a glass look across the app and the app bar in parts.

## [1.4.184] - 2026-11-17

### New
- **Request your country's map.** In Settings → Apps → Navigation → Offline, "Your country isn't here? Request it"
  opens a ready-made report: type your country and region and we add it so it works without internet.

### Fixed
- The Map widget compass did nothing on the first tap: it now points the way the map is turned and switches at once.
- On phones in landscape the map search keyboard closed as soon as it opened.

## [1.4.183] - 2026-11-17

### Changed
- In the guide, the music sits at the bottom of the map side only (like Tesla); your car's view reaches the bottom of
  the screen.

## [1.4.182] - 2026-11-17

### New
- **Turn-by-turn, Tesla style.** The route is a glowing blue band that runs under your whole car; streets are filled
  in, with sidewalks, edges and a yellow center line on two-way streets (a dashed white one on wide one-way streets),
  and buildings rise in 3D with their real height (where the map has it).
- **Music in the guide.** Across the bottom, like Tesla: see what's playing and skip songs without leaving.
- **Map compass.** A round button on the Map widget, the full-screen map and the guide: it points north and a tap
  switches between "always north" and "heading up". In Settings the orientation now has three options: Automatic (as
  before), Heading up and Always north.
- **The hidden bar peeks with a tap** (#27). With "Hide the bar" on, tap an empty spot on the home screen and it shows
  over your widgets for a few seconds, without moving them.

### Changed
- In the guide, "Route overview" and "End" are now round buttons on the right of the map, next to the compass.
- Alerts (tires, engine, "LiteDash isn't your home screen"…) float at the top over your widgets instead of pushing
  them down (#27); with the map or music full screen only the car alerts stay.
- The app search sits at the top, between the title and the ✕, so the list gains almost a row on short screens (#28).
- The route is drawn in blue on every map.

### Fixed
- On Android 6 the search keyboard no longer stays open over the guide.

## [1.4.181] - 2026-11-17

### Changed
- When arranging the app bar, the other icons move out of the way while you drag one (like the home widgets); you no
  longer have to drop it to see the result.

## [1.4.180] - 2026-11-17

### New
- **The app bar, your way.** When you arrange it (long-press it) two lines appear: whatever sits before the first goes
  left, between the two goes in the center and after the second goes right. Drag the icons to reorder them or move
  them to another part, and drag the lines too. On the side bar it is top, center and bottom.

### Changed
- **Colors are easier to pick.** In Settings → Home & look → Interface, everything about color lives under "Cards":
  the ready-made combinations first and, when you tap the palette (the last circle), the card color and the interface
  color open separately.

## [1.4.179] - 2026-11-17

### Changed
- **A more understated default background.** With no wallpaper, the glow behind the glass no longer uses amber: it
  is now neutral light (silver and steel), in dark and light themes. If you pick an interface color, the glow takes it.

## [1.4.178] - 2026-11-17

### New
- **The whole app wears the look you pick.** The card style is no longer just for the home screen: the bottom bar,
  full-screen music and map, Settings, the Workshop and every panel share the same glass and the same color.
- **Glass by default.** Cards show your wallpaper blurred behind them; with no image, a soft glow in your color. If
  you prefer the old look: Settings → Home & look → Interface → Cards → "Solid".
- **Vivid colors and ready-made combinations.** Blue, green, wine, orange, violet, sand… or any color you like. You
  pick the color and LiteDash fits it to the theme: deep at night and light by day, so everything stays readable.

### Changed
- Cards are solid or glass; "translucent" ones become glass.

### Fixed
- With glass, the speedometer and gauges no longer looked dimmed: their ring and ticks now read on any background.

## [1.4.177] - 2026-11-17

### Fixed
- **The Bluetooth OBD scanner stays connected.** It used to disconnect a while after its widgets were out of sight
  (opening Settings, full-screen music or map, or switching pages) and then reconnect from scratch; several ELM327
  adapters failed on that reconnect. It now connects once and stays connected until you disconnect it or turn the
  module off.
- If the head unit's Bluetooth is off, or slow to come up when you start the car, the Workshop says so clearly and
  connects by itself as soon as it turns on. "Turn on Bluetooth" opens Android's Bluetooth settings when the head
  unit doesn't turn it on by itself, and "Turn off Bluetooth" now asks to confirm (it sat next to the adapters).
- Each connection attempt is lighter (one round instead of two) and, with the adapter asleep, it retries at most
  once a minute instead of every five.
- Swiping the Music or Radio widget changes track or station even when the head unit shows no song info (same as
  its buttons).
- The map no longer jumps to the middle of the ocean when the GPS reports "0, 0" with no signal: it keeps your last
  position.

## [1.4.176] - 2026-11-17

### New
- **Turn-by-turn guidance, without internet:** with the route ready tap «Go» and the driving screen opens. On the left,
  your car from behind on the streets, with the route as a band as wide as the car (like Tesla); on the right, the map
  with the next turn («50 m · Turn left onto Av. Insurgentes», and «Then…»), arrival time, what's left and a progress
  bar. Upright screens show the car on top and the map below.
- If you leave the route it recalculates instantly on your screen; when you get there it says «You've arrived».
- «See route» shows the whole route and «End» takes you back where you were, without touching your home screen.

## [1.4.175] - 2026-11-17

### New
- **Your route, without internet:** on a place's card tap «Route» and LiteDash works it out on your screen with your
  state's streets (it follows one-way streets and banned turns). You see the route drawn on the map, how long it is,
  how long it takes (without traffic), when you arrive and which road you take. Turn-by-turn guidance comes in the next
  stage; meanwhile, «Open in your maps app».
- Route streets come with your state's map. If you already had it, your first route offers to download them (Colima
  is 1.7 MB and the State of Mexico, the largest, 22 MB).
- If the place is in another state or you haven't downloaded yours, it tells you and lets you open it in your maps app.

### Changed
- With a place's card open, the map puts the place in the part the card leaves free.

## [1.4.174] - 2026-11-16

### New
- **Search where to go on the map:** in the full-screen map (or with the magnifier on the Map widget) type a place,
  street, neighborhood or town and results appear instantly, **without internet**, from your state's map (nearest
  first, even without accents or with a typo). If it isn't there, «Search online» looks it up worldwide with a single
  query. Tap a result and the map goes there with a pin and its card: how far it is, open it in your maps app, save it
  as a favorite or set it as Home or Work. Your recents and favorites stay as shortcuts.
- **Long-press the map** to mark any point (a ranch, an entrance) and open it in your maps app.
- **Places from other apps:** a shared place (WhatsApp, the browser…) can be opened with LiteDash and shows on its map.
- Offline search downloads with your state's map (and for anyone who already had it, the first time they search).

### Changed
- **Offline, clearer:** choose «By state» (your whole state's map) or «By zone» (a circle around you); if your state
  isn't there yet, use the zone.

## [1.4.173] - 2026-11-16

### Changed
- **Search in «More languages»:** instead of the full list, type your language (in your own or in the app's language:
  «german» or «alemán» find «Deutsch») and download it. If it isn't there yet, it tells you where to help translate it.

## [1.4.172] - 2026-11-16

### Fixed
- **«More languages» now shows every language** after updating the app (it could keep the old list for up to a day).

### Changed
- **Search in «Other states»** of the offline map: type the name and it shows up (without typing, the ones in your
  country).

## [1.4.171] - 2026-11-16

### New
- **Your whole state's map, without internet:** Settings → Apps → Navigation → Offline now has «Your state's map»:
  LiteDash knows which one you're in and you download it at once (4 to 45 MB, depending on the state). All 32 Mexican
  states are ready; you can also download others, update them or delete them. Your zones stay as they are.

## [1.4.170] - 2026-11-16

### New
- **«Map background» layout** (Layouts → Map): a column of widgets on the right (at the bottom on portrait screens)
  and the live map behind, with you in the free space.

### Changed
- **Your car on the map background looks big**, seen from behind with its shadow, sized to your screen (it used to be
  tiny).
- Layouts decide the page background: «Map background» sets the map and the others remove it (no more map background
  and Map widget at the same time).
- On a page with the map background, «Add» no longer offers the Map widget; if you pick the map background on a page
  that has one, you're told and can remove it.

## [1.4.169] - 2026-11-16

### New
- **Pages on your home:** while arranging, «+» adds another page (up to 5) with its own widgets; swipe on an empty spot
  to change pages, and the dots at the bottom show where you are. With a single page, everything stays as before.
- **The map as background:** each page picks its background, your image or the live map. The map follows you behind
  your widgets, with you in the space they leave free, and if Waze or Maps is guiding you, its next turn shows there.
  You can appear as an arrow or as your car (then the map turns toward where you're going).
- **Cards your way:** in Home & look → Interface → Cards you pick their color and whether they're solid, translucent or
  glass (with your wallpaper blurred behind), and how visible they are.

## [1.4.168] - 2026-11-16

### Changed
- **Offline maps within the map server's rules:** each download is 10, 20 or 30 km (OpenFreeMap allows up to 3,000
  tiles or 50 MB per download). Far from the equator, if the area comes out bigger, you're told before downloading.
  Areas you already saved stay.

## [1.4.167] - 2026-11-16

### New
- **23 languages:** Spanish, English, French, Portuguese and Turkish are joined by German, Italian, Russian, Ukrainian,
  Polish, Czech, Dutch, Swedish, Romanian, Hungarian, Greek, Chinese, Japanese, Korean, Hindi, Thai, Indonesian and
  Vietnamese. They download when you pick them in Settings → Home & look → Interface → Language → More languages.
- **Review your language:** the list shows which ones a native speaker checked and which are machine translated. If you
  spot a mistake, report it at litedash.dev/en/translate.
- Each version's release notes show in English when the app isn't in Spanish.

### Fixed
- With "Use external app" off, the big map no longer shows the button that opens your maps app.
- Changing the language takes you back to Settings, where you were, instead of the home screen.
- Offline map zones show their size in miles when you use miles.
- In the photo and folder browser, "back" goes up a folder instead of closing everything.
- On portrait screens, the "Arrange your home" hint and the widget descriptions are no longer cut off.

# Changelog

## 2026-12-08: version 1.0.0-alpha — Hybrid Drones and the Advanced Arsenal

Thanks to u/x_lincoln_x on Reddit for finding that the game didn't look for
FTL where Heroic installs it.

### Changes

- **Crew names in Russian are in Cyrillic:** the game's own Russian names
  (it always used the English ones), the Chonkestrel mod's 169 names, and
  every preset (the countries', in their usual Russian spelling, the
  Chinese, Korean and Japanese ones in the Palladius, Kontsevich and
  Polivanov systems, and Star Wars', Star Trek's and Mass Effect's
  characters as their Russian localisations have them). The mod's names
  are in the German, French, Italian and Spanish lists too.
- **The Advanced Edition's weapons come in twins and triples too:** the
  Laser Chargers, the Ion Charger, the Chain Burst Laser, the Chain Vulcan,
  the Chain Ion, the flak guns, the Swarm Missiles, the Ion Stunner and
  the Stun Bomb (not the Repair Burst), each with its own image, its
  charge or chain lights widened with it, and one base under its copies.
  Each copy of a flak gun fires its own spread; the Chain Ion's extra
  damage goes with every copy's shot. Six ships start with one in their
  second weapons system: the Chonkruos and the Chonkswallow a twin Ion
  Stunner, the Chonkerenkov a twin Ion Charger, the Chonkolimax a twin
  Chain Burst Laser, the Chonkeseus a twin Stun Bomb (and 8 more
  missiles), Simo-CHONK a twin Laser Charger, and the Chonkrike a twin
  Advanced Flak; the Chonkruos's, the Chonkswallow's and the Chonkeseus's
  second weapons systems start a bar higher for it.
- **An Anti-Ship Battery's shot goes on through the hull,** up and away,
  growing as it comes towards the screen, as vanilla's does; and one the
  ship dodges (by its evasion, settled as it's fired) flies past the hull
  through open space, with "miss" where it passes, rather than through
  the ship. A cloak put up while it's on its way still has its
  chance to make it miss: it swerves past at the last moment.
- **Hybrid drones:** a twin or triple drone's copies can be different
  drones of one group (attack, defence, crew or boarding), such as two
  Combat Drones and a Beam Drone in one slot: 68 of them, each copy working
  as its own drone does. Found in stores and rewards from a quarter of the
  way through the game (more often in the hybrid sectors), and among the
  strong enemies' and the bosses' drones; the Engi A, the Engi C and the
  Mantis B start with one, and the Mainframe's Splicing Bays build them.
- **An indoors drone's icon is it standing still,** rather than at work
  (the repair drone and the Ion Intruder had their sparks on).
- **Delete a game from the statistics:** the statistics screen has a
  Delete button, which forgets the game picked in the list once it's
  confirmed; Reset is called Delete all now. The list's rows say how each
  game ended without its sector, which the details still show.
- **The Mainframe's boarders are left behind:** once one of its phases is
  beaten, its boarders on the player's ship no longer teleport away, and
  fight on to the end; the player's own still come home.
- **The Flak Artillery is sold too:** a store offering an artillery
  offers the Artillery Beam or the Flak Artillery, at random, with its
  name and description; the one bought is saved with the ship.
- **A hired mercenary takes half:** if it's still fighting when the enemy
  ships are dealt with, it takes half the fight's scrap, fuel, missiles
  and drone parts as its share (the items are all the player's), and the
  rewards window says so. A wingman bribed to turn takes nothing.
- **The Rebel fleet's pace differs by sector:** 1.75 times as fast in the
  Blockade Line (was 1.15), 1.25 times in the Rebel Stronghold and the
  hybrid sectors (1.5 where one of the pair is the Rebels), 1.15 times in
  a Rebel Controlled Sector, and three quarters as fast once a
  hunting boss (the Maw's, the Gullet's, the Belly's) is beaten and the
  fleet takes up the chase.
- **A lockdown's crystal grows through the walls:** where a locked-down
  room's wall is shared with another room, half its shards point out into
  that room, so the crystal's on both sides of the wall; walls out to
  space keep theirs pointing in. The shards are three quarters the size
  they were.
- **Doors all along the big ships' long rooms:** the player's big ships'
  long thin rooms (1x6, say, as the rows put through them make them) had
  one door, at the end; every wall two or more cells long between two
  rooms is a wide door now (2 or 3 cells each), but where a console is.
- **Two cloaking systems can't keep the ship cloaked nearly all the
  time:** after one's cloak ends, the other can cloak it only 8 seconds
  later (about 65% of the time cloaked at three bars, rather than 85%).
  The Stealth B achievement (Double Blind) counts a cloak within 3 seconds
  of that.
- **A twin or triple drone that loses a copy works on:** the other copies
  keep flying, the slot keeps its power, and the lost one goes out again
  by itself once its cooldown's over, for a drone part (with none, the
  slot works on with the ones it has). Only losing the last one turns the
  slot off, as a single drone's loss does. The enemies' wings too.
- **Quests are found, as in vanilla:** a quest's next beacon is any one
  that isn't behind the player, not the one nearest the exit; and a
  sector's own quest (the boss, nebula, hybrid and civilian sectors') isn't
  marked or offered at the start any more: it waits, unmarked, at one of
  the beacons ahead.
- **Every back button is bordered,** as the options' and the new game
  window's are: the achievements', the statistics' (and its Reset beside
  it), the display's and the language's.

### Fixes

- **Finding FTL from Heroic:** the game found Epic Games' FTL only where
  the Epic Games Launcher puts it on Windows. Now it also finds it (and
  GOG's) wherever the Heroic launcher (its Flatpak too) or Legendary
  installed it, and wherever the Epic Games Launcher's own list says. And
  if the copy it used was the only one it found, and there are more now
  (say Steam's has Multiverse installed over it, and Epic's is plain), it
  asks which to use, rather than keeping the first. Thanks, u/x_lincoln_x.
- **A crew member waiting to be cloned was drawn off in a corner** of the
  crew screen: their portrait's centred by its own size now, not their
  dying animation's.
- **The Rebel fleet's event showed over the Mainframe's:** at the beacon
  the Mainframe had moved on to after one of its phases, if the fleet had
  taken it; the Mainframe meets the player there alone now, with no
  Anti-Ship Battery (the fleet's, or the beacon's own event's).
- **The Chonkatidae's description said two Artillery Beams:** it starts
  with its Flak Artillery and an Artillery Beam, and says so now.
- **The Artillery Beam's name and description weren't translated** in the
  store and on the upgrade screen, in any language (vanilla's are English
  placeholder text): they're the Artillery Beam weapon's now.
- **An idle Engi was sent to fight before an idle human:** between crew
  just as free, the one a task suits better goes now (a good fighter to
  fight or board), not whoever's first in the crew list.
- **Saving and loading skipped a shot-down drone's cooldown:** the
  10-second wait before it can go out again is saved now, so a twin or
  triple drone's lost copy isn't sent out again the moment a game's loaded.
- **The autofire button ran into the weapons box's label** on a box with
  three slots (the Chonktite's), in Russian above all: it's АВТООГОНЬ in
  Russian now, and in any language, where it would still reach the label
  (a numbered one, with several weapons systems), its text is smaller.
- **The hangar's show / hide rooms button in other languages:** the
  Russian, French, Italian and German labels ran out of it; they're
  shorter now (in Russian, ОТСЕКИ and КОРПУС).
- **A second teleporter's buttons sent the first's crew:** each
  teleporter's send and return buttons now pick the room for that one, and
  the hotkeys go through the ready teleporters in turn (the Mantis ships).
- **Automated ships offered to turn for a bribe:** a drone ship has nobody
  aboard to take the money, so it never offers now (only a boss's ship
  whose crew were all killed was left out before).
- **The warning before buying the ship's last system** (or subsystem) was
  one long line, far wider than its box: the confirmation box's message
  is broken into lines to fit it now (a label's `wrap`).
- **Two Reverse Ion Fields made the ship immune to ions:** their chances
  added up (50% + 50%). Now each stops half of what the others let
  through: 50% for one, 75% for two, 87.5% for three, from weapons and
  pulsars alike.
- **The reactor's "power bars" label in other languages** ran over its
  number (Russian puts the number in the middle, "МОЩНОСТЬ: 80 ЕД.", and
  the others' words are longer): it's one line now, the number where the
  translation puts it, moved right or in a smaller font if need be.
- **Automated ships surrendered:** a drone ship, with nobody aboard to give
  up, never does now; when its leader surrenders for them all, it fights
  on.

## 2026-12-02: version 0.9.9-alpha — Turncoats, Wild Space and the Hangar

Thanks to AMPW-german on GitHub for the map's options, the drones room
mending drones and adding crew to a selection with shift; to u/dougmc on
Reddit for the bugs they found (Dr. Revic's name among them); and to the
player who asked to export the browser version's saves.

### Changes

- **Allies: turncoats and mercenaries:** ships can fight on your side, in
  the windows on the right, green, as allies. A hurt enemy wingman may
  offer to turn on its leader mid-fight, for scrap (an event, as a ship
  offering to surrender), or, more rarely and for twice as much, as the
  fight starts; the price goes up every sector. Each kind of ship has its
  own ways of getting it for less: a Mantis to haggle with pirates, or
  missiles or drone parts for them; a Slug for Slugs; an amnesty for the
  Rebels, or a forged recall; drone parts for the Engi; an honour
  challenge for the Mantis; your own race for the Zoltan, Crystals and
  Rockmen. Pirates and Slugs turn more readily, Rebels and Zoltan seldom,
  and nobody the Chorus holds ever does (and the same for surrendering:
  pirates, Slugs and Engi sooner, Rebels and Mantis later, the Chorus
  never). Or you can hire a mercenary for your next fight (the Mantis
  guild's sell-swords in civilian sectors, a less honest pirate in pirate
  sectors). The enemy fights them too, your shots on their way to a ship
  that's just turned miss it, and they give no rewards and leave once the
  fight's over. See doc/game/allies.md.
- **Wild Space (a prototype):** the new game window has a third choice,
  at the bottom, as Fallout: New Vegas' Wild Wasteland: Off, as
  before; Strange, with odd events that could happen (a distress call
  from your own ship, sent tomorrow; a vending machine adrift); and
  Unhinged, with those and anything-goes ones too (a nebula that wants a
  poem, a missile in love with the reactor, an asteroid named Gerald who
  wants to join the crew). Over 30 of each, in the vanilla sectors, in every
  language: ten or so for anywhere, and two of each level for each faction, about
  it (Engi logic, Mantis hunting, Pirate unions, Lanius eating the beacon),
  one or two a sector; and in act 2, eleven of the Chorus's (CONCORD's
  satisfaction survey on the end of the war, the hum's out-of-office
  message), and three short wild quests. Every one has a blue option and no sure things. Their rewards are a normal event's. It's always off to
  start with, and each game keeps its own, shown on its statistics.
- **The Silent Capital is CONCORD's hangar:** the last sector is a
  gigafactory you fight your way into. At its start, a sliver of the
  hangar at the edge of the screen; with every jump further in, more of
  it, holed by missiles and torpedoes and cracked from the fighting; at the
  Mainframe, all of it, whole. The Mainframe's now at the far end of the
  map, so the whole sector's to cross. After each of its first two phases,
  it moves on to a beacon next door, where the next one waits, a jump
  away.
- **Export and import the browser version's saved game:** the options
  have Export Save and Import Save (only in the browser, whose saves are
  kept in it): Export downloads the game you're playing, as it is (greyed
  out with none), and Import, in the main menu, takes one you've exported
  and goes back to the menu to continue it. Thanks to the player who asked.
- **The browser version's play button:** with ftl.dat remembered, the
  start page has just a big play button, as a video player's, rather than
  "Click to play" in a drop area: another ftl.dat can be dropped there once
  that one's forgotten.
- **The Blockade Line spy's codes count:** the patrol codes the Federation
  agent brings hold the frequencies of the Vigilance's Zoltan shields, and
  it starts its fight without them (they were only words before); and the
  sector's map comes with them however the agent's picked up.
- **Preparing for the Mainframe:** each of act 2's campaign sectors has
  a quest whose end can weaken one of the Mainframe's phases instead of
  paying: Ilo's hermitage in the Quiet shortens the Mind's Chorus pulses,
  the Anvil's prototype wreck has the Splicing Bays start the fight broken,
  and the Remnant's courier breaks the Firewall's first shields system.
- **The hybrid sectors' relays by race:** eight relays instead of one, each
  for a race the sector mixes (talk an Engi relay round, win a Mantis one's
  fighting pit), with their own blue options for CONCORD's codes. Once
  you have all four codes the Mainframe's defences can use, the relays are
  done with: the sectors stop marking them, and any you come across are
  silent.
- **Events remember:** what you did in one sector can open a choice in a
  later one. The Mantis guild hall knows the sell-swords who fought for
  you; the pirate who ran off with your scrap can be found again; the Engi
  you helped give you credit at their yard; a Slug's insurance can pay off;
  a wingman you paid to turn can help you past the Rebels' traitor hunt.
- **The older quests' ends** follow the new rules: blue options for big
  ships, and no plain choice that's sure to pay.
- **A quest in each hunting boss's sector:** three beacons in the Maw,
  the Gullet and the Belly, marked from the sector's start, each ending in
  a choice: weaken the sector's boss, or keep a prize (a twin or triple
  weapon or drone). The long ship's song starves the Devourer (it won't eat
  asteroids, and starts with a fifth of its hull gone); the storm's tuning
  fork breaks the Stormbreaker's relay as the fight starts (and the storm
  stops charging its ion weapons); the graveyard's rest leaves the
  Ossuary's slipway nothing to rebuild its drones from.
  Beat the boss first, and what's left of its quest goes: its beacons get
  ordinary events.
- **Blue options for big ships, in every one of the mod's events:** the
  110 events of the mod's own with a choice each have a blue option now
  (53 had none), most of them for what big ships have more of: several
  of a race ("2 Engi Crew"), a system past vanilla's three levels
  ("Medbay Lv. 4"), two or three of a system ("Two Sensors"), stacked
  Zoltan Shields, a big ship, the rare augments the stores sell (few of
  which vanilla's events ever ask for), and in act 2, twin and triple
  weapons and drones. An event's `req` can ask for them: `lvl` is how
  many of a race or augment, the best of a kind of system counts, and
  `xftlCount` is how many of it (see doc/game/events.md).
- **Late-game blue options later on:** the 13 events of the vanilla
  sectors whose blue options need what a ship only has later (a rare
  augment, a system past level 3, stacked Zoltan Shields) start from
  sector 6, rather than sector 1, where they'd have had none.
- **No sure things:** a plain choice whose good outcome could be seen
  coming (24 of them) has a bad one too now, about one time in three (a
  fight, damage, the fleet closer), or a cost; and turning some offers
  down costs something.
 `make strange` and `make unhinged` play Wild
  Space's events one after another in the game itself, at a beacon with
  no ship, with every blue option open and plenty of everything, to read
  and try them (`make events EVENTS=<list>` for any other event list).
- **The map's options:** two in the options window, off unless turned
  on, and kept with the profile: all the beacons' links, drawn faintly
  under the ones from where you are and the beacon under the mouse; and
  where the Rebel fleet's front will be after each jump after the next
  (as if none were from a nebula), as faint arcs.
- **Adding crew to the selection:** with shift held, a selection box adds
  the crew in it to those already selected, and a click on a crewmember's
  box in the crew list takes them out of it.
- **The drones room mends drones:** your repair and anti-personnel drones
  slowly mend (6.4 health a second, a medbay's first level's speed) in
  the drones room, while the drones system has power.
- **The browser version remembers ftl.dat:** its page keeps the ftl.dat
  chosen (unless "Remember it in this browser" is unticked), in the
  browser's IndexedDB, so next time a click plays. Another can still be
  dropped there, and "Forget it" forgets it.
- **The browser version's page shows its version** and build date in the
  bottom-right corner, as the game does, and asks for the game's script
  and the mod by the build, so a browser doesn't keep an old build's.
- **More in the credits:** Contributors, first, for those who've added to
  the game's code (u/kpashka and u/4MPW); the two players on Reddit who reported the
  most bugs, by far, have a section of their own, Chief Bug Hunters, and
  the other fourteen who reported bugs are under Bug Reports; a
  gap before "and everyone on r/ftlgame who played it"; and "Thanks for
  playing!" at the end.

### Fixes

- **Buttons' labels in other languages:** longer words ran out of the
  ship window's Accept and Undo buttons and the store's Close (Russian's
  "ПРИНЯТЬ", German's "ANNEHMEN"), so a label that doesn't fit is in a
  smaller font now; and the Undo button, too narrow for even that, has a
  shorter word in Russian, German, Spanish and Italian.
- **Saving could fail mid-fight** ("Unregistered object Ship"): an
  artillery beam still firing at a ship that had gone (jumped away, or an
  ally that left) tried to save its target. The beam's target isn't saved
  once its ship's gone.
- **Long augment names in other languages** ran into their box's border
  in the ship's equipment, and into the price in the store (Russian's
  "Восстанавливающий гель", and some in each language): they're in a
  smaller font if they need it, and the French Vigilance codes' name is
  shorter.
- **The store's buy and sell tabs in other languages:** longer words than
  "BUY" and "SELL" (Russian's, German's, Spanish's, Italian's) ran out of
  the tabs. They're in a smaller font then, both tabs alike, and centred.
- **"Revic's data" at the start of the last sector** read like a typo of
  "relic" (thanks, u/dougmc): it's Dr. Revic's, the scientist who built
  CONCORD, and the choice says so now.
- **The reactor's power bars in the upgrades tab** ran out below their
  button, over the weapons, on a ship with a second row of systems (the
  Chonkestrel's): they were placed for the whole tab's extra height, the
  systems' extra row included, rather than the button's own.
- **A store in a nebula or hazardous sector could crash the game:** those
  stores favour the rarer things, and picking them sorted by a random key
  drawn again at every comparison, which Java can refuse ("Comparison
  method violates its general contract!"), and which skewed the picks.
- **The volume sliders can be dragged**, not just clicked.
- **The hotkeys in the tooltips:** a weapon's, a system's power keys and a
  crewmember's key are named (vanilla's "Hotkey: 1", "Add Power: A"),
  rather than left out or shown as a placeholder; a hacked system's
  tooltip says so; and the drones' boxes have a tooltip, with their name,
  what they do and their hotkey.
- **The drone hotkeys work:** one for each drone slot, nine for a big
  ship's three drones systems, turning a drone on (with shift, off). They
  start unbound, as 5 to 7 are the weapons' here; bind them in the options.
- **A selection box over the crew list's names** selects those crew, as
  in vanilla.
- **The pause menu:** the ship's unlock quest box has a tooltip (what the
  quest is, and whether it's done), and the hangar button asks first, as
  restarting does.
- **Both of an event's item changes:** an event with two `item_modify`s
  (one scaled by the ship's size, one not) only gave the first: the silent
  trader in the Quiet took your missiles and gave no fuel.
- **A hull repair with the hull already whole:** an event's reward box
  was left empty (a pixel's line under the text), as the repair it showed
  was what the hull had room for, none. It says what was repaired now.
- **The mouse in the browser version on a screen that isn't 16:9:** with
  bars above and below the game (a 3:2 laptop's screen) or at its sides
  (an ultrawide), the mouse hit what was further from the middle than it
  pointed at, as the bars were counted as part of the game.

## 2026-11-28: version 0.9.1-alpha

Thanks to u/dougmc on Reddit for reporting many of the bugs fixed here.

### Changes

- **No unbuyable augments in stores:** a store doesn't offer an augment
  you have that doesn't stack (or a Zoltan Shield once you have six).
- **Buying the last system asks first:** a system that takes the ship's
  last free place for one (or the last for a subsystem) asks whether
  you're sure, as no other can be bought after it.
- **Credits:** the main menu's Credits roll up the screen over the stars,
  as FTL's do: thanks to the players on Reddit who reported bugs and gave
  feedback and support, and to the authors of FTL, XFTL and the open source
  libraries it's made with. Back (in the bottom-left corner) or escape
  stops them.
- **The browser version's corner:** it shows its version and build date
  in the bottom right, as the desktop version does (rather than "vdev"),
  and the frames a second in the bottom left.
- **The hunters' pace:** the Maw's, the Gullet's and the Belly's bosses
  jump with you a few times in a row, then stop for a jump (and mend): the
  Devourer a jump and a stop, as vanilla's flagship; the Stormbreaker two
  jumps and a stop (it never stopped, and so could never be caught up
  with, as it always jumps to where you were); the Ossuary three (it
  jumped every second turn).
- **Restart asks first:** the Escape menu's Restart asks whether you're
  sure, as all progress will be lost (vanilla's question), and back to
  the menu if not.
- **Who destroyed you:** the statistics screen says, under a game lost
  with the ship destroyed, which enemy ship did it, as "(Defeated by:
  The Stormbreaker)" (games recorded before this don't say).
- **The main menu's ship, calm:** the saved ship the main menu shows
  leaves out what a fight left aboard: the enemy's boarders and boarding
  drones (both kinds), the enemies you were mind controlling, and the
  fires (they're all still there when you continue).
- **Health in the crew's tooltips:** hovering over the crew and drones
  you can see, your own as well as the enemy's, shows their names and
  health: all of them under the mouse, as yours and an enemy share a cell
  in a fight.

### Fixes

- **Shots at a big boss's far rooms:** the final boss's last phase is
  980 pixels across, and shots at its rooms past 800 pixels (such as its
  rightmost shields) vanished before they got there, once its shields were
  down. A ship's space now reaches past its furthest room.
- **No empty systems section in stores:** once the ship had all the
  systems it has room for, half the stores still had a systems section,
  empty, in place of something to buy (often the weapons).
- **Aiming a beam doesn't select crew:** the click aiming a weapon also
  started a crew selection box, and could change the crew selected.
- **No keys stuck down in the browser version:** a key whose release the
  page missed (switching tabs, a browser shortcut) stayed held: Ctrl, say,
  turned autofire round for every weapon aimed.
- **Cloaking's evasion as it is:** its tooltip and description said +60
  evasion, but a bigger ship gets less (+30 for the Chonkestrel).
- **The browser version's debug console:** the backtick key opened
  nothing (and hid the corners' text), as the console's commands were
  found by reflection, which the browser version can't do. They're listed
  in a table now, written from their annotations by a test, which fails if
  it's out of date (XFTL_UPDATE_CONSOLE_TABLE=1 writes it again).
- **Quitting the browser version:** the page goes black straight away,
  rather than showing the game's last frame for a moment, its windows'
  text as boxes, as it shuts down.
- **Event options with a tall rewards box:** an option whose box is
  taller than a row (a crewmember to hire, with their portrait, say)
  pushes the options under it down, rather than being drawn over them.
- **The autofire 'A' clear of the 9:** a weapon on autofire's yellow
  crosshairs (weapons 5-9) have their 'A' in the bottom left corner, as
  the top left one, where it was, is where the 9 goes.
- **The ninth weapon's hotkey and number:** the Rock ships' ninth weapon
  has a hotkey, 9 by default (there were only eight), and its crosshairs
  show its number, 9, as the others' do.
- **Mind control frees your crew first:** mind controlling a room where
  one of your crew is under the enemy's mind control frees them, rather
  than (at random) taking over one of the boarders with them.
- **Mind-controlled boarders fight first:** a boarder you mind control
  turns on the others aboard before anything else, rather than going off
  to repair (or man) your systems: repairing the shields came first, and
  a hurt one went to the medbay.
- **No fire in the medbay's closed-off corner:** fire no longer starts in
  (or spreads into) the obstructed cell of a medbay or clonebay, where no
  one could get in to put it out.

## 2026-11-25: version 0.9-alpha

### Features

- **The game in a browser:** https://chonkestrel.gitlab.io/play/ plays it
  in the browser, with the Chonkestrel mod, sound and saves, from your own
  `ftl.dat` (read in the browser, never uploaded). It's compiled from the
  same code by TeaVM, with WebGL 2 and WebAudio in place of the desktop's
  OpenGL and OpenAL, and needs about 0.4 GB of memory. `make web` builds
  and serves it locally. See doc/tools/web.md.
- **The hangar shows the starting crew:** each ship's crew stand where
  they'll be when the game starts, typing away at their consoles (each a
  little out of step with the others), as they look in a fight, worked out as the game places them (see
  `hangar/StartingCrew.kt`).

### Changes

- **The hangar shows only the systems a ship starts with,** as vanilla's
  does: the ones it has rooms for, to buy later, are hidden (their room
  images and outlined icons), but in debug mode (`XFTL_DEBUG`, not its
  screenshots) and while a ship's being edited.
- **Every big ship's crew start at a console:** the boarders who stood on
  the teleporter pads (on the Mantis, Lanius and Crystal ships) now start
  at the doors, sensors, oxygen, drones or hacking, and DA-CHONK 24's and
  Simo-CHONK's at the doors and oxygen, rather than at a cloak, or a
  sensors system that isn't installed. Only the Chonkila Monster (two) and
  the Chonkeseus (one) have more Mantis than consoles, who wait on a
  teleporter. `tools/race_ships.py` checks it, as does a test.

### Fixes

- **No sound device, no crash:** a computer without one (or that OpenAL
  can't open) plays the game in silence, rather than crashing as it
  starts.
- **Boarders don't land on a medbay's or clonebay's blocked cell:** a
  boarder teleports to the cell they stood on at home if it's free, and
  the check for the room's blocked cell (where the medbay's machine is)
  never matched that kind of point, so they could land on it. It's
  checked properly now (`Room.isObstructed`), and anyone found on a
  blocked cell (from an older save, say) moves off it.

## 2026-11-24: version 0.8.1-alpha

### Features

- **The Life Support skill, and more systems to man:** someone at the
  mind control's or the oxygen's console speeds it up by their new Life
  Support skill (its own icon, a heart monitor), 10 to 25%: the mind
  control recharges sooner, the oxygen refills the air faster. The
  hacking's manned by the Drones skill, its pulse recharging as much
  sooner. Each mind control and hacking pulse trains the skill, as does
  time at the oxygen's console while it's refilling. A system on its
  cooldown stays manned. The crew's AI (the enemies' too) mans them, and
  the wide doors keep clear of their consoles. In Crew Skills, the Drones
  and Life Support skills have the bottom row. See doc/game/skills.md.
- **Sold data:** sharing your data with the archivist (a civilian
  sector's event) still gets you the sector's star chart, but half the
  time the archivist sells it on: bounty hunters wait at one of the
  sector's beacons (or the next sector's), unmarked, and hit first where
  the data says the ship's weak. A cloak, a hacking system or an Engi
  gets you away. Events can now place hidden quests like this
  (`<quest xftlHidden="true"/>`, see doc/tools/modding.md).
- **Bulwarks walk:** the enemies' twin and triple anti-personnel drones
  no longer stand still. A bulwark walks between the rooms it can stand
  in (big enough, without a system) through passages as wide as itself,
  two or three doors side by side: it goes after the nearest boarders it
  can get to and fights them in their room, and with none, walks slowly
  round the edges of its rooms, stopping at the corners. The doors open
  for it as for the crew; it never walks over anyone, holds the cells it
  stands on (both squares on its way between them), and is saved with
  where it's going. One bulwark to a room. For it, the walls between the
  big empty rooms (no system the ship starts with) of the long and wide
  ships, the hybrids and the bosses are wide doors: one door 2 or 3 cells
  long, opening, closing and broken down as one, drawn from vanilla's
  door stretched to its length (`tools/door_sizes.py`), a longer wall
  split into several (`tools/wide_passages.py`, run by `make art`: 893
  doors making 728 wide doors; `--scan` lists the walls). The player's
  chonky ships (all 28, the Chonkestrel too) and the ten bosses (the
  Mainframe's six too) get them between all their rooms at least 2x2,
  whatever their systems, but where a console faces the wall (and a
  console with no slot of its own keeps a wall free for it).
  `XFTL_SCREENSHOTS_SET=boss` now shows the Mainframe's ships too.
  `make bulwarks` fights a boss full of them. See doc/game/drone-sizes.md.
- **A language option:** the options window has a Language button, to
  play in English, French, German, Spanish, Italian or Russian (each
  shown in its own language). It's kept in the profile; a new profile
  starts in the computer's language, if it's one of these, or English. In
  the main menu, the menu's shown again in the new language straight
  away; in a game, it's used once the game goes back to the main menu or
  a new one's started. `XFTL_LANG=ru` plays in a language for one run.
  Vanilla's text comes from FTL's own translations, and everything XFTL
  and the Chonkestrel mod add is translated too: the menus and windows,
  and every event, ship, sector and achievement (about 2,500 texts in
  each language), using vanilla's terms. Anything left untranslated is
  shown in English. The mod's text is looked up by key, as vanilla's is
  (see doc/tools/translations.md, and tools/check_translations.py to
  check a translation).
- **A fourth difficulty, Insane:** the new game window's fourth button can
  now be picked. The enemies are a sector ahead, with a 40% chance of each
  optional system in the first sector, two more power for their general
  systems, and their optional systems a power each, as on Hard; rewards
  are two sectors behind, and doors break sooner (5, 8 and 12 hits). The
  map's hazards and the bigger enemies' boarders are two sectors ahead.
  The Rebel fleet starts each sector a jump closer and takes an extra
  step every fourth jump (in the last stand, a third beacon), and the
  enemies aim at the player's shields, then their weapons, then their
  piloting, rather than at random, skipping what's already destroyed.
  The score's doubled, and a win counts for Against All Odds (win on
  Hard). Otherwise it's as Hard. See doc/game/difficulty.md, which has
  the whole table of what each difficulty does.
- **Type C versions of the big ships:** every big ship whose race has a
  vanilla Type C now has one too, made from it the same way: the
  Chonkswallow (the Kestrel C, the Swallow, as big as the Chonkestrel),
  the Chonkagon (Engi, beam drones in three drones systems), the
  Chonkerenkov (Zoltan, three shields and two batteries), the Chonkatidae
  (Federation, two Artillery Beams), the Chonkolimax (Slug, two of every
  mind system), the Chonkeseus (Mantis, a teleporter pad for eight and one
  for four), the Chonktite (Rock, three weapons systems) and Simo-CHONK
  (Stealth, two cloaks and shield drones). The Lanius and the Crystals have
  no vanilla Type C, so they have none. In the hangar, a vanilla Type C's
  Chonky button goes to its big one, rather than the big Type A.
- **Vanilla's ships are back in the hangar:** the ship list has vanilla's
  ships below the big ones, in vanilla's order (each one's Type A, B and
  C, a little apart from the big ones, whose pictures are half as big
  again), scrolling with the mouse wheel, and the arrows go through both. **Normal** and **Chonky** buttons, in a TYPE section above the
  layout's A, B and C, switch between a vanilla ship and its big version,
  keeping the race and the layout (a Type C, which has no big version,
  goes to the big Type A). Random Ship keeps to the size picked. A
  vanilla ship fights one ship at a time, as in vanilla. Each big ship's
  blueprint names the vanilla ship it was made from
  (`<xftlVanillaShip>`, see doc/game/race-ships.md).
- **The drones system can be manned, with a new Drones skill:** while a
  drone's out, a crewmember at its console speeds its drones up by their
  Drones skill, 10% to 25%, as the Weapons skill does a weapons system's
  weapons: combat drones charge, defence drones reload and shield drones
  recharge faster, and a drone that's shot down can go out again sooner.
  Their shots train the skill. The enemies man theirs too. The skills
  panels have a seventh row for it, after the Weapons skill; crew from
  older saves start it at nothing.
- **The Artillery Beam can be manned:** a crewmember at its console speeds
  its charge up by half what their Weapons skill gives a weapons system
  (5% to 12.5%), and its shots train the skill.
- **The achievements' icons use vanilla's star,** as vanilla's ship
  achievements do: the ship alone for the Blockade, under the star for the
  win, with red rays behind it for the win on Hard, and one, two or three
  gold stars for the race's own three (the last on red rays too). The achievements window shows
  the icons and the ships from copies made at its sizes, as crisp as the
  originals, rather than scaled down by the game, which skipped pixels.
- **The achievement notice is see-through,** so it doesn't hide the fight.

### Changes

- **The hangar shows every weapon slot and drones system:** a row of
  weapon slots for each weapons system (3+3+3 on the Rock ships, rather
  than the first eight in rows of four), and a row of drone slots for
  each of the Engi ships' three drones systems.
- **A third weapons or drones system's power button goes with its box,**
  when the box is moved off to the right of the others (to keep clear of
  the enemy windows), rather than staying in the row with the first two's.
- **Statistics:** a game's systems are in the power bar's order, the
  subsystems on a row of their own, its weapons, drones and augments show
  their descriptions when hovered, as in the game (without the buying
  tip), and a game lost with the crew dead has no crew section. A Reset
  button, across from Back, forgets all the games, once you've said yes
  (the achievements stay).
- A deployed drone's box no longer has vanilla's drone icon over it,
  which covered the longer drone names
- **Room for 18 crew** on every chonky ship, as on the Chonkestrel (16
  on the Zoltan ships, whose three shields systems need the room on the
  screen next to the crew list). Full House, the Chonkestrel's and the
  Chonk-Tail's, now wants all 18 alive
- **Debug mode fills every ship up,** not just the Chonkestrel: a ship
  without a debug loadout of its own (the race ships, vanilla's) gets one
  made up as full as the Chonkestrel's, shown in the hangar too (triple
  weapons in every slot, drones, the Pre-Igniter and Zoltan shields, a
  full cargo hold), and a full crew in the game.
- **The main menu shows your ship:** the saved game's, if there's one,
  just as it was saved (its own crew, systems, damage and all, rather
  than a new one filled with random crew), or else one of the big ships
  at random, rather than always the Chonkestrel, in front of a random
  backdrop as before.
- **The Artillery Beam is rarer in the stores,** offered only 30% of the
  times it could be, and **goes to six bars,** each past vanilla's four
  taking less off its charge (17 seconds at five bars, 14 at six, rather
  than 20), for 150 and 300 scrap. At five bars each volley's at two of
  the enemy ships, and at six at three, if there are that many, one after
  another. The enemies' stay at four.
- **The subsystems sit against the right-hand edge of the screen:** the
  piloting, sensors, doors and backup battery power bars, with their box
  and its label, moved right from where vanilla had them, the battery's
  button now ending at the edge.

### Fixes

- **A crystal's lockdown waits for its boarding party:** the AI's
  crystals (the enemies', and the player's mind controlled) lock a fight's
  room down half a second after it starts, and while any of their side are
  still on their way in, up to three seconds, rather than straight away,
  shutting the rest of the party out.
- **Hazards start over on a return:** coming back to a beacon you left,
  its solar flares, pulsar pulses, asteroids and anti-ship battery carried
  on with their timers from where you left them, so a flare could hit as
  you arrived. They now start from the beginning, as on a first visit.
- **A quest ship's surrender is offered once a fight:** in the Engi
  quest, fighting two or three copies of the Rebel ship that knows where
  the Engi went, each offered to surrender with the coordinates, so the
  next stage, and with it the Engi cruiser's unlock, could be started two
  or three times. A surrender that starts a quest, unlocks a ship or adds
  to a counter (such as a CONCORD relay's codes) is now offered by the
  first of them only; the rest fight on. (Rewards for destroying such
  ships, or killing their crews, were already given once.)
- **A ship with a small room for a mannable system with doors all round
  loads,** such as a 1x1 hacking room, which the Artillery Beam can now
  be bought for: its console goes on any edge without a door, and if
  there's none, the system can't be manned there, rather than the game
  failing to load.
- **The dark ships' miniatures aren't black any more,** in the hangar's
  list and the achievements: the Stealth ships', the Chonknisos', the
  Chonkivan's and the Chonkoether's dark panels were drawn as outlines,
  so they came out as black shapes. Now only lines much darker than the
  rest of the hull are, and a dark hull's miniature is lightened a little.
  And they look like vanilla's: sharper (scaled down with a sharp filter
  and sharpened, as the big ships' hulls are shrunk five times or more,
  where vanilla's hand-drawn ones are about three), with vanilla's dark
  outline and its pink glow round them.

- **A bought Artillery Beam works:** it was installed with no power bars,
  so it showed red and broken, and opening the upgrades crashed the game.
  It's now bought at one bar, and one saved with none loads with one.
- **A third drones or weapons box isn't covered by the enemy windows:**
  on the Engi ships, with three drones systems, and the Rocks, with three
  weapons systems, the top one of their three stacked boxes was under the
  window of a long (or colossal) third enemy. The boxes are now only
  stacked as high as the enemy windows leave room for (two rows on a
  1080-high screen, three on a taller one), the first systems' in order
  from the top, and the rest (the third's) go to the right of them, where
  there's room before the subsystems.

## 2026-11-21: version 0.8-alpha

### Features

- **The Artillery Beam in the stores:** it can be bought for your ship's
  hacking or mind control room, in place of that system, firing from the
  room if the ship has no mount for it.
- **Achievements for every ship:** each of the twenty big ships has six,
  shown in the pause menu with their progress in this game (hover over
  them) and kept in your profile: beat the RSV Vigilance, win, win on
  Hard, and three for its race (the Type A and B each have their own),
  such as winning a fight against three ships at once with the
  Chonkestrel, having nine drones out with the Engi ships, killing a
  hundred enemy crew with Mantis boarders, firing four hundred missiles
  with the Rocks, or winning without an oxygen system with the Lanius.
  The Federation's two have three different ones each: the Chonksprey's
  for its Artillery Beams and for winning without hacking or mind
  control, and the Chonknisos' for winning with an all-human crew,
  accepting surrenders, and destroying a boss with its artillery. So do
  the Stealth ships: the Chonkasio's for dodging shots, winning fights
  without a scratch and going without shields, and the DA-CHONK 24's for
  firing while cloaked, cloaking again as a cloak ends, and destroying a
  boss while cloaked.
  A notice shows each one as it's unlocked. The pause menu's achievements
  title, and the new Achievements item in the main menu, open every ship's
  achievements, with the best progress in any game and the difficulty
  each was unlocked on.
- **The nebula sectors each have a quest:** two beacons long, marked as
  you arrive, ending in an augment found nowhere else. In the Radiation
  Fields, a research station's shielding prototype: radiation doesn't
  hurt anyone aboard. In the Mirage Expanse, the one real signal among the
  ghosts leads to a Phantom Projector: for the first 12 seconds of each
  fight, the enemies' shots miss far more. In the Dark Reach, a lost
  dreadnought's Deep-Field Sensors, which work in nebulas.
- **The hybrid sectors each have one of CONCORD's relays:** beat its guard
  (or hack it, or send an Engi to talk to it) to take its codes. Each code,
  up to four, weakens the Mainframe, in the order you meet its phases: its
  Chorus pulses less often, then its bays build more slowly, then its
  Firewall's super shield comes back more slowly, and with all four each
  layer starts with a fifth of its hull gone.
- **Statistics:** every game you finish gets a score (scrap collected,
  beacons explored, ships defeated, sectors reached and crew lost, times
  the difficulty, doubled for a win), shown at the end of the game. The
  best 20 are kept, and the Statistics screen (from the main menu, the
  pause menu, or the game over screen's Stats button, which used to crash) lists them, each
  with when it started, how long it took and how it ended, and the ship at
  the end: its crew (hover over them for their skills), systems, weapons,
  drones and augments, drawn as the game draws them.
- **Seven more ships to start with:** each race's Type A ship, made as
  big as the Chonkestrel and laid out for what that race is good at. The
  Engi's Chonktorus has three drones systems; the Zoltan's Chonkudicator
  three shields systems and two Zoltan shields; the Mantis' Chonkila
  Monster two teleporters with pads for four and two medbays; the Slugs'
  Man of Chonk two each of sensors, hacking and mind control; the Rocks'
  Chonkwark three weapons systems full of missiles and the most hull; the
  Lanius' Chonkruos no oxygen at all, but two backup batteries and two
  hacking systems; and the Crystals' Chonkravais two cloaking systems, to
  cloak again while one cools down. They're in the hangar beside the
  Chonkestrel, which is still the one picked to start with.
- **Type B versions of the big ships:** each of those, and the Chonkestrel
  too, has a Type B, made from the vanilla Type B ship with the same
  race's strengths: the Chonk-Tail (the Red-Tail, with eight Basic
  Lasers), the Chonkvortex (drones instead of crew), the Chonkoether
  (ions behind three shields), the Chonkilisk (boarding drones as well as
  two teleporters), the Chonkwalker (Healing Bursts, and two of every
  mind system), the Chonkivan (fire bombs in three weapons systems), the
  Chonkrike (flak, and still no oxygen) and the Chonkelian (Crystal
  boarders, cloaked).
- **The Federation's big ships:** the Chonksprey and the Chonknisos, the
  Osprey and the Nisos made as big as the Chonkestrel, each with two
  Artillery Beams, firing from two guns on the nose, and a Federation crew
  of humans with a few others.
- **The Stealth cruisers' big ships:** the Chonkasio and the DA-CHONK 24,
  the Nesasio and the DA-SR 12 made as big as the Chonkestrel, each with
  two cloaking systems, to cloak again while one cools down, and, as the
  vanilla Stealth ships, no shields to start with.
- **Hybrids are worth more:** two ships welded into one, a hybrid's wreck
  has half as much scrap again, and one time in five a twin or triple
  weapon.

### Changes

- **New Game goes on to the hangar:** after picking the difficulty and
  crew names, you pick the ship to start with there, and escape goes back
  to the menu. The hangar only shows the mod's own ships, not vanilla's,
  and no longer has its own difficulty buttons, as it's been picked. The
  arrows either side of List step through the ships, the Hide Rooms
  button shows just the hull, and the A, B and C buttons work for the
  mod's ships too (a ship's B is the same name with _2). It has vanilla's
  hangar background, stretched to fit the screen, with the ship in the
  middle of its landing pad, and the Edit Ship button only shows in debug
  mode (XFTL_DEBUG).

- **The Mainframe's phases are the other way round,** so each is harder
  than the one before: the Mind comes out to meet you first, then the
  Splicing Bays, and last the Firewall, the wall of shields around its
  heart. Destroying the Firewall wins the game.

- **The hazardous sectors change once their boss is beaten:** in the
  Maw, the Gullet and the Belly, half the hazardous beacons, at random,
  have one hazard fewer, as if the boss had made the sector what it was:
  three hazards at once become two, two become one, and a single hazard
  (a nebula too) becomes an ordinary beacon. And the Rebel fleet takes up
  the chase, from three jumps behind where the boss was beaten. In a game
  saved after beating one, this happens on the next jump.
- **The Devourer is less of a wall for act 1:** its first boarding party
  is 4 Lanius rather than 10, and it has 14 crew rather than 20. Every
  boss's first boarding party now has a cap by its tier (4, 6, 8 and 10).
- **The Ossuary hits harder,** as the last of the four: its ion weapon
  and one of its heavy lasers are now burst lasers, and its twin Artemis
  and twin bomb a triple Artemis and a heavy laser. All twelve of its
  weapons are triples, for about a third more hull damage than the
  Vigilance.

### Fixes

- **Rockmen stamp out fires,** hopping on the spot, rather than spraying
  an extinguisher.
- **An enemy's own Lanius don't suffocate their shipmates:** on a ship
  with a mixed crew (the Mainframe's phases, the hybrids'), they no longer
  drain the air, so a Crystal or a human beside them doesn't slowly die.
  An all-Lanius crew still does, as in vanilla, as do the player's Lanius
  and boarders.
- **An enemy's super shield shows on its panel without a shields
  system,** as the Mainframe's Mind has, rather than not at all.
- **An enemy ship with a clonebay isn't beaten until its crew are gone for
  good:** killing them all used to say "crew killed" at once, and then
  they came back out of the clonebay. Now they're only killed once none
  are dying or waiting to be cloned: break the clonebay (or cut its power)
  and those waiting die one by one.
- **The out-of-fuel distress beacon stays on** from one wait to the next
  (and through saving the game) until you turn it off; it used to go off
  every time the map was opened again.
- **Killing a Mainframe phase's crew no longer quietly ends it:** CONCORD
  takes the controls itself, with a message saying so, and the phase fights
  on, automated and repairing itself, until it's destroyed. Before, your
  boarders were taken home and the next phase came 20 seconds later, with
  nothing on screen to say so.
- **Fire hurts the enemies' bulwarks,** their big twin and triple
  anti-personnel drones, as it does the crew (single drones still don't
  burn).

- **An enemy's shots miss once you've made peace:** its shots still on
  their way (or bombs fired as the fight ended) miss, as the player's own
  already did at a beaten enemy.
- **A drone that's shot down turns its slot off,** a twin or triple one's
  too (its other copies with it), giving its power back, rather than
  leaving the slot on with the lost copy waiting for the player to turn it
  off and on. Turning it on again after the cooldown sends the lost one
  out.
- **Ionised doors can't be opened or closed:** with the doors system
  ionised down to no power, the doors are red, and stay as they were,
  rather than still answering to the player.

## 2026-11-08: version 0.7.1-alpha

Thanks to u/ActivityFew2621 on Reddit for reporting many of the bugs fixed
here.

### Features

- **Weapons and drones can be swapped in their bars mid-fight:** a weapon
  keeps its charge, stored shots and chain count, and a drone the copies
  it's launched (so moving one costs no drone parts); each stays powered
  if its new place has the power.
- **More long ships:** four hybrids that were too tall for their window
  get long versions (the Zoltan-Rock one, and the Crystal-Zoltan,
  Crystal-Mantis and Rebel-Zoltan bombers), and seventeen long ships
  get the hold their bulwarks stand in, as their noses are shortened too.

### Changes

- **The hybrids' halves fit together better:** where the front's and
  back's sides missed each other by a few pixels at the join, the
  narrower one is stretched out to meet the other, and their cloaks' lines
  join up across it.

### Fixes

- **Killing the last of a ship's crew ends the fight at once:** the shots
  still on their way miss, and the crew-killed event shows, rather than
  the ship being wrecked by them.
- **A weapon's last missile is fired,** rather than the weapon turning off
  for want of missiles as it launches.
- **The Lifeform Scanner and Slugs' telepathy sense living crew,** not
  drones.
- **An enemy ship jumping away streaks off upwards,** the way it points,
  not to the right.
- **The shields critical warning is under the scrap,** clear of the Zoltan
  shield's panel.
- **The fleet's danger zone covers the whole beacon map,** without gaps at
  the left and top.
- **A cloaked ship's crew and drones fade with it,** so its bulwarks no
  longer stand out.
- **Asteroids leave alone an enemy ship the player avoided** or made peace
  with.

## 2026-10-30: version 0.7-alpha

Thanks to u/ActivityFew2621 on Reddit for reporting many of the bugs fixed
here.

### Features

- **A new end to the campaign:** sector 16 is no longer the Last Stand.
  It's somewhere new, with its own events, and the map isn't to be
  trusted near the end of it (sensors at level 3, or a Slug aboard,
  help). What waits there, in place of the Rebel flagship, is for you to
  find out: bring everything you've got, and a crew of every race.
- **Six skill levels,** rather than vanilla's three: none, four green
  levels and fully learnt, each giving a bigger bonus than the last (up to
  half again vanilla's), and taking twice as long to learn in all. See
  doc/game/skills.md.
- **Twin and triple drones:** as the weapons have, every vanilla drone
  (except the hacking one) has a twin and a triple version, launched from
  one slot, for a drone part each copy, which share the work out: combat
  drones spread over the enemy ships (and move on to the next when one's
  beaten), defence and anti-combat drones spread round the orbit and never
  fire at the same thing, boarding drones board different ships and rooms,
  anti-personnel and repair drones go to different rooms, and overchargers
  look after a row each, charging in turn. Lost copies are sent again (only
  them) when the drone's turned off and on. They turn up as the combined
  weapons do: in stores, as rewards, with the enemies (the bosses' are all
  twins and triples), in the bosses' rewards and the Free Colonies'
  courier quest. Their icons are two or three of the drone's, and their
  names say "(x2)" or "(x3)". See doc/game/drone-sizes.md.
- **The bigger ships have an empty hold for their bulwarks:** every long
  and wide version (the vanilla ships', the hybrids' and the bosses') has
  an empty room with no system, 2x2 on a long ship and 3x3 on a wide one,
  put in after its new rooms, so the enemies' twin and triple
  anti-personnel drones have somewhere to stand. And most of the hybrids
  now have a place for a doors system (274 of 415, from 182), which the
  later ones always get.
- **Hovering over an enemy you can see** (their crew and drones aboard
  their ship, or their boarders aboard yours) shows its name and health.
- **Bulwarks:** the enemies' twin and triple anti-personnel drones are one
  big drone instead, two or three times the size, standing guard in their
  ship's biggest empty room (never one with a system) on a square of cells, with four or nine times the
  health, and the hybrids have some among their control drones.
- **The hazardous sectors' bosses hunt the player:** in the Maw, the
  Gullet and the Belly, there's no Rebel fleet any more. The Devourer, the
  Stormbreaker and the Ossuary set out from the exit instead, and jump a
  beacon at a time towards the player (the Stormbreaker every jump, the
  others every second one), shown on the map as the flagship is. Caught,
  the player fights it; got away from, it follows, as it was left, and
  mends while it waits. It brings its own hazards to the beacon it's at.
  The exit is an ordinary one, so the player can leave without the fight
  (and its rewards); once it's beaten, the sector's safe.
- **The Blockade Line has three exits,** at the end of the sector, all
  held by the Vigilance: the same ship, at whichever of them the player
  comes to. They're labelled EXIT on the map, with the boss in their
  tooltips.
- **The act 2 civilian sectors have more to them:** the Free Colonies, the
  Anvil Yards and the Quiet each have four or five new events of their own
  (a pirate radio station, a clinic for spliced crews, a foundry, the
  Chonkestrel's designer, a silent trader, pilgrims to escort and more),
  and one quest each, with no vanilla ones: the courier, the lost
  prototype's flight recorder, and the hermit Brother Ilo. They're each
  unique, so the Free Colonies no longer turn up more than once, and their
  stores sell double weapons 35% of the time and triple ones 12%. The
  quests' rewards are few but good: the courier's two double or triple
  weapons, the prototype's two augments (one a Zoltan Shield), and the
  hermit, a fully trained crewmember with plenty of scrap, missiles and
  drone parts. Their ships fight alone (`xftlAlone`), so the rewards come
  once.
- **Beating the Vigilance breaks the blockade:** the Rebel fleet surges up
  behind the player and takes the Blockade Line's other two exits, so the
  only way left is on, out of the sector.
- **Anti-Ship Batteries:** a planet's (or the rebel fleet's) battery, from
  vanilla's `<environment type="PDS"/>` events, now fires at the ships it's
  told to, the player's, the enemy's or both, with "ASB TARGET LOCKED!"
  before each shot at the player, and a line on the map once scanned. Its
  timings and damage are estimates, as vanilla's aren't in its data. The
  beacons the Rebel fleet has overtaken have the fleet's battery, firing
  at the player, as vanilla's fleet events say (they didn't, as the fleet's
  event wasn't the beacon's own).
- **An Anti-Ship Battery shows vanilla's icon** at the top between the
  ships (red when it fires at the player, green when it's on their side),
  with vanilla's description under the mouse, its "ASB TARGET LOCKED!"
  just under it, and the hazards' other warnings below that.
- **Weapons stun the crew:** the Stun Bomb and the Ion Stun Blast stun
  everyone in the room they hit, and weapons with a stun chance (the heavy
  laser, missiles, ions) do for a few seconds when it comes up.
- **Wingmen escape and surrender too:** a badly hurt wingman starts its FTL
  drive and goes, leaving the rest fighting, and surrenders (later than the
  ship it flies with, at half its hull), its surrender only for itself.
  The main ship's surrender is sometimes for them all: its captain speaks
  for the whole group, and they all stand down if the player accepts.
- **Crystals' lockdown:** a Crystal crew member can lock down the room it's
  in, sealing its doors in crystal (vanilla's crystal shards, growing all
  round its walls and over its doors) for 15 seconds, so no one gets in or
  out (the doors stay shut and let no air through, and crew sent through
  them, its own or boarders, stand and shoot at the crystal in vain),
  then recharges for 50. The player's use it with the button under their
  skills, or the "Secret Alien Ability" hotkey (P) for the selected
  Crystals; the enemies' use it as soon as there's a fight in their room.
- **The Lockdown Bomb (and its twin and triple versions) locks down** the
  room it hits, as a Crystal does.
- **The drones system comes with a free drone** in a store, as in vanilla:
  one of the common ones (such as Combat I or Defense I), at random, which
  its description names.

### Changes

- **Crew for hire are better trained further into the game:** every skill
  a level or so more, up to about level 3 by the end, on top of what the
  more dangerous sectors' stores give them.
- **A wider skills panel,** with room for the six levels: every skill's bar
  is split into level cells all the same width (in the crew window too).
- **The Shield Overcharger stops dead for the last second of charging**
  each point of the shields, then flies on round.
- **Boarding drones shoot at the systems they break,** with their little
  laser and its sound, as vanilla's do, rather than punching them (and a
  bulwark's shots come from the middle of it).
- **Boarding drones and Ion Intruders don't fly at Zoltan shields:** they
  go for the ships without a super shield up (a twin's or triple's copies
  share those out), and while every ship has one, the slot won't turn on,
  and no drone parts are spent, until a shield's down.
- **The later enemies always have locked doors:** from a third of the way
  through the game, a ship that has room for a doors system always has
  one, at level 2 (level 3 from two thirds of the way), which the player's
  boarders, boarding drones and Ion Intruders have to break down, shooting
  at each door, rather than walking through.
- **The bulwarks have their own images,** the anti-personnel drone's scaled
  up two and three times by a pixel-art scaler (Scale2x and Scale3x), with
  sharp edges and smooth diagonals rather than blocky pixels.
- **More Zoltan Shields to stack:** a store's augments sell one now and
  then, more often later on (2% at the start, 25% by the end); a boss gives
  one a third of the time; the Anvil Yards' quest gives one; and taking two ships
  with Zoltan Shields by boarding in one fight gives one of theirs.
- **The act 2 civilian sectors offer their quests as the player arrives,**
  so they're never missed, and no other quest can be put over a beacon
  that gives one.
- **The act 2 civilian sectors' quests send the player onwards:** the
  courier's station, the lost prototype and the hermit are a few jumps
  ahead, near the sector's exit, never behind the player or next door, or
  else in the next sector.
- **The Anti-Ship Battery's shots go through shields, a Zoltan super shield
  too,** and always breach the hull where they hit, but come far less
  often: a minute or so apart (the first after half a minute).
- **An ionised system's icon in its room flashes ion blue,** as in vanilla.
- **The Ion Intruder looks like itself,** with vanilla's own animations
  rather than the boarding drone's, and walks slower. It ionises each
  system once, hard: it charges for four seconds, wings down, raises them
  slowly once, and discharges three points of ion (fifteen seconds) with
  an ion flash, stunning the crew in the room, then lowers its wings as
  slowly and goes on to a system that isn't ionised (or waits, if they all
  are), rather than zapping the same one over and over.
- **Enemies send boarding drones and Ion Intruders:** an enemy ship with
  the drone power for one has one 10% of the time at the start of the game,
  rising to 30% by the end (an Ion Intruder half the time, with Advanced
  Edition), rather than almost never.
- **The last stand's fleet takes two beacons a jump,** as in vanilla.
- **The flagship fights on automated** once its crew are dead, as in
  vanilla, rather than giving up.
- **An exit beacon inside a nebula cloud is a nebula,** with vanilla's
  nebula exit text.
- **The Reverse Ion Field protects the super shield** from ion damage too.
- **A hacking pulse breaks mind control,** and the Zoltan Shield Bypass
  lets mind control be picked against a ship with a super shield.
- **The Engi and other weak fighters are the last picked to fight or
  board,** and an enemy's limit on boarding parties isn't reset by a reload.
- **Enemy ships are seen jumping away:** an escaping ship streaks off
  ahead in a white flash, with the FTL drive's sound, rather than vanishing.
- **Waiting out of fuel in a hazard gets the ship away from it,** as in
  vanilla: a sun, pulsar, asteroid field or ion storm is left behind, with
  vanilla's escape event (a storm leaves a plain nebula). Overtaken by the
  fleet while waiting, its ships show in the background.
- **More of vanilla's little touches:** fire extinguishers spray, with their
  sound; drones' lights glow while they're on; the backup battery's power
  bars have the white padlock while it's on; an active system's icon
  (the cloak, hacking, mind control, the battery) flashes blue, and an
  ionised one is blue in the enemy's window; a crew box flashes white with
  the skill's icon when a skill levels up (with vanilla's sound), yellow
  while they're stunned, and red when they're badly hurt; the cursor
  over a door is vanilla's door cursor; an event's hull damage makes the
  sound of a hit; and looped sounds (fires, fist fights) fade away rather
  than cutting off.
- **Boarders go home after a surrender,** as in vanilla: once the player
  accepts a ship's surrender (or its leader's, for them all), the player's
  crew on it teleport back, and its boarders on the player's ship go back to it.
- **The clonebay shields its crew from radiation,** as the medbay does:
  crew standing in it don't lose health in a radiation nebula.
- **Boarders sabotaging a system punch it,** as in vanilla, with the
  sound of a fist fight, rather than standing still: the Lanius and Rockmen, who only punch up and down,
  punch up or down whichever way they face.
- **The Crystals' LOCKDOWN button** is half as tall, white with rounded
  corners.
- **Double and triple beams are always their full length,** as long again
  as the beam (or as far as the next enemy window) for each extra copy,
  however many enemy ships there are and whether they're cloaked, to be
  worth what they cost.
- **Waiting out of fuel counts as a jump to the same beacon:** the weapons
  lose their charge (rather than staying charged for the next fight), the
  drones outside are left behind (or recovered by the Drone Recovery Arm),
  and the shields are refilled.
- **The Drone Recovery Arm gets back combat and boarding drones** left
  behind when the enemy's beaten, as well as those orbitting the ship.
- **The shields keep whole layers:** when an ion or damage takes a bar, the
  other bar of that layer goes back to the reactor, rather than sitting in
  the shields doing nothing, and comes back with it.
- **Enemy ships have the reactor for all their systems,** their optional
  systems (a medbay, a teleporter and so on) too.
- **Short of power (in an ion storm, say), the enemy powers its weapons**
  right after its shields, taking power from its other systems if it has
  to.
- **Dark nebulas cut off the hacking system** as well as the drones, as its
  probe is a drone.
- **Defence drones' guns turn** (a turn a second), and only fire once
  they're pointing at their target.
- **The Shield Overcharger only glows while it's charging** a point, not
  while the shield's full.
- **The crew repair the medbay sooner,** and sooner still while hurt crew
  are waiting for it, as in vanilla.
- **A crew member's skills panel stays open** while the mouse is over its
  skills, rather than closing as soon as it leaves the crew box, and each
  skill has its tooltip, as in vanilla: what it gives them at their level,
  and how far they are from the next.
- **A hacking probe waiting for a cloak to drop shows where it's going,**
  with a red hacking icon on its room, as the teleporter and mind control
  do.
- **A mind control waiting on a cloaked ship can be cancelled,** by
  clicking its button again, as with the teleporter.
- **The augments' names are centred in their boxes** on the equipment
  screen, a pixel higher than they were.
- **Mind control only reaches the crew a ship can see,** for the player and
  enemies alike: through its sensors (an enemy needs them at level 2 to
  see the player's ship, as the player does), or the rooms its own boarders
  are in, or anywhere with the Lifeform Scanner or a Slug of its own crew.
  Enemies could control anyone, and the player's Slugs didn't help.
- **Slugs sense everyone,** as in vanilla: with a Slug among the player's
  crew, the crew in every room of both ships can be seen, as with the
  Lifeform Scanner (as well as the rooms next to the Slug, as before).
- **The teleporter's and mind control's symbols on a cloaked ship's room**
  are red with a thin black outline, rather than blue and purple, which
  looked like an ionised and a hacked system.
- **The Distraction Buoys say they've been deployed** at the end of a new
  sector's start event, as in vanilla.
- **Nebulas come in clouds:** a sector's nebula beacons are gathered into
  one or a few clouds of neighbouring beacons, as in vanilla, rather than
  scattered across the map.
- **Every engine's power counts for evasion:** a ship with two engines
  dodges by their power added up (over its size), rather than by the
  weaker one, so one off or broken only loses its share; and each manned
  engine gives its share of the manning bonus.
- **Sounds:** the doors open and close with vanilla's sound, for the player
  and the crew walking through them; and the engines' sound is for them
  all, as the first starts and the last stops.
- **A shot passing through the shields makes them flash,** as does one
  they stop, so a missile getting through can be seen.
- **A badly hurt crewmember's box blinks red** in the crew list, below a
  quarter of their health.
- **The Mantis slash rather than shoot** across the room, as in vanilla:
  no little lasers from them.
- **The repair drone keeps out of rooms with boarders in them,** where its
  repairs would only be undone, and goes to fix the other systems instead.
- **The ship behind the main menu is fully crewed:** every system that can
  be manned is in, with someone at each station, and a boarding party of
  four waits in the teleporter, with nobody standing about. Its one Lanius
  has the cloaking room (put in too) to themselves, draining the air from
  that room only.
- **Crew already at a station keep it:** the crew AI gives a station to
  whoever's standing at it, rather than sending someone else over to find
  it taken.
- **Scouting the sector in a mirage nebula** (such as hiring a mercenary to)
  has an even chance of getting through the mirages: the other beacons stop
  lying while you're in one, though those in a mirage still do. Before, it
  didn't help at all.

### Fixes

- **A twin or triple drone in an event's rewards stays inside the box:**
  its wider icon stuck out past the box's left edge.
- **A Zoltan shield's super-shield is up as soon as it's bought** (or
  got from an event), rather than after the next jump.
- **The free drone with the drones system fits in the store's info box:**
  a long name that wraps onto a second line makes the box taller, and
  moves the system's levels down below it, rather than running into them.
- **The free drone with the drones system is one the ship hasn't got,**
  where there's one left, so a ship with several drones systems doesn't
  get the same Anti-Personnel Drone with each.
- **A Crystal's skills panel has no line above its LOCKDOWN button.**
- **The skills panel stays open on the way to it:** moving the mouse
  slowly from a crew box across to the skills (or a Crystal's LOCKDOWN
  button) no longer closes it in the gap between them.
- **A twin beam against three ships hits the one it's swept through:** its
  copy went to the leftmost of the other ships, even when the beam went
  through the middle one.
- **Each enemy ship takes home its own hurt boarders:** with several ships
  boarding, they all went for the same boarder, which only one of them
  could take home.
- **The door cursor's animation is drawn right:** its frames came out
  skewed, in pixel triangles.
- **A Crystal's LOCKDOWN button is as wide as the wider skills panel.**
- **A Crystal's lockdown is ready again after a jump,** however long it
  had left to recharge.
- **Twin and triple Ion Intruders are Ion Intruders,** with their look and
  their discharge, rather than ordinary boarding drones; their icon in the
  stores and the equipment is the Ion Intruder's own.
- **A game saved in a fight with a ship whose layout's changed since
  loads:** the doors and rooms that aren't there any more are left out
  (the new ones start as they would), and anyone saved manning a system
  that's gone from their room stands there instead. It crashed after the
  generated ships got their holds.
- **No one stands on a bulwark's cells:** boarders sent into its room
  (or already there when it's launched) go to the room's other cells, or
  the next rooms if there are none, and its health bar is over its middle.
- **Fixed a crash buying a drone with no room for it:** the store only
  checked for a free weapon slot, so with one free, but the drone slots and
  the cargo full, it sold the drone and then crashed.
- **A door's highlight follows its halves** as it opens and closes, rather
  than showing through the gap between them.
- **Drones go where they're put:** with several drones systems, their boxes
  in the drones bar are in the same order as in the ship window (the first
  at the top), so a drone put in the first one's slot is there in the fight.
- **The beacons the fleet has taken stay taken through a save:** they were
  free again after loading until the fleet reached them again, and the
  last stand's (and the Blockade Line's other exits) never were.
- **The Ion Intruder drone ionises systems:** it goes from system to
  system, ionising each, and leaves the crew alone, rather than acting as
  an ordinary boarding drone.
- **The fleet's advance is drawn under the beacons' labels** on the map,
  as in vanilla, so they stay readable.
- **Stores are in plain nebulas:** a store's beacon in a radiation, mirage,
  dark or ion storm nebula is an ordinary nebula instead, so its crew
  aren't hurt and the store window opens.
- **The clonebay brings back boarders left on an enemy ship** that's
  destroyed or gets away: they die with it, rather than vanishing.
- **Buying a clonebay in place of the medbay keeps its upgrades** (and the
  other way round).
- **A hacking pulse on the engines or the piloting takes all the ship's
  evasion,** on ships with several engines systems too.
- **The Devourer can't come back to life** by eating an asteroid as it
  breaks up.
- **Aiming a beam highlights the rooms it'll hit** with whichever weapons
  system it's in.
- **Missiles go through any amount of shields,** as on a ship with two
  shields systems (their piercing of 5 used to only beat five layers).
- **Anti-drone drones go after every enemy drone,** switching to one they
  can shoot when theirs is out of reach or pausing, rather than waiting on
  it and leaving the rest alone.
- **Defence drones defend all of a big ship,** its front too: vanilla's
  area they defend is widened to take in a bigger ship's shields.
- **The system repair drone puts out fires and patches hull breaches** in
  any room, going to them as it goes to damaged systems: before, it only
  dealt with those it came across in a room with a damaged system.
- **A system gets its power back once it's repaired,** or the ion wears
  off, as far as the reactor allows: even one the player never set the
  power of (such as at its starting level), and the rest comes back with
  the next repair if the reactor was short. The weapons and drones systems
  turn back on the weapons and drones they had on, which they didn't at all.
- **Defence drones launched together spread out** round the shields,
  each starting at its own point, rather than all on the same pixel.
- **No "Ready" under the jump button while the jump's unavailable,** such as
  with the piloting or engines down to a pulsar.
- **The long-range scanners only reach the beacons next to the ship,** not
  every beacon it's ever been next to.
- **The shields critical warning** only comes on when none of the shields
  systems can raise a layer (one of two broken isn't critical), with
  vanilla's warning sound.
- **Enemies aim their Healing Burst at their own side:** their hurt crew, or
  their boarders on the player's ship, and hold it otherwise, rather than
  firing it at the player's crew (and a repair bomb at their own damaged
  systems).
- **Fixed beacons out of reach on the sector map,** such as a store whose
  neighbours were all just too far away to be linked to: a beacon the
  player can't get to from the start is linked to the nearest one they can.
- **Fixed upgrading at a hazard in a nebula,** such as asteroids in a mirage
  nebula: the ship window couldn't be opened at a hazard, unless the beacon
  was in a harmless nebula as well.

## 2026-10-25: version 0.6-alpha

Thanks to u/ActivityFew2621 on Reddit for reporting many of the bugs fixed
here.

### Features

- **Four bosses, size 3:** the Devourer (a Lanius hive-ship at the Maw's
  exit), the RSV Vigilance (the Blockade Line's command dreadnought), the
  Stormbreaker (CONCORD's Mantis hunter flagship at the Gullet's exit) and
  the Ossuary (CONCORD's Engi salvage ark at the Belly's exit). Each is
  twice as wide and as tall as a long ship, fights the player alone, and
  holds its sector's exit: the player can't leave the sector until it's
  beaten, and each jump away it mends a tenth of its hull and its systems.
  They have 8 to 12 twin and triple weapons (more triples the stronger
  they are), 20 to 40 crew in big rooms, one to four Zoltan shields, and
  their own mechanics: the Devourer eats asteroids and has no air, the
  Vigilance's crew act as one until a third of them die, the
  Stormbreaker's swarm boards from two teleporters and its relay links
  them, and the Ossuary's slipway rebuilds its drones. Their boarders are
  waiting in their teleporters, and go as the fight starts. See
  doc/game/bosses.md.
- **Boss rewards:** 150 to 400 scrap, fuel, missiles and drone parts, the
  boss's own twin or triple weapon and more of them, rare drones and
  augments, and an augment found nowhere else: the Devourer Hive-Core
  (asteroids repair the ship), the Vigilance Command Codes (automated
  Rebel ships charge slower in act 2), the Chorus Relay Shard (no mind
  control for the first 10 seconds of a fight) and the Ossuary Schematics
  (a destroyed ship's drones are salvaged as drone parts).
- **The medbay, clonebay, oxygen and teleporter up to six bars** too, each
  bar past vanilla's costing 150, 300, then 600 scrap and adding less: the
  medbay healing 3.75, 4.25, then 4.5 times as fast; the clonebay cloning
  in 6, 5, then 4.5 seconds and healing 30, 34, then 37 a jump; the oxygen
  refilling 7.5, 8.5, then 9 times; and the teleporter recharging in 8, 7,
  then 6 seconds. The enemies' go as far, further in.
- **Hacking and mind control up to six bars, and the backup battery up to
  four,** as the cloaking: past vanilla's, each bar costs far more (150,
  300, then 600 scrap) and adds less (hacking 12, 14, then 15 seconds; mind
  control 32, 35, then 37 seconds; the battery 6, then 7 power). The
  enemies' go as far, further in.
- **The race augments are sold:** those vanilla only gives in events
  (Rock Plating, Mantis Pheromones, Titanium System Casing and so on) can
  turn up in any store, rarely, and much more often in their race's
  sectors (Rock Plating in the Rock ones, say).
- **Over capacity:** the items and augments the ship gets with no room
  for them wait in vanilla's over capacity boxes, together in a frame by
  the equipment window, which opens for them. Drag one onto something the
  player doesn't want to swap them, or drop something onto a box to leave
  it behind; what's left in them is left behind when jumping.

### Changes

- **The Maw, the Gullet and the Belly:** the hazardous sectors are renamed
  (from the Maelstrom, the Tempest Arm and the Rift), as the parts of a
  beast that eats ships, and they're on every map. The Rebel fleet advances
  faster in a boss's sector: 1.1 times as fast in the Maw, up to 1.35 in
  the Belly. A boss's beacon is a nebula with one to three more hazards
  (the Vigilance's is an ordinary one), and the BOSS label shows it on the
  map.
- **Every ship boards:** every enemy ship with a teleporter sends boarders
  from the first sector, rather than hardly any early on.
- **The Zoltan Shield Bypass lets an enemy board** through the player's
  Zoltan shield, as it lets it mind control through it.
- **A calm start to every sector:** its start beacon has no hazards, at
  most a plain nebula, and only describes the sector, with its own start
  event: the vanilla sectors that shared one have their own, each hybrid
  sector has one about its two races under the hum, and the Radiation
  Fields, the Mirage Expanse and the Dark Reach start at their edge.
- **Fuel for a big ship:** stores, refuelling stations and fuel sellers
  have twice as much fuel for the Chonkestrel (at the same price a unit),
  which takes two a jump. The jump to the next sector takes fuel too, as
  in vanilla, and in the Maw, the Gullet and the Belly every
  jump takes a unit more, as their start beacons warn.
- **A gentler first few sectors:** a beacon has one hazard at most in the
  first sector and two in the second (a sector later on easy), and an
  event's boarders are two at most there, rather than an ion storm with
  asteroids, a pulsar and four boarders at the third beacon of the game.
- **The Chonkestrel's Burst Lasers come first** in each weapons system,
  ahead of the Artemis.
- **The oxygen and doors systems aren't sold any more** (the oxygen for 0
  scrap), as piloting isn't: the Chonkestrel has them from the start.
- **The medbay shows its healing,** as vanilla does: green crosses rising
  over the crew it's healing (red ones in a hacked medbay), with its sound.
- **Boarders on another ship show where they're going,** with the same
  green marker as on the player's ship.
- **"Crew killed" over an enemy window** once its crew are all dead, while
  the player's boarders are still aboard, and its rooms stay visible to
  the sensors until they're taken home (in a fight with several ships,
  they went dark as soon as the crew died).
- **Are you sure?** As in vanilla, before jumping away with crew still
  aboard another ship, and before buying a clonebay that replaces the
  medbay (or the other way round).
- **The event window grows to fit a lot of rewards,** such as a fight's
  with several ships, staying in the middle of the screen.
- **Hacking a teleporter brings its ship's boarders home,** as in vanilla.
- **Mind control waits for a cloaked ship to uncloak,** as the teleporter
  does, rather than reaching through the cloak, and the rooms both are
  waiting for show the teleporter's and mind control's symbols (blue and
  purple, without the round frame).
- **The crew list keeps the order the crew joined in:** a new crewmember
  (such as a quest one) goes at the end, and boarders keep their place
  when they leave the ship and come back, rather than moving to the end.
- **Engi Med-bot Dispersal shows its healing** on the crew it heals
  outside the medbay (while the medbay's powered, as it needs).
- **Crew shoot little lasers** at enemies across the room, with vanilla's
  small arms sounds.
- **The teleporter's and the cloak's cooldowns end** once the player's out
  of danger, and when jumping.
- **Doors flash red when boarders hit them,** so it's clear which one
  they're breaking down.
- **Anti-personnel and repair drones go back to the drones room** when
  there's nothing for them to do, rather than standing wherever the last
  job was.
- **The anti-personnel drone walks as slowly as a Rockman,** rather than
  as fast as a human.
- **Sounds for crew fighting:** vanilla's brawling loop while there's a
  fist fight (one sound, louder the more fights, as in vanilla), the small
  arms sound for each shot, and for boarders breaking down a door.
- **The odd double or triple weapon in civilian and hostile stores:** a
  double one 3% to 15% of the time in a civilian store (none before) and a
  triple one 1%, and a triple one 2% in a hostile store (none before).
- **A crew-killed ship stays on the screen** after its boarders are taken
  home, with its hull closed, until the player jumps away, rather than
  disappearing.
- **No firing at a cloaked ship,** by the player or the enemy: a weapon
  aimed at one stops charging, as in vanilla (in a fight with several
  ships too), and holds its fire till the cloak's gone (on autofire, too).
  What's already on its way when a ship cloaks still flies on. A twin or
  triple weapon's copy aimed at another ship that's cloaked fires at the
  main target instead.
- **Rewards grow with every sector,** rather than every other one, so the
  first sectors give a little more scrap.

### Fixes

- **The rewards window lines up:** the new crew come last, centred like
  the rest, and every row has the same gap after it (a drone's row ran
  into the next).
- **A dark nebula's warning stays up** while the ship's in it, as its
  drones stay off.
- **Fixed rewards shown ship by ship** in a fight with several ships whose
  events do more than give scrap (such as rescuing a civilian ship from
  automated ships): the event is shown once, after them all, with the
  others' salvage in one window, rather than each ship's in turn.
- **Fixed the game drawing nothing** while its window isn't focused: it's
  still drawn, at 20 frames a second.
- **Fixed boarders on the other ships of a fight** (not the main enemy
  ship) being left off the crew list and not moving when ordered to: they
  couldn't be picked, or brought to the teleporter's room to be taken
  home.
- **Fixed the crew selection box being drawn under the enemy windows,**
  so it couldn't be seen while selecting boarders on an enemy ship.
- **Boarders stop breaking a ship's systems** once it has given up or lost
  its crew.
- **No more boarding a ship that's given up or lost its crew:** the
  teleporter only brings the boarders still on it home.
- **Fixed stores never offering the drones system with a drones section,**
  as vanilla always does for a ship without it (nor the shields or a
  medical system for a ship without them), and stores offer only the
  systems the ship can still buy, not those it has. A bigger ship gets a
  systems section half the time while it has an empty system room, as a
  vanilla one does while it has fewer than 11 systems.
- **A teleporter only brings home its own ship's crew:** the enemy's could
  take the player's crew they were fighting (such as mind controlled ones)
  back with their boarders, and the player's could take the enemy's.
- **The doors can't be opened or closed while the doors system is
  destroyed,** and they shut (letting the crew through), so the vented
  rooms get their air back and the doors can be repaired.
- **Adv. FTL Navigation works:** the ship can jump to any beacon it's
  been to in the sector, not just the ones next to it.
- **Firing a beam cuts the ship's cloak short,** as the other weapons do
  (unless it has Stealth Weapons): beams didn't touch it.
- **A double or triple weapon's other copies don't aim at a cloaked
  ship:** they aim at the other ships fighting, or with none, the main
  target.
- **No weapon charge bars on a ship that's given up or lost its crew.**
- **Fixed the game stopping when a crewmember walked out of the rooms**
  (it happened with a Rockman boarder between two rooms): they're put
  back in the room they were leaving, and find their way again.
- **A hacking probe comes off a ship that stops fighting** (it surrenders,
  or its crew are killed), rather than staying on it after the fight.
- **Fixed loading older saves** with a drone out or a hacking probe
  attached (from before ships could have several of those systems).
- **Fixed a crash with the frame step key unbound,** when fast-forwarding.
- **The ships of a fight all follow the same rules:** a wingman is beaten
  only once its boarders on the player's ship are dead too, and its weapons
  power down; the main enemy ship isn't kept fighting by another ship's
  boarders; and a beaten main enemy ship is kept in a saved game, so the
  wingmen's windows don't move about on loading. When one of the ships
  goes, the rest keep what their AI was doing.
- **Stunned crew stay stunned** after loading a saved game.
- **Fourteen more vanilla augments work** (they did nothing before):
  - Titanium System Casing: a 15% chance a system takes no damage from a hit
  - FTL Recharge Booster: the FTL drive charges 25% faster (each one)
  - FTL Jammer: enemy ships take twice as long to jump away
  - Distraction Buoys: the rebels are held back a jump at each sector start
  - Drone Recovery Arm: the drones left behind by a jump give their parts back
  - Drone Reactor Booster: the ship's drones walk 25% faster
  - Explosive Replicator: a 50% chance a missile weapon uses no missile
  - Hacking Stun: everyone in the hacked room is stunned during a pulse,
    with vanilla's stars spinning over their heads
  - Lifeform Scanner: the crew in every room can be seen, even without sensors
  - Mantis Pheromones: the crew walk 25% faster
  - Rock Plating: a 15% chance the hull takes no damage from a hit
  - Crystal Vengeance: a 10% chance a crystal shard flies at the enemy each
    time the ship's damaged
  - Slug Repair Gel: breaches seal themselves, as fast as a crew member
    repairs them
  - Reverse Ion Field: a 50% chance ion weapons' damage does nothing (it
    only kept off pulsars' ion pulses before)
- **The Repair Arm works:** each time scrap's collected, it repairs two
  hull (more for a bigger ship) for 15% of the scrap, unless the hull's
  whole.
- **No "Enemy FTL charging" warning** over a ship whose crew are dead.
- **Selecting crew can start on a door:** a door only opens or closes when
  it's clicked without dragging.
- **Fixed shots finishing off a ship that had surrendered:** as in vanilla,
  the shots already on their way still hit it once the surrender's
  accepted (or its crew are dead), but harmlessly.
- **Fixed idle crew never going to the medbay** to heal, however hurt.
- **Fixed saving the game failing** with an enemy's boarding drone aboard
  from a ship that had got away or been destroyed.
- **Fixed a sector sometimes failing to generate,** without a start beacon.

## 2026-10-24: version 0.5.1-alpha

Thanks to the player on Reddit who reported boarders stranded by an
enemy's shield overcharger drones.

### Features

- **Hybrid sectors in act 2.** After the blockade, the factions' own
  sectors give way to 28 hybrid sectors, one for each pair of races, such
  as the Rock-Zoltan Controlled Sector, with 50 events of their own about
  life under CONCORD (a pool for each race), and both races' music.
  Three in four of its enemies are that pair's hybrids; the rest are other
  hybrids, and vanilla ships, fewer and fewer through act 2. Act 2's
  civilian sectors are the Free Colonies, the Anvil Yards and the Quiet,
  and a homeworld you didn't find in act 1 can still turn up; the Slug
  nebulas are gone from act 2 too. The
  Assimilated Core, the Splice, the Datavaults, the Graveyard of Giants,
  the Ion Storm Belt and the Choir are gone, with their events.
- **Cloaking up to six bars:** one cloaking system, upgraded further,
  rather than several to take in turns. Past three bars (15 seconds),
  each costs far more (150, 300 and 600 scrap) and adds less and less
  (17, 19, then 20 seconds at six). The enemies' cloaking gets there too, further in. Its
  button is drawn taller for the extra bars.

### Changes

- **One reactor panel in the upgrades tab:** a reactor of more than 50
  bars is shown in one taller panel, with its bars in two tiers, filled a
  column at a time from the left, rather than split into two panels.
- **Scrambled defense drones glitch:** against a ship with a Defense
  Scrambler, a defense drone's gun spins round anticlockwise, and it
  sparks, as a stunned system does, rather than just sitting still.
- **Stores show the systems you already have,** greyed out, rather than
  leaving them out. Piloting is never sold, and the engines cost 60 scrap
  rather than 1, as a big ship can have a second engines room.
- **Triple weapons in a triangle:** the triple ion weapons, Heavy Lasers,
  Hull Lasers and missile launchers are drawn as three of the weapon, two
  behind and one in front, which every shot comes out of, and their lights
  come on copy by copy as they charge. The burst lasers, Crystal weapons,
  beams and bomb launchers stay as they were.

### Fixes

- **Fixed spare sensors left looking at nothing:** with more sensors
  systems than enemy ships, the best ones (manned or upgraded) watch the
  ships, rather than the first ones, so a manned third sensors system shows
  the second ship's weapon charge when the second one isn't manned.
- **Fixed twin and triple weapons in a mirage nebula** looking like twin
  or triple flak guns, Vulcans and other weapons that don't come in twos
  or threes: in a mirage, an enemy's double or triple weapon now looks
  like another double or triple one.
- **Fixed boarders stranded on a beaten enemy ship:** once it's surrendered
  or lost its crew, its shield overcharger drones kept its Zoltan shield
  up, and the teleporter wouldn't bring them home through it. A super
  shield only stops the teleporter while you're fighting the ship.

## 2026-10-24: version 0.5-alpha

Thanks to u/ActivityFew2621 on Reddit for reporting many of the bugs fixed
here.

### Features

- **Drag weapons and drones between slots** in their bars, out of combat.
- **Twin and triple weapons.** Two or three of a weapon in one slot, each
  copy firing at a different enemy ship at once, with faint "shadow"
  crosshairs on the others; a twin or triple beam is one long beam through
  the enemy windows. They cost more, charge slower and use more power and
  missiles than one weapon, but less than two or three. Twin ones turn up
  in stores and on enemies further in; triple ones in the stores of nebula
  and hazardous sectors, and on the enemies of the most dangerous sectors.
  See doc/game/weapon-sizes.md.
- **Stores depend on the sector.** Civilian sectors' are packed full of
  ordinary things, over two pages; hostile and nebula sectors have fewer
  stores, with less in them but rarer things, double weapons and trained crew;
  a hazardous sector has one store at most, with one or two of the rarest
  things. Later stores have more missiles, twice as many by the end. See
  doc/game/stores.md.
- **Bigger sector maps:** a 9x6 grid, with about 52 beacons, more than
  twice vanilla's.

### Changes

- **Rewards after a fight with several ships** come together once they're
  all dealt with, a line for each ship.
- **Hull in proportion:** long and wide ships, and hybrids, have their
  normal ship's hull times a set amount for their shape.
- **The upgrades show the manned level** of the sensors and doors, the
  enemy's systems are in the same order as yours, and with several sensors
  systems each watches its own enemy ship, left to right.
- The Chonkestrel starts with level-2 engines, a 16-bar reactor with the
  medbay off, and room for eighteen crew. Fights build up through each
  sector, and hybrids turn up after the blockade.
- Two Zoltan shields show under the shields indicators' bubbles, one
  each, as a single one does; only more of them get their own panel.

### Fixes

- **Fixed augments that did nothing:** the Defense Scrambler, Fire
  Suppression, the Scrap Recovery Arm and the Zoltan Shield Bypass (whose
  ship can teleport and mind control through a Zoltan shield) now work.
- **Fixed boarding drones** not breaching the hull where they land, the
  missing intruders warning and low crew health sound, the engines' sound
  playing when the enemy's turn off, and nebulas not showing on the map.

## 2026-10-22: version 0.4.2-alpha

### Features

- **Display options.** A new DISPLAY button in the escape menu picks the
  game's size from those that fit your screen, and changes it straight
  away. On Retina screens it can draw the game a pixel to a screen pixel.
  Your choice is remembered, unless it doesn't fit the screen next time.

### Changes

- **The interface scales up** on sizes bigger than 1920x1080, rather than
  getting smaller; on wider or taller screens the extra room goes to the
  game.

### Fixes

- **Fixed the options crashing** the game if opened right after it
  starts.
- **Fixed the game shrinking** when started on a Mac with a Retina screen
  and a normal main screen.

## 2026-10-22: version 0.4.1-alpha

### Features

- **Retina and other high-DPI screens:** the game now runs on them at its
  full size, in a window as big as fits, instead of saying the screen's too
  small.

### Changes

- Wide ships' hull bars are easier to read, three-digit fuel, missile and
  drone counts fit their boxes, and enemy windows just say the ship's
  class.

### Fixes

- **Fixed the game not starting** with game data that has a drone, weapon
  or other item it can't read (such as from a different version of FTL, or
  mods): it's now skipped instead.
- **Fixed hybrid ships** with doors from a room to itself, which made fires
  in those rooms misbehave, and saving the game with boarders aboard from a
  ship that's gone.
- **No more one-cell rooms** in the long Rebel and Zoltan Fighters.

## 2026-10-22: version 0.4-alpha

### Features

- **Long and wide enemy ships.** Big player ships now fight bigger versions
  of every vanilla enemy ship: long ones (worth two ships) and wide ones
  (worth three), with more hull, crew and systems, up to 7 weapons,
  cloaking, and what each race is known for, such as Mantis ships with big
  teleporters full of boarders. They turn up from sector 2, alongside the
  usual ships, with bigger rewards to match.
- **Hybrid ships.** 140 ships glued together from two races' scouts and
  bombers, such as the front of a Federation Scout on the back of a Slug
  Interceptor, crewed half by each race, with both races' systems, weapons,
  drones and augments, and long and wide versions too. They're rare in the
  first act, and most of what you fight after the blockade. Every one has
  anti-personnel and system repair drones aboard.
- **Game over.** Losing your ship's hull, or all your crew, now ends the
  game, with the option to start again.
- **A new story: CONCORD.** The Rebels built an AI to win the war for them,
  and it took over their fleet instead. In act 1, there are hints of it in
  the vanilla sectors: ships whose crews stare at nothing while their comms
  hum, a voice promising that "Concord is coming", and the odd hybrid ship.
  At the Blockade Line, the command ship's log, and the data the player has
  carried all game, explain: CONCORD is joining the galaxy into one mind, and
  its core, the Mainframe, is at the coordinates in the data. In act 2, the
  vanilla sectors each have one of CONCORD's events, and the act 2 sectors
  are rewritten for it: the Federation Remnant is now the Free Colonies,
  and the Rebel Heartland the Assimilated Core.
- **Four new act 2 sectors:** the Quiet, where Zoltan monks drown out the
  hum; the Splice, where CONCORD makes its hybrid ships; the Datavaults, its
  memory, on asteroid server farms; and the Choir, a mirage nebula that
  carries the hum.

### Changes

- **Long enemy windows fit smaller screens,** stopping above your weapons
  rather than covering them.

### Fixes

- **Anti-personnel drones work.** They used to do nothing; now they hunt
  down boarders on their own ship.

## 2026-10-21: version 0.3-alpha

### Features

- **Up to four hazards at once.** A beacon can now have two (an extreme
  hazard), three (catastrophic) or all four (apocalyptic) of a nebula,
  asteroids, a sun and a pulsar at once, in 39 combinations, never two of a
  kind. The beacon map marks them in red, purple and cyan. They're rare
  early on (never all four in the first 4 sectors), and more and more
  common through the game: in the last sectors, most hazards come three or
  four at a time.
- **Two new hazardous sectors:** the Tempest Arm (sectors 9-12), where most
  beacons have three hazards at once, and the Rift (sectors 11-15), where
  most have all four. The Maelstrom moves to sectors 5-8, and the three of
  them come at most once a game. The new nebula sectors turn up from sector
  5, with hazards at every beacon. Even the most dangerous sectors have
  calm beacons: stores (rarer in the worst ones), quests, and a calm beacon
  with a special event.
- **Two oxygen systems.** The Chonkestrel has a second oxygen system from
  the start. The rooms refill at the average of the two, so losing one
  halves the refill (and at level 1, the other only just keeps the air in).
- **A third sensors system,** to see into the third enemy ship, for sale
  in stores. The Chonkestrel's mind control rooms are now 2x1, to make room
  for it and the doors.
- **Slugs are telepathic,** as in FTL: you can see into the rooms next to
  your slugs, even without sensors, such as in a nebula, or on an enemy
  ship.
- **The version and build date** are in the bottom-right corner.

### Changes

- **Hazardous sectors on the sector map,** in dark purple, with their own
  entry in the legend.
- **A bigger second act.** Past the blockade, the sector map opens up to
  four to eight sectors a column, twice as many as act 1, for more choice
  of route. The vanilla civilian sectors are rare there now: the
  Federation's space is behind the Rebel lines.
- **Nebulas show they block your sensors:** the sensors' icon turns blue,
  their power bars are crossed out, and their tooltip says why.
- **The stacked Zoltan shield panel** moves under the fuel counter, next to
  the shields.
- **Every crew name set at once** (2600 names) in the downloads, rather
  than just the game's own.

### Fixes

- **Shield overchargers work.** The Shield Overcharger drone used to do
  nothing. It now orbits the shields and recharges a row of five
  super-shield points, a point every 15 seconds. Each one adds a row, like
  a Zoltan shield, as long as it's switched on.
- Backup batteries can't take your power past the reactor limit of 100.
- The "paused" text no longer covers the second row of weapons boxes.
- The highlight around a drone slot is no longer shifted to the left.
- A ship can have at most 8 subsystems (piloting, sensors, doors and
  backup batteries), and the Chonkestrel at most 16 main systems.

## 2026-10-21: version 0.2-alpha

### Features

- **Extreme hazards: two at once.** A beacon can now have two hazards at
  the same time, such as a nebula (of any kind) with an asteroid field, or
  a pulsar near a sun. Both work at once, with both their warnings, and the
  beacon map marks them in red, as an extreme hazard. They're as strong as
  act 2's hazards, and their suns flare and pulsars pulse twice as often.
- **The Maelstrom,** a new act 2 sector, where a dying star, a pulsar and
  the wreck of a nebula churn through an old asteroid belt. Every beacon
  has a hazard, and about half have two, apart from the start, stores,
  quests and a rare calm beacon with an Engi survey station.
- **Mirage nebulas disguise the enemy's weapons.** In a fight in a mirage
  nebula, each enemy weapon looks like a weapon of another kind, so what
  looks like a laser might fire missiles, and what looks like a beam might
  drop a bomb.
- **Autofire.** The **AUTOFIRE** button under the weapons (or **V**)
  makes weapons keep firing at the room they're aimed at (or along the
  beam's line) each time they're charged, until you aim them somewhere else.
  Hold **left Ctrl** while aiming a weapon to do the opposite for just that
  weapon. Weapons on autofire have yellow crosshairs (and beam lines) and
  charge bars, as in FTL. It's saved with the game.
- **Linux.** A download for 64-bit Linux, with Java built in, like the
  others. Windows on ARM is no longer offered: the x64 download runs there.

### Changes

- **Shots fly across the whole screen.** Your shots fly all the way to the
  screen's edge, and the enemy's come in from it, instead of vanishing and
  appearing in the middle of the wider screen. They fly a little faster
  the whole way, so they hit at the same time as before. That's every shot
  that flies between ships: lasers, missiles, flak, ion and asteroids.
- **A 1920x1080 window**, the size the big ships' interface is laid out
  for, instead of one that fills the screen. On a 1920x1080 screen, it's
  as big as fits with the title bar and taskbar.

### Fixes

- Enemy ships start with their shields up again, as in FTL, so the weapon
  pre-igniter can't get a free volley in.
- Beams no longer get stuck on the ship they hit, even across jumps: one
  could stay on after it had finished firing (and its weapon never fired
  again), or after its ship was destroyed or left while it was firing.
- Enemy boarders no longer sometimes wait in their teleporter for good.
  The extra crew enemies get against a bigger ship could fill the
  teleporter, leaving no room for a boarder from elsewhere, whom the rest
  waited for. Now crew already in the teleporter board first, and the
  others don't wait for anyone who can't get in.

## 2026-10-21: version 0.1-alpha

### Features

- **Download and play** on macOS (Apple Silicon) and Windows (x64 and
  ARM), with Java built in, so there's nothing else to install. You need
  your own copy of FTL.
- **Finds your copy of FTL** from Steam, GOG or Epic Games, the FTL app on
  macOS, or next to the game. If it can't, drop `ftl.dat` onto its window, or
  choose it.
- **Starts straight away** with the Chonkestrel.
- **Saves your game** after every jump and when you quit, and carries on
  from there the next time, as in FTL.
- **Checks your screen is big enough** for the Chonkestrel's interface
  (1920x1080), and tells you if it isn't, instead of starting a game that
  doesn't fit.
- **A log** of each game, to send with bug reports.

### Fixes

- The game starts on more graphics cards and drivers.
- With three enemy ships, the rightmost one's weapon bars stay on the
  screen.

## 2026-10-20: version 0.0.3-alpha

### A longer, richer campaign

- **Two acts.** The sixteen-sector game is now a story in two halves. Halfway
  through, every game reaches **the Blockade Line**, where the Rebels try to
  stop you finding out what the data you carry really is: the location of the
  Anvil Yards, the secret shipyard of Project Chonkestrel. Its exit is guarded
  by the blockade's command ship.
- **Five new sectors for the second act:**
  - **Federation Remnant**: cut-off colonies with drydocks, volunteers and
    armouries.
  - **The Anvil Yards**: the hidden shipyard, with a free refit for your ship.
  - **Rebel Heartland**: checkpoints, propaganda relays, prison transports
    and the Rebels' home guard.
  - **Graveyard of Giants**: the wrecks of the war's capital ships, full of
    salvage and the things guarding it.
  - **Ion Storm Belt**: permanent ion storms, ambushes and smugglers.
- **The Crystal Homeworlds** can now turn up in the second act.
- **No more repeats.** You won't get the same kind of sector twice in a row,
  or the same choice twice at a fork.
- **About 140 new events**: for the new sectors, for every faction's vanilla
  sectors (mostly in the second act, so the first half still feels like
  vanilla FTL), and for big ships like the Chonkestrel. Many of them have
  several versions of their text.
- **Tougher second act.** Asteroid fields, suns and pulsars are stronger,
  and nebulas are thicker, so FTL drives charge slower in them.

### New nebulas

- **Radiation nebulas** (green) slowly hurt any crew outside the medbay.
- **Mirage nebulas** (purple) fill your map with ships and hazards that
  aren't there.
- **Dark nebulas** (dark grey) cut off your drones, as well as your sensors.
- Each has a sector of its own, where most of the beacons are that kind of
  nebula: **the Radiation Fields**, **the Mirage Expanse** and **the Dark
  Reach**. They also turn up among ordinary nebulas everywhere else.
- A warning tells you what kind of nebula you've just arrived in.

### The Chonkestrel

- **Fights up to three ships at once**, starting with one at a time in the
  first sector, and growing to three by the middle of the game. It sits in
  the middle of the screen when there's no fight.
- **Twice the hull**, split into half-cells on the hull bar, but it's easier
  to hit.
- **Uses two fuel a jump**, but starts with twice as much.
- **Two sensors systems**, each seeing into a different enemy ship.
- **Its own events**: stations too small to dock with, crowds cheering a
  Federation cruiser, towing freighters, Rebel battle groups and bounty
  hunters sent after it, and ramming small ships out of the way.
- **Rewards and costs that grow with the ship**, such as repairs and
  supplies in the new events.
- **Leaves a wake through nebulas**, so they slow the Rebel fleet down less
  when you're flying it.
- **Shown first** in the ship list, with an outlined miniature.
- A new picture for its wider cloaking room.

### Crew names

- **169 more crew names**, twice as many as the game had, to go round the
  bigger crews.
- **Name sets** to pick from: American, English, Irish, Scottish, French,
  Spanish, Italian, German, Russian, Chinese, Japanese, Star Wars and Star
  Trek, with 100 male and 100 female names each.

### Interface

- **Tooltips on the beacon map**, as in vanilla: hover over a beacon to see
  what's there and what kind of hazard it is.
- **Tooltips on the sector map**: hover over a sector to see what type it is.
- The extra sensors systems are grouped together in the subsystems panel.

## 2026-10-19: version 0.0.2-alpha

### Bigger ships

- **The Chonkestrel**, a big, symmetric take on the Kestrel, as a ship of its
  own, picked by default in the hangar (the vanilla Kestrel is still there).
  It has room for 8 weapons, 6 drones, two of most systems, 16 crew
  around a 4x4 medbay, 8 cargo and 6 augments.
- **Ship sizes.** Big ships fight two copies of each enemy ship at once, so
  they still get a fight, and enemy boarding parties are bigger against
  them, from two to four times by the end of the game. The Rebel flagship is
  as big as the Chonkestrel, so it fights it alone.
- **Big ships dodge worse.** Their evasion comes from their weakest engine,
  so the Chonkestrel needs both of its engines upgraded, and cloaking helps
  them less.
- **A reactor of up to 100 power**, shown in narrower columns.

### More of everything

- **Several shields systems**, whose layers stack.
- **Several drones systems**, each with three drone slots, all shown in the
  hangar.
- **Several hacking, mind control and battery systems.**
- **More cargo and augments**, and **Zoltan shields that stack**, up to six,
  with a panel showing each one.
- **Sixteen sectors a game**, twice as many as vanilla, with more sectors to
  choose from at each step.
- **Sector maps twice as big**, with twice as many events, and a slower
  Rebel fleet.
- **Stores twice as big**, with twice as many items in each section.
- The numbers on the targeting crosshairs for weapons 5 to 8 no longer
  overlap.

## 2026-10-18: version 0.0.1-alpha

- **The window fills the screen**, with the backgrounds scaled to fit.
- **Several weapons systems** per ship, with up to eight weapons, and hotkeys
  for weapons 5 to 8.
- **Up to sixteen crew**, with hotkeys for crew 9 to 16.

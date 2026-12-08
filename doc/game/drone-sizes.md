# Drone sizes

As with the weapons (see [weapon-sizes.md](weapon-sizes.md)), a drone slot
can hold two or three of the same drone combined into one: a "Twin" or
"Triple" drone. The code is `weapons/DroneSizes.kt`, and each slot's
copies are `Drones.DroneInfo.copies`.

A combined drone is **N of the vanilla drone, launched from one slot, that
work together**. They're N separate drones (no new art, and it reads at a
glance), and what makes one worth more than N single drones in N slots is
how its copies share the work out: across the enemy ships (the reason the
sizes exist at all, as the bigger player ships fight several), or across
targets, rooms and systems. How they share it is each drone's own, so every
kind of drone gets its own rules below.

The one exception is the enemies' anti-personnel drone, which grows instead
(see [Bulwarks](#bulwarks)).

## The drones

When the blueprints are loaded, every vanilla drone gets a size 2 and a
size 3 version, as blueprints of their own: `XFTL_X2_<name>` and
`XFTL_X3_<name>`, called "Twin …" and "Triple …", with "(x2)" or "(x3)"
after the short name in the drones bar and the stores' boxes, as the
weapons have (`ShortNames`).

Left out, as with the weapons: the hacking system's drone (it's the
system's, not a drone part's), and the guns inside the drones.

## Balance

As the weapons', compared with the single drone:

| | Size 2 | Size 3 |
|-|-|-|
| Price | 2.2x | 3.3x |
| Power | half again, rounded up (1→2, 2→3, 3→5, 4→6) | twice (1→2, 2→4, 3→6, 4→8) |
| Drone parts a launch | 2 | 3 |
| Slots | 1 | 1 |

So it saves slots and power, not drone parts.

**Losing copies.** When a copy's shot down (or otherwise destroyed), the
others work on, and the slot keeps its power (`Drones.droneLost`); once the
drone's cooldown is over, the lost copies go out again by themselves, for a
drone part each (`Drones.relaunchLostCopies`), or, with no parts left, the
slot works on with the ones it has. Only when the last copy's lost does
the slot turn off and give its power back, as a single drone's does; turning
it on again, once the cooldown's over, sends them all. Turning it off, or the drones system losing
the power for it, or being ionised or hacked, takes all of them at once, as
with a single drone.

## How each kind works

### Combat drones (Combat I and II, Beam I and II, Fire Beam)

**A wing.** One copy goes to each of the ships fighting the player: each
copy, as it's launched, goes to the ship with the fewest of the player's
drones round it (`InGameState.pickDroneTarget`), the main ship first, so a
wing spreads over the ships, and round the ones the player's other drones
aren't at. With fewer ships than copies, they double up. When a ship's
destroyed or gives up, its drones move on to the next ship still fighting
(they don't need launching again; single drones too). Each copy flies and
fires as the single drone does.

The enemies' wings all fly round the player's ship, as their weapons all
fire at it.

### Defence drones (Defence I and II)

**A screen.** The copies fly the same orbit, spread evenly round it (half
way round each other for a twin, a third for a triple), and share their
targets: they never fire at the same shot, so a twin stops two missiles at
once where two single drones would both fire at the first. Each still turns
and fires as fast as the single drone.

### Anti-combat drone

**A volley.** It's a defence drone (that shoots at drones), so it works as
the screen does: N copies spread round the orbit, each firing at a
different enemy drone where there are enough of them, so each time they
fire it's a volley of N shots at N drones.

### Boarding drones (Boarding and Ion Intruder)

**A raid.** One copy boards each enemy ship, left to right, the rest the
main one. Copies boarding the same ship go to different rooms, the
single drone's choice first, then the next best. The enemies' raids all
board the player's ship, in different rooms.

They never go for a ship with a Zoltan super shield up, which would
destroy them as they crossed it (Zoltan Shield Bypass or not): the copies
share out the ships without one. While every ship has one, the slot can't
be turned on at all, and no drone parts are used, until a shield's down
(`BoardingDrone.boardableShips`). The same goes for single boarding drones
and Ion Intruders, the enemies' too.

### Anti-personnel drone (the player's)

**A squad.** N bodies, each taking a place in a room as a crew member
does. They share the intruders out: the first goes to the room the single
drone would, the next to the next room with intruders, and so on; with
only one room, they all go there. When it's clear, each moves on to the
next room with intruders.

### System repair drone

**A crew.** N bodies, each mending a different damaged system (the worst
damaged first), so they don't all crowd into one room.

### Hull repair drone

**A team.** N copies fly out together, so the hull's mended N times as fast
while it's out, for the N drone parts it took.

### Shield overcharger

**A bank.** N overchargers on the orbit, spread evenly round it, as the
defence screen's are. Each looks after its own row of five points of super
shield (see `Ship.maxSuperShield`), as a single one does, and stops on its
way round for the last of its charging. They charge one after another
rather than all at once (a third of the way through each other's charge,
for a triple), so the shield's topped up more often, and they don't all
stop at the same moment.

## Drawing

The drones themselves are the vanilla ones, N of them (and the bulwarks
scaled up). What's new is how a combined drone looks in the interface:

- **Its icon** (in the stores' and equipment's boxes, an event's rewards,
  and while it's being dragged; `DroneBlueprint.drawIconUI`) is N of the
  single drone's icon, as the combined weapons are drawn: a twin's two side
  by side, and a triple's three in a triangle, two behind (darker, raised)
  and one in front, in the middle. It fits the boxes' 96x45 icon space for
  every drone (the defence drones' gun included), and an event's reward row
  is as wide as it is (`iconSize`).
- **Its name** is the single drone's short name with "(x2)" or "(x3)" after
  it, cut down to fit (`ShortNames`) in the drones bar's two lines and the
  boxes' one, as a combined weapon's is.

`tools/drone_sizes.py --preview` draws each drone's boxes too (see below).

## Bulwarks

The enemies' twin and triple anti-personnel drones aren't squads, but one
big, slow drone: a **bulwark**, keeping watch over the big rooms.

- **Size.** It's the anti-personnel drone's image scaled up, two or three
  times as wide and tall (its own sprite sheets, every frame of the
  anti-personnel drone's and its glow, scaled with the Scale2x and Scale3x
  pixel-art scalers, which keep its edges sharp and round off the
  stair-steps: `xftl_bulwark_x2_base.png` and so on in the mod's
  img/people, made by `python3 tools/drone_sizes.py ftl.dat`), and it stands on a square of 2x2 or 3x3 cells,
  so it only goes in a room at least that big (a twin in a 2x2 room or
  bigger, a triple in a 3x3 or bigger), and only one without a system: it
  never stands in a system's way, or on its console. It's one bulwark to
  a room: it doesn't stand in, or walk into, a room another one's in. A
  ship with no empty room that big doesn't get one (it gets the single
  drone instead), and a bulwark with no such room left free is launched
  as a single drone.
- **Thick.** As much health as it covers cells (four times the single
  drone's for a twin, nine for a triple), and N times its damage, against
  everyone in its room.
- **Walks the big rooms.** It's launched in the biggest room it fits
  in, and walks from there, but only where it fits: into rooms it can
  stand in (big enough, and without a system), and between them only
  through a passage as wide as itself, as many doors side by side on the
  wall between them as it's wide (two for a twin, three for a triple).
  The bigger enemies' big empty rooms have wide doors between them (see
  [ship-shapes.md](ship-shapes.md)), so it can; through a single door, it
  can't.
- **Wide doors.** As the drones and weapons come in sizes, so do those
  doors: a door 2 or 3 cells long, rather than a row of single ones
  (`Door.group`: the doors on its cells, which open and close as one, are
  broken down as one, the first keeping the damage, and are drawn by the
  first as one door). Its sprite's vanilla's door as long as its cells,
  each half's ends as vanilla's and its middle repeated, opening as far
  for its length (`tools/door_sizes.py`, run by `make art`, into the mod's
  img/effects). A wall longer than 3 is several, of as near the same size
  as they can be (4 cells are 2 and 2, 5 are 3 and 2), so a triple may go
  through two of them at once. It walks a cell at a time across a
  room, and through a passage in one go, the whole square at once, at
  half a human's speed (as a Rockman), or less on its rounds.
  - **After boarders.** It fights whoever's in its room. With boarders
    aboard elsewhere, it goes for the nearest it can get to (the shortest
    way, through passages it fits through, into a room it can stand in),
    and fights them there. Boarders in a room it can't get into (a
    system's, or one behind a single door) it leaves to the crew.
  - **On its rounds.** With no boarders it can get to, it walks slowly
    round the edges of the rooms it can get to: to each corner of each
    room in turn, clockwise, stopping at each for a couple of seconds,
    and on through a passage into the next room. A ship with one room
    it fits in, and that just its size, has it standing still.
    `make bulwarks` shows them at it (see `devutil/BulwarkDemo`): a new
    game against the Rock-Zoltan Mainframe, two triple and two twin
    bulwarks, and two of the player's crew
    teleported aboard every half a minute, for them to go after.
  - **Doors.** The doors open for it as for the ship's crew (it's theirs:
    they aren't locked against it); a door that is (hacked, or sealed by
    a lockdown's crystal) stops it, and it goes another way, or waits.
  - **Room to stand.** It holds all the cells it stands on, so no one
    else, of either side, stands on any of them (`Room.holdCells`), and
    on its way from one square to the next, the cells of both. It only
    walks over squares no one else is standing on or on their way to,
    so it never walks over the crew or another bulwark; only the square
    it ends on, in the boarders' room, may have boarders on it, if
    there's no free one, and they're moved off its cells, to the room's
    other cells or the next rooms, as boarders teleported into its room
    are. It's only launched onto a square no one's standing on.
  - **Saved** with where it's walking from and to, and which corner of
    its rounds it's going to next.

  Its health bar is over its middle.

Its one launch takes as many drone parts as it's worth (two or three).
If there's no free square for it when it's launched (crew standing in
it, say), it goes as an ordinary single anti-personnel drone.

Estimates, to be playtested: the health and damage, and how fast it walks
(half a human's speed after boarders, 0.3 of it on its rounds, two seconds
at each corner).

**The hybrids' control drones.** The hybrids (see
[hybrid-ships.md](hybrid-ships.md)) carry a lot of anti-personnel drones,
for whatever's controlling them to keep watch. Some of those become
bulwarks, where the ship has the room: on a long hybrid, one of its
anti-personnel drones becomes a twin bulwark; on a wide one, one becomes a
triple and one a twin; and an Engi hybrid gets one more twin. Each takes
the place of as many of the single drones as it's worth (a twin two, a
triple three), so the ship's no stronger, but it's drones of two kinds:
small ones that hunt the boarders anywhere, and big ones walking the empty
rooms (the biggest first). A bulwark that won't fit goes back to being its
single drones.

## Where they turn up

The same as the combined weapons (see
[weapon-sizes.md](weapon-sizes.md#where-they-turn-up)):

- **Stores:** none in civilian sectors, more and more through the game in
  hostile and nebula ones, and often in hazardous ones, where triple ones
  turn up too.
- **Rewards:** a drone is a double one 10% of the time, in place of the
  single one. An event's random drone with `xftlCombined="true"` is always
  a double one, or a third of the time a triple one: the Free Colonies'
  courier quest gives one, alongside its two weapons.
- **Bosses' rewards:** every drone a boss gives is combined, as its
  weapons are: a twin from the Devourer and the Vigilance, a triple from
  the Stormbreaker, and a triple and a twin from the Ossuary.
- **Enemy ships:** each drone has the same chance of being a double one as
  a weapon (5% to 30% through the game for normal ships, 25% to 60% for long
  and wide ones), and in the Gullet and the Belly, a 35% chance of being a
  triple one, at most two on a ship. One that needs more power than the
  drones system has left gets it, as far as the system goes; if even that
  isn't enough, it stays single. A ship gets the drone parts for its
  drones' copies.
- **Bosses:** every boss drone is a twin or a triple, as their weapons
  are, more of them triples the stronger the boss. The Ossuary's slipway
  rebuilds the copies too.

## Mixed drones

A **mixed drone** is a twin or triple whose copies aren't all the same
drone, such as two Combat Drone Is and an Anti-Ship Beam Drone I in one
slot (`weapons/MixedDrones.kt`). Each copy is an instance of its own
drone's blueprint (`DroneBlueprint.copyBlueprint`), so it works as it would
in a twin or triple of its own kind (see [How each kind
works](#how-each-kind-works)); the slot launches, loses and relaunches them
as any combined drone's. Where copies share the work out, they share it
with the copies of their own kind (an anti-personnel copy doesn't keep a
repair copy out of a room, `AbstractIndoorsDrone.claimedBySibling`), and a
defence screen or overcharger bank is spread by the slot's size
(`AbstractDrone.copyCount`). An enemy's mixed crew drone is never a
bulwark.

They're made when the blueprints are loaded (`Blueprints.addMixedDrones`),
named `XFTL_MIX_` and their copies' drones joined by `__`, in their group's
order (`XFTL_MIX_COMBAT_1__COMBAT_1__COMBAT_BEAM`), with an `xftlCombined`
listing them, a copy of the first's blueprint otherwise (its type is the
slot's: whether it needs an enemy, whether it boards). Their description
says what they're made of (`xftl_drone_mixed_desc`).

**What mixes.** Any two or three drones of one group, of at least two
kinds, the Advanced Edition's included; a drone's Mark I and Mark II mix
too. Copies of different groups never mix (an attack drone and a defence
drone, say, or a boarder and an anti-personnel drone).

| Group | Drones |
|-|-|
| Attack | Combat I and II, Beam I and II, Fire Beam |
| Defence | Defence I and II, Anti-Combat, Shield Overcharger |
| Crew | System Repair, Anti-Personnel |
| Assault | Boarding, Ion Intruder |

That's 68: 40 attack, 22 defence, 3 crew and 3 assault (every mix of two or
three, as `combinations_with_replacement` of the group, without the ones
all of one kind, which are the twins and triples).

**Tiers.** A drone needing 3 power or more is the second tier (Combat II,
Beam II, the Fire Beam, Defence II and both boarders), the rest the first.
Mixes with at most one second-tier copy are the common ones; those with two
or three are only the strong enemies' and the bosses' (and found late, see
below).

**Power and price.** Power is the most any copy needs, and half the rest,
rounded up (the same as a twin's or triple's for copies all of one kind):
2Combat I + Beam II is 3 + 2 = 5. At most 8, as a triple Combat II already is.
The price is the copies' prices added up, times 1.1.

**Names.** Their short name is each kind's token (`xftl_drone_token_<drone>`,
in every language), with a count before it for two of a kind, joined by
" + ": "2×Cb1 + Bm2" ("2×БД1 + Луч2"); their title the drones' titles,
joined the same way.

| Drone | en | ru |
|-|-|-|
| Combat I / II | Cb1 / Cb2 | БД1 / БД2 |
| Beam I / II | Bm1 / Bm2 | Луч1 / Луч2 |
| Fire Beam | Fire | Огонь |
| Defence I / II | Df1 / Df2 | ЗД1 / ЗД2 |
| Anti-Combat | AD | АД |
| Shield Overcharger | Sh | Щит |
| System Repair | Rep | Рем |
| Anti-Personnel | AP | Охр |
| Boarding | Brd | Абр |
| Ion Intruder | Ion | Див |

A name that doesn't fit the stores' box (one line of 96 pixels) or the
drones bar (two lines of 58) has its longest token cut down a step at a
time (Луч1 to Л1, Огонь to Огн and then О, Fire to Fi and then F), until
it does, measured in the game's own fonts (`ShortNames.fit`; the stores'
box now fits a drone's name too).

**Icon.** As a twin's or triple's, but each copy its own: a twin's two side
by side; a triple's pair of one kind behind, darker and raised, and the odd
one in front (with three kinds, the one needing the most power in front).
An indoors drone's icon is the first frame of its walk down, standing
still, not its portrait (which has the repair drone and the Ion Intruder at
work).

**Where they turn up.**

- **The start.** The Engi A's twin Combat I is a Combat I + Beam I, the Engi
  C's twin Beam I a 2Beam I + Combat I, and the Mantis B's twin Boarding
  drone a Boarding + Ion Intruder.
- **Stores** (`StoreData.addMixedDrones`): none in the civilian sectors,
  nor in the first quarter of the game; then a drone is a mix 8% of the
  time, rising to 25% by the end, twice as often in the hybrid sectors.
  First-tier mixes in act 1, a second-tier copy in act 2, and two or three
  in the Gullet and the Belly (`MixedDrones.foundSecondTier`).
- **Rewards.** An event's random combined drone is a mixed one a third of
  the time, with a second-tier copy at most (`LootPool.getCombinedDrone`).
- **Strong enemies** (the long and wide ships): each drone a quarter of the
  time a mix with it among its copies, in place of a twin or triple, with
  two or three second-tier copies from half way through the game
  (`DroneSizes.enemyDrone`), as far as the power goes.
- **Bosses:** each of a size 3 boss's drones 40% of the time
  (`ShipGenerator.combineBossDrones`). The Mainframe's Splicing Bays start
  with a mixed triple attack and defence drone, and their bays build
  mixed drones too (`ColossalBoss.BAY_DRONES`).

Splicing the player's own drones into a mixed one (at a CONCORD station,
or the Anvil Yards) is left for later.

The preview (the stores' box and the drones bar for each, in English and
Russian) was made with a script drawing them as `tools/drone_sizes.py`
does, in the game's fonts.

## Previewing it

`python3 tools/drone_sizes.py ftl.dat --preview out/` draws how they're meant
to look, from the vanilla drones' images, into `out/`: an
image for each drone, with its single, twin and triple versions side by
side, each in a little scene of how its copies share the work out (and its
power, price and drone parts), and under them how each looks in the
interface: its equipment box, its store box (with its price) and its
drones bar button; one of the bulwarks in their rooms; and all.png with
them all. It's a sketch of the design, not the game's own
drawing.

## How it's made

- **The blueprints:** `DroneSizes.combinedElement`, made in
  `BlueprintManager.addCombinedDrones`; a combined drone's blueprint has
  `xftlCombined` (`DroneBlueprint.combinedOf`), its names "Twin" and
  "Triple" (as the weapons'), and its icon (`DroneBlueprint.drawIconUI`,
  `iconSize`).
- **The copies:** `Drones.DroneInfo.copies`, each an instance of the
  combined blueprint with its `AbstractDrone.copyIndex` (saved with it);
  `Drones.setDronePowerInternal` launches the missing ones, a part each.
  `AbstractDrone.siblingCopies` are the others, which they share the work
  with: `BoardingDrone.launchDroneProjectile`, `AbstractIndoorsDrone.claimedBySibling`
  (the squads and repair crews), `DefenceDrone`'s shared targets,
  `OrbitFlightController.spreadAngle`, and `ShieldDrone.onLaunched`.
- **The bulwarks:** `AntiPersonnelDrone` (`bulwarkSpot`, `scale`), holding
  its cells with `Room.holdCells`; `Drones.bodiesFor` launches the one.
  The hybrids' are `ShipGenerator.withBulwarks`.
- **Where they turn up:** `LootPool.getDrone` and `getCombinedDrone`,
  `StoreData`, events' `<drone name="RANDOM" xftlCombined="true"/>`,
  `BossRewards.droneSizes`, `DroneSizes.enemyDrone` and
  `ShipGenerator.combineBossDrones` (`DroneSizes.bossTriples`).

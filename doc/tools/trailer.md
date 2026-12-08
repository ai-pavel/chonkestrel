# The trailer

The trailer recorder plays the release trailer, records it into a video,
and quits. It's for the project's site.

## Running it

```sh
rm -rf dist/trailer/save
XFTL_VIDEO=$PWD/dist/trailer XFTL_VIDEO_SIZE=1920x1080 make run SAVE_DIR=dist/trailer/save
```

This records into `dist/trailer/`, in a 1920x1080 window. It needs the
Chonkestrel mod enabled, and `ffmpeg` (`brew install ffmpeg`).

- `XFTL_VIDEO=<directory>` (or `-Dxftl.video=<directory>`): the directory to
  record into. The video's named after the time it was recorded, such as
  `dist/trailer/trailer-20261024-173718.mp4`. It skips the main menu to
  start with the default ship (the Chonkestrel), and gives it a new ship
  for each fight.
- `XFTL_VIDEO_SIZE=<width>x<height>` (or `-Dxftl.video-size`): the window
  size.

The trailer goes in `dist/trailer/`, to watch before putting it on the
site, with a poster (below) of the same name.

Every frame advances the game by exactly a thirtieth of a second, however
long it really took to draw and record, so the video plays smoothly at 30
frames a second. The frames are piped straight into `ffmpeg`, which encodes
an H.264 MP4. Its log goes next to the video while it's recording.

To make a poster for the site (the `.jpg` next to the video), take a frame
from the middle of it:

```sh
ffmpeg -ss 10 -i dist/trailer/trailer-20261024-173718.mp4 -frames:v 1 -q:v 3 dist/trailer/trailer-20261024-173718.jpg
```

## What it records

The trailer recorder records the release trailer, 96 seconds long, into
`dist/trailer/trailer-<time>.mp4` (see `devutil/Trailer.kt`), with a screenshot of each fight next to it
(`trailer-<time>-fight-01.png` and so on, four seconds into it). Rather than
one battle, it's the first six seconds of sixteen fights, each in a new
sector. The hazards build up from each of XFTL's own nebulas on its own,
through every pair of hazards (extreme), every three (catastrophic), to all
four at once (apocalyptic, each with a different nebula), with every kind of
nebula along the way (see [extreme-hazards.md](../game/extreme-hazards.md)),
and a different big ship in each fight: every race's Type A, in the
hangar's order, then the Type Bs, as far as they go (see
[race-ships.md](../game/race-ships.md)):

| # | Hazards | Against | The player's ship | Upgrades it brings (the ships after have them too) |
|---|---------|---------|-------------------|----------------------------------------------------|
| 1 | Radiation nebula | Engi scout, Rebel fighter | Chonkestrel (`PLAYER_SHIP_CHONKESTREL`) | Its first upgrades, three more crew, a drones system with a twin combat drone, its first doubles (the Ion Stunner's and the Stun Bomb's) |
| 2 | Mirage nebula | Mantis fighter, Zoltan fighter | Engi A (`PLAYER_SHIP_XFTL_ENGI`) | Hacking |
| 3 | Dark nebula | Long Slug ship, Rockman scout | Zoltan A (`PLAYER_SHIP_XFTL_ZOLTAN`) | Doubles in half its slots (the Chain Burst Laser's, the Laser Charger's and the stunners'), cloaking |
| 4 | Asteroids + sun | Wide Engi bomber, Crystal scout | Mantis A (`PLAYER_SHIP_XFTL_MANTIS`) | Doubles in most slots, half of them the Advanced Edition's (the flak, the Ion Charger, the stunners), a mixed combat and beam drone and a twin defence drone |
| 5 | Nebula + asteroids | Long Mantis bomber, long Rebel cruiser | Slug A (`PLAYER_SHIP_XFTL_SLUG`) | Mind control, a teleporter with the Reconstructive Teleport, a Zoltan shield, cloaking 2 |
| 6 | Asteroids + pulsar | Wide Rockman assault ship, Lanius scout | Rockman A (`PLAYER_SHIP_XFTL_ROCK`) | A second drones system: a mixed wing (two combat drones and a beam drone), a twin defence drone, a mixed raid (a boarding drone and an Ion Intruder) and a twin overcharger |
| 7 | Ion storm + sun | Long Slug cruiser, Federation scout, auto-ship | Federation A (`PLAYER_SHIP_XFTL_FED`) | The first triples (the stunners' among them), the Swarm Missiles' and the Chain Burst Laser's doubles, cloaking 3 |
| 8 | Sun + pulsar | Wide Zoltan bomber, long Rockman fighter | Stealth A (`PLAYER_SHIP_XFTL_STEALTH`) | Two Zoltan shields |
| 9 | Mirage nebula + pulsar | A wide hybrid, a long Mantis scout | Lanius A (`PLAYER_SHIP_XFTL_LANIUS`) | A second hacking system, cloaking 4 |
| 10 | Asteroids + sun + pulsar | Two long hybrids | Crystal A (`PLAYER_SHIP_XFTL_CRYSTAL`) | Every system maxed out (but the cloaking) |
| 11 | Radiation nebula + asteroids + sun | A wide hybrid and another | Chonk-Tail (`PLAYER_SHIP_CHONKESTREL_2`) | Triples in half its slots, the flak's and the Ion Charger's doubles, cloaking 5 |
| 12 | Dark nebula + asteroids + pulsar | A wide and a long hybrid, with doubles | Engi B (`PLAYER_SHIP_XFTL_ENGI_2`) | Three Zoltan shields, every other drone mixed (Combat II with beam and fire drones) |
| 13 | Nebula + sun + pulsar | Two long hybrids and another, with doubles | Zoltan B (`PLAYER_SHIP_XFTL_ZOLTAN_2`) | Triples in most slots, cloaking 6 (the most), a mixed defence screen (an anti-combat drone, an overcharger and a Defence II), a triple combat drone, a mixed bank of a defence drone and an overcharger, and a twin anti-combat drone |
| 14 | Ion storm + all three | Three long hybrids, with doubles | Mantis B (`PLAYER_SHIP_XFTL_MANTIS_2`) | Triples in every slot, half of them the stunners' |
| 15 | Dark nebula + all three | A wide and a long hybrid, with triples | Slug B (`PLAYER_SHIP_XFTL_SLUG_2`) | |
| 16 | Radiation nebula + all three | Three long hybrids, with triples | Rockman B (`PLAYER_SHIP_XFTL_ROCK_2`) | A triple raid of Ion Intruders, a mixed crew (a repair drone and an anti-personnel drone), a mixed wing (two beam drones and a fire drone) and a triple combat drone |

Half the weapons are the Advanced Edition's doubles and triples (see
[weapon-sizes.md](../game/weapon-sizes.md)), and the drones are twins,
triples and, half of them, mixed drones (see
[drone-sizes.md](../game/drone-sizes.md)), launched as each fight starts,
so their copies spread out over the enemy ships and round the orbit; the
long and wide hybrids' bulwarks stand guard in their holds, seen with
their rooms. Each fight's ship is new, as a new game starts it (not with
debug mode's loadout): its own crew, systems, weapons and augments, and
every fight's upgrades so far on top of them, as the ships before it had
them by then, so the first ship is a modest one and the last is fully armed
with triples. The upgrades are listed for the Chonkestrel: four weapons to
a weapons system and three drones to a drones system, taken round again for
a ship with more slots (the Rockman ships' third weapons system); a system
there's no place for (or that's on the ship already) is left out, as are
the crew past the ship's most, and on the Lanius A, which has no
oxygen, anyone but Lanius. The old ship goes, with its crew, boarders,
drones and projectiles (see `InGameState.debugReplacePlayerShip`). The
cloaking grows a level every other fight, from the third to the
thirteenth, to its sixth and last, but it never cloaks. The hybrids are
random, and printed in the log with everyone's weapons, as is each fight's
ship and its own crew. The ships in each fight fit on the screen as in the
game (see `FightPlan`): a wide one only comes with one other ship. The
enemy ships' rooms and crew are shown even in a nebula, they all have the
Zoltan Shield Bypass, and those with teleporters board the player's ship a
second and a half into the fight. Their cloaks take two and a half seconds
to get ready, so boarders can get aboard first.

The crew are put at their stations as each fight starts: one at each
system that can be manned (the Lanius at the engines, as they'd suffocate
everyone in the medbay), a boarding party of up to four in the teleporter,
if the ship has one by then (the Mantis, Rockmen and Crystals first), who
board an enemy a second in, and the rest in the medbay, to meet the
enemies' boarders. As each fight starts, everyone's weapons are
most of the way charged, so they fire in the few seconds it's shown. Where
the reactor's short (in an ion storm), the weapons take the power from the
mind control, hacking, teleporter and cloaking systems first, then the
medbay and shields. The dark nebula's drones stay down, as they would. It
plays in a save directory of its own (`dist/trailer/save`), emptied first,
so it always starts a new game.

# Allies: mercenaries and bribed wingmen

Ships can fight on the player's side (`Opponent.ally`), in the windows on
the right like the enemy's, but green, and labelled as an ally
(`xftl_relation_ally`). There are two ways to get one, and neither lasts
beyond the fight:

- **A turncoat.** Once in a fight, an enemy wingman that's been hurt (down
  to 60% of its hull, `TURNCOAT_HULL`) may offer to turn on its leader for
  scrap, half the time (`TURNCOAT_CHANCE`), as a ship offers to surrender
  (`InGameState.offerTurncoat`): an event, `XFTL_TURNCOAT`, for 30 scrap
  in the first sector and 15% more each sector after (`xftlScale="sector"`
  on its `item_modify`, see `Event.sectorPriceFactor`: about 98 by the
  sixteenth; the choice shows the price, `\1`), whose `<xftlTurncoat/>` choice, paid, makes it an ally
  (`turncoatAccepted`). Only a wingman can (not the main enemy ship or a
  boss), with a crew (not an automated ship), that isn't running, and while
  neither side's boarders are aboard the other (`canTurncoat`).

  It may offer as the fight starts too, before it's been hurt, once the
  event that started the fight is closed (`offerEarlyTurncoats`): 12% for
  each wingman (`EARLY_TURNCOAT_CHANCE`), for twice as much
  (`XFTL_TURNCOAT_EARLY`: 60 in the first sector, going up the same way), and only one at the
  start of a fight.

  Each kind of ship has its own offers (`XFTL_TURNCOAT_<KIND>` and
  `XFTL_TURNCOAT_EARLY_<KIND>`, see `InGameState.turncoatEventName`;
  the general ones for any other), with its own ways of getting it for
  less: none for a big ship, as that would be a discount on every fight.

  | Kind | Ways |
  |---|---|
  | Pirates | (Mantis) haggle it to half; or pay in missiles, or drone parts |
  | Slugs | (Slug) half; (Sensors) call their bluff: free, but a third of the time they cut the channel |
  | Rebels (act 1) | (Human) an amnesty: half; (Hacking) a forged recall: free, or found out a third of the time; or pay in drone parts |
  | Engi | (Engi) half; or pay in drone parts |
  | Mantis | (Mantis) an honour challenge: free, or a third of the time they win, and take the full price |
  | Zoltan, Crystal, Rockmen | their own race aboard: half |
  | Deserters | (Human) "join us": half; (Sensors), as the Slugs' |
  | Anyone else | (Hacking) and (Sensors), as above |

  Both chances depend on the wingman's kind (`InGameState.kindOf`, by its
  ship spec's and blueprint's names; `turncoatWillingness`): never anyone
  the Chorus holds (CONCORD's ships, the joined and hybrid ships, and the
  Rebels in act 2, whose fleet CONCORD runs); the Rebels in act 1 0.4
  times, the Zoltan 0.6, the Crystal 0.7, the Mantis, Engi and Rockmen 0.8;
  the Slugs 1.3, deserters 1.5 and pirates 1.6 times.

- **A mercenary.** An event's `<xftlMercenary ship="..."/>` hires the ship
  spec it names for the next fight (`InGameState.hireMercenary`, saved
  with the game): it turns up with the next fight's enemy ships (not a
  boss's), in a window of its own, and if they'd have filled all three, it
  ties one of them up (one fewer comes). A second one hired before then
  replaces the first. If it's still fighting when the enemy ships are all
  dealt with (not destroyed, and its crew not lost), it takes its cut:
  half the fight's scrap, fuel, missiles and drone parts (rounded down for
  it), but none of the items (`FleetRewards.mercenaryCut`,
  `MERCENARY_SHARE`), said in the rewards window, which the rewards always
  go through with one about (`InGameState.isMercenaryFighting`). A ship's
  event that does more than give resources (a choice, say) is shown
  whole, uncut. A bribed wingman takes nothing: it's saving itself. The events: the Mantis guild's sell-swords in the
  civilian sectors (`XFTL_CIV_SELLSWORDS`, 30 scrap, or haggle) and a
  pirate in the pirate sectors (`XFTL_PIRATE_SELLSWORD`, 20 scrap, and she
  might take it and run; with a Mantis aboard to remind her of the guild,
  10, and she stays).

  Some events hire one, or remember who's been hired before (see
  [events.md](events.md#remembering-what-the-player-did)): the Mantis guild
  hall (`XFTL_MANTIS_GUILD_HALL`) hires its blades for 40 scrap, or for
  nothing once the guild's sell-swords have fought for the player (its
  "(Guild Friend)" option); the swindler (`XFTL_PIRATE_SWINDLER`) promises
  to fight beside the player for 30, and the pirate who ran with the scrap
  earlier can be made to pay it back. The Rebels' traitor hunt
  (`XFTL_REBEL_TRAITOR_HUNT`) remembers the turncoats (`XFTL_TURNCOATS`):
  one the player once paid passes on the patrols' routes (the map), and
  after three, a reward as well.

## How they fight

Each ship has a side (`InGameState.sideOf`): the player's (the player, and
its allies), the enemy's (the hostile ships), or neither (a ship that's
surrendered, made peace or lost its crew). `isEnemyOf`, `getEnemyOf` and
`getOpponentShips` go by it, so the weapons, drones, boarders, hacking and
mind control of every ship work on either side as they do for the player
and the enemy. An ally's AI (`ShipAI`) fights the player's enemy (the main
one while it's fighting); an enemy ship's picks the player, or now and then
(35%) one of its allies, and keeps to it for ten seconds.

An ally isn't hostile, so it gives no rewards, can't be targeted by the
player, and is never the main ship. If its crew are all killed, it's out of
the fight (a wreck, which gives nothing). Once no ship's fighting the
player, its allies jump away (`InGameState.releaseAllies`).

## Surrendering

Every ship's kind changes when it surrenders too (`surrenderWillingness`):
the hull it offers to surrender at (its ship spec's, as vanilla's) is
multiplied by it, up to two thirds of its hull (see `ShipGenerator`). The
Chorus never surrenders; the Rebels and the proud Mantis at half the hull,
the Rockmen 0.7, the Zoltan and Crystal 0.8; the practical Engi 1.2, the
Slugs 1.3, deserters and pirates 1.5 times. A surrender that moves a story
on (a quest's, as the Engi ship's) is left as it is, as it has to happen.

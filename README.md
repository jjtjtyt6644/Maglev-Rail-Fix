<p align="center"><img src="logo.png" width="96" alt="Maglev Rails Fix"></p>

<h1 align="center">Maglev Rails Fix</h1>

<p align="center"><b>Makes Alex's Caves magnetic levitation rails work with minecarts on NeoForge 1.21.1.</b><br>
Tiny client-side fix - no blocks, no items, no config.</p>

---

## The bug

In **Alex's Caves** for 1.21.1, riding a minecart on **magnetic levitation rails** is broken:

- the cart **doesn't float or move on your screen** - it looks frozen while you ride
- when you get off you're **launched** somewhere else, and the cart **stays behind** where it froze

### Why it happens

Alex's Caves cancels the whole minecart tick while a cart is over a levitation rail - on the client too. That skips the step where your game moves the cart towards the position the server sent, so on your screen the cart stops while the server keeps moving it. When you dismount, you snap to the real position.

### The fix

On the client, when a cart's tick was cancelled but it still had a pending move from the server, Maglev Rails Fix applies that move. Carts glide along the levitation rails smoothly and you get off where you actually are. Nothing else is changed.

## Install

| | |
|---|---|
| Minecraft | 1.21.1 |
| Loader | NeoForge 21.1+ |
| Needs | Alex's Caves 2.0+ (the mod does nothing without it) |
| Client | **required** (the fix runs on your game) |
| Server | optional - harmless if installed |

1. Download the jar from [Releases](https://github.com/jjtjtyt6644/Maglev-Rail-Fix/releases) (or Modrinth).
2. Put it in your `mods` folder next to Alex's Caves.

## Looking for maglev trains?

This mod **only fixes the Alex's Caves levitation rails**. If you want fast floating maglev **trains**, stations, a builder and autopilot for Create, that's a separate mod: **[Maglev Rail](https://github.com/jjtjtyt6644/Maglev-Rail)**. The two work fine together.

## Building

```
./gradlew build
```
Needs Java 21. The jar ends up in `build/libs/`.

## License

MIT - see [LICENSE](LICENSE).

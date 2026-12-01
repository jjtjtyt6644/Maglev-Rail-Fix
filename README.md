<p align="center">
  <img src="logo.png" width="160" alt="Maglev Rail Fix logo">
</p>

<h1 align="center">Maglev Rail Fix</h1>

<p align="center">
  Makes <b>Alex's Caves</b> magnetic levitation rails work again on <b>NeoForge 1.21.1</b>.<br>
  Your minecart floats and glides like it should, and you stop getting flung when you get off.
</p>

<p align="center">
  <img alt="Minecraft" src="https://img.shields.io/badge/Minecraft-1.21.1-62b47a">
  <img alt="Loader" src="https://img.shields.io/badge/NeoForge-21.1.x-e8792b">
  <img alt="Side" src="https://img.shields.io/badge/side-client-3fa9ff">
  <img alt="License" src="https://img.shields.io/badge/license-MIT-lightgrey">
</p>

---

## The problem

With Alex's Caves 2.0.10 on NeoForge 1.21.1, riding a minecart on a **Magnetic Levitation Rail** is broken:

- 🛑 The minecart **doesn't float** or move on your screen, it just sits there.
- 🚀 When you **get off**, you suddenly get **launched** somewhere else.
- 👻 The minecart **stays behind** where it froze.

## Why it happens

Alex's Caves takes over the minecart's tick while it's above a maglev rail, so it can do its own floating movement. It also cancels the tick **on the client**, and that tick is where the client moves the cart toward the positions the server keeps sending.

So the **server** moves the cart (and you) along the rail properly, but your **game never shows it**. When you dismount, the game puts you at your real position, which looks like being launched, and the frozen cart you were looking at is just a ghost of where it stopped updating.

## The fix

On the client, after each minecart tick, this mod checks whether the server-sent movement step was skipped. If it was, the mod applies that step itself. That's it:

- Only kicks in when that movement step was actually skipped, so normal minecarts behave like vanilla.
- No config, no new blocks or items, nothing saved to your world.
- Safe to add or remove at any time.

## Install

1. Install **NeoForge 1.21.1** and **Alex's Caves** (plus Citadel) as usual.
2. Download `maglevfix-1.21.1-x.x.x.jar` from the [Releases](../../releases/latest) page.
3. Drop it into your `mods` folder.
4. Launch the game and ride the rails. 🎢

> Only the game client needs it. On a multiplayer server, each player who rides maglev rails should have it installed. The server doesn't need it, but it does no harm there.

## Compatibility

| | |
|---|---|
| Minecraft | 1.21.1 |
| Loader | NeoForge 21.1.x |
| Tested with | Alex's Caves 2.0.10 |
| Needs Alex's Caves? | It's only useful with it, but won't crash without it |

## Building from source

```bash
git clone https://github.com/jjtjtyt6644/Maglev-Rail-Fix.git
cd Maglev-Rail-Fix
./gradlew build
```

Needs Java 21. The jar ends up in `build/libs/`.

## Credits

- **Alex's Caves** by AlexModGuy and team. This is an unofficial fix and isn't affiliated with them. If the bug gets fixed upstream, you won't need this mod anymore.

## License

[MIT](LICENSE)

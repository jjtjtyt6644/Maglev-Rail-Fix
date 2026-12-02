# Maglev Rails Fix

**Makes Alex's Caves magnetic levitation rails work with minecarts on NeoForge 1.21.1.**

## The problem

In Alex's Caves 1.21.1, riding a minecart on magnetic levitation rails is broken: the cart looks frozen on your screen while you ride, and when you get off you're launched somewhere else while the cart stays behind.

## The fix

Alex's Caves cancels the minecart's whole tick on levitation rails - on the client too - so your game never moves the cart towards where the server says it is. Maglev Rails Fix applies that missing move. Carts glide along levitation rails smoothly and you get off exactly where you are.

- Tiny and focused: no blocks, no items, no config
- Client-side fix (harmless on servers)
- Changes nothing else about Alex's Caves

## Requirements

- Minecraft 1.21.1, NeoForge 21.1+
- Alex's Caves 2.0+

## Want maglev trains?

This mod only fixes the levitation rails. For fast floating maglev **trains** for Create - one-click lines, stations, autopilot, a phone journey planner and departure boards - see **Maglev Rail**. The two work together.

---
Source and issues: https://github.com/jjtjtyt6644/Maglev-Rail-Fix

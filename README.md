# Market Stalls

A single placeable Market Stall block for Minecraft 1.21.1 (NeoForge). Right-click
to open a trade screen — no villager required. The block *is* the merchant.

## Currencies

Trades accept four currencies in parallel:

| Currency      | Multiplier vs. emerald cost |
|---------------|-----------------------------|
| Emerald       | 1x (base)                   |
| Diamond       | 2x                          |
| Oak log       | 8x                          |
| Spruce log    | 8x                          |

Premium-tier items (e.g. `create:blaze_burner`) accept emeralds only.

## Catalog coverage

Trades cover the full vanilla + Create + Farmer's Delight + Immersive
Engineering + TFMG resource catalog, organised into the eight historical
stall categories (Food Cart, Lumber Cart, Hardware, Mason's, Botanist's,
Apothecary, Cartographer Plus, Curiosities).

## Crafting

`PPP / PCP / LLL` shaped recipe — 5 planks, 1 chest, 3 logs.

## Build

```sh
./gradlew build
```

Output jar: `build/libs/marketstalls-neoforge-1.21.1-<version>.jar`

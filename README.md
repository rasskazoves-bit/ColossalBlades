# Colossal Blades

A Minecraft Forge **1.21.11** mod adding a craftable two-handed greatsword.

## Features
- Greatsword, hilt and blade components.
- Greatsword entity attacks are server-side checked against a 3-block distance.
- Greatsword uses a custom damage type tagged with `bypasses_shield`.
- Hold right-click to raise the blade. A frontal hit during the first 8 ticks is parried.
- GitHub Actions workflow builds the mod on pushes and pull requests (JDK 21, Gradle 9.6).

## Recipes

The greatsword can now be crafted **only from iron**:
- Hilt: 3 sticks + 2 iron ingots.
- Blade: 3 iron ingots.
- Combine one iron hilt and one iron blade in the crafting grid to make the greatsword.

No recipes for wood, diamond, copper, netherite or cobblestone components are included.

## Build
Requires JDK 21 and Gradle 9.6 installed:

```bash
gradle build
```

The mod jar is produced in `build/libs/`. GitHub Actions uploads the jar as a workflow artifact after a successful build.

## Current implementation notes
- The sword currently uses iron-tier attributes.
- The 3-block distance is enforced by the server attack handler; vanilla targeting still determines which entity the client can select.
- The parry window is 8 ticks and checks that the attacker is in front of the player.
- Item textures are included in `assets/colossalblades/textures/item/`.

# Colossal Blades

A Minecraft Forge **1.21.1** mod adding a craftable two-handed greatsword.

## Features
- Greatsword, hilt and blade components.
- Greatsword entity attacks are server-side checked against a 3-block distance.
- Greatsword uses a custom damage type tagged with `bypasses_shield`.
- Hold right-click to raise the blade. A frontal hit during the first 8 ticks is parried.
- GitHub Actions workflow builds the mod on pushes and pull requests (JDK 21, Gradle 8.8).

## Recipes

The hilt uses **3 sticks + 2 of one matching material**. The blade uses **3 of one matching material**. Six separate recipes are supplied for each component:

- Oak planks
- Diamond
- Iron ingots
- Copper ingots
- Netherite ingots
- Cobblestone

Combine one hilt and one blade in the crafting grid to make the greatsword.

## Build
Requires JDK 21 and Gradle 8.8 installed:

```bash
gradle build
```

The mod jar is produced in `build/libs/`. GitHub Actions uploads the jar as a workflow artifact after a successful build.

## Current implementation notes
- The sword currently uses iron-tier attributes regardless of crafting material.
- The 3-block distance is enforced by the server attack handler; vanilla targeting still determines which entity the client can select.
- The parry window is 8 ticks and checks that the attacker is in front of the player.
- Item model JSON files are present, but custom PNG textures have not yet been created; Minecraft will show missing-texture graphics until those assets are added.
- This is the initial source drop; check the Actions tab for the first compile result.

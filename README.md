# Colossal Blades

A Minecraft Forge **1.21.1** mod adding a craftable iron greatsword.

## Features
- Greatsword, hilt and blade components.
- Greatsword attacks are handled server-side with a maximum reach of 3 blocks.
- The custom damage type is tagged to bypass shields.
- Hold right-click to raise the blade. A frontal hit during the first 8 ticks is parried.
- Iron-only crafting recipes for the hilt, blade and greatsword.

## Recipes
- Hilt: 3 sticks + 2 iron ingots.
- Blade: 3 iron ingots in a horizontal row.
- Greatsword: blade above hilt in the crafting grid.

## Build
Requires JDK 21. Run `gradle build`; the mod JAR is created in `build/libs/`.
GitHub Actions uploads the JAR as an artifact after a successful build.

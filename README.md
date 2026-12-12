# Colossal Blades

Minecraft Forge 1.21.1 mod adding a craftable two-handed greatsword.

## Features
- Greatsword, hilt and blade components.
- Recipe supports oak planks, diamonds, iron/copper/netherite ingots and cobblestone.
- Greatsword uses a custom damage type tagged to bypass shields.
- Hold right-click to enter a short frontal parry stance. A successful parry cancels the incoming hit.
- Server-side entity-hit handling enforces a 3-block distance.

## Build
Requires JDK 21.

```bash
./gradlew build
```

The jar is produced in `build/libs/`.

## Notes
This is an initial implementation. The weapon currently uses the iron sword combat tier; material choice changes the crafting recipe, not weapon stats. The parry window is the first 8 ticks after raising the blade.

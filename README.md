# MagicWeapons

Fabric mod for Minecraft 1.21.11 (Java 21).

## Potion Blaster
- Crafting: `RBR` / ` N ` / `S S` (B = glass bottle, R = redstone, N = nether star, S = blaze rod).
- Right-click: opens the purple loading screen. Put one potion in the left slot and one redstone in the right slot, then close the menu to load the weapon.
- The loaded potion effect is stored on the weapon item itself. It remains loaded when the menu is closed, the item is moved, or the game is saved.
- Shift + right-click: fires the stored potion charge and consumes that charge. Potions elsewhere in the inventory are never used as ammunition.
- Includes a custom pixel-art icon and a cuboid item model with first-person display transforms.

Build in GitHub Actions with `gradle build --no-daemon` (Java 21).

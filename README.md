# MagicWeapons

Fabric mod for Minecraft 1.21.11 (Java 21).

## Potion Blaster
- Crafting: `RBR` / ` N ` / `S S` (B = glass bottle, R = redstone, N = nether star, S = blaze rod).
- Right-click: opens the purple loading screen. Put one potion in the left slot and one redstone in the right slot, then close the menu to load the weapon.
- The loaded potion effect is stored on the weapon item itself. It remains loaded when the menu is closed, the item is moved, or the game is saved.
- Shift + right-click: fires the stored potion charge and consumes that charge. Potions elsewhere in the inventory are never used as ammunition.
- Includes a custom pixel-art icon and a cuboid item model with first-person display transforms.

Build in GitHub Actions with `gradle build --no-daemon` (Java 21).

## Potion Blaster update

- The first successful loading consumes one potion and one redstone.
- The potion effect is saved on the weapon as item component data. Reopening the charging screen shows a locked preview of the saved potion and redstone; these are display copies, not duplicate inventory items.
- The loaded effect is retained after firing, so the first loaded potion can be fired repeatedly.
- Hold the blaster and press **Z** to toggle the spyglass-style scope. Use **[** and **]** to adjust zoom from 2x to 8x. These keys can be rebound in Options > Controls.
- Sneak + right-click fires. Right-click opens the charging screen.
\n\n## Weapon presentation update\n- Added vanilla arm swing on equip/use and firing for visible pull/recoil.\n- Added eased FOV push-in while the blaster charging screen is open, easing back when closed.\n- Refined held-item transforms and 3D cuboid silhouette.\n

## Управление Зельемётом
- ПКМ — выстрелить заряженным зельем.
- Shift + ПКМ — открыть меню зарядки.
- Пока Зельемёт находится в любой руке, обычная атака по существам отключена.
- Снаряд летит прямо как магический болт, оставляет фиолетовый след и применяет эффект зелья при прямом попадании; взрывающегося облака как у обычного взрывного зелья нет.

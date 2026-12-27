package ru.magicweapons;

import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventory;
import net.minecraft.inventory.SimpleInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;

public final class PotionBlasterScreenHandler extends ScreenHandler {
    private final Inventory inventory;
    private final ItemStack weaponStack;
    private final boolean preloaded;

    public PotionBlasterScreenHandler(int syncId, PlayerInventory playerInventory) {
        this(syncId, playerInventory, findWeapon(playerInventory), new SimpleInventory(2));
    }

    public PotionBlasterScreenHandler(int syncId, PlayerInventory playerInventory, ItemStack weaponStack) {
        this(syncId, playerInventory, weaponStack, new SimpleInventory(2));
    }

    private PotionBlasterScreenHandler(int syncId, PlayerInventory playerInventory, ItemStack weaponStack, Inventory inventory) {
        super(MagicWeapons.POTION_BLASTER_SCREEN, syncId);
        this.inventory = inventory;
        this.weaponStack = weaponStack;
        checkSize(inventory, 2);
        boolean wasLoaded = weaponStack != null && weaponStack.contains(DataComponentTypes.POTION_CONTENTS);
        this.preloaded = wasLoaded;
        if (wasLoaded) {
            ItemStack savedPotion = Items.SPLASH_POTION.getDefaultStack();
            savedPotion.set(DataComponentTypes.POTION_CONTENTS, weaponStack.get(DataComponentTypes.POTION_CONTENTS));
            inventory.setStack(0, savedPotion);
            inventory.setStack(1, new ItemStack(Items.REDSTONE));
        }
        inventory.onOpen(playerInventory.player);

        addSlot(new Slot(inventory, 0, 52, 76) {
            @Override public boolean canInsert(ItemStack stack) {
                return stack.isOf(Items.POTION) || stack.isOf(Items.SPLASH_POTION) || stack.isOf(Items.LINGERING_POTION);
            }
            @Override public int getMaxItemCount() { return 1; }
            @Override public boolean canTakeItems(PlayerEntity player) { return !wasLoaded; }
        });
        addSlot(new Slot(inventory, 1, 112, 76) {
            @Override public boolean canInsert(ItemStack stack) { return stack.isOf(Items.REDSTONE); }
            @Override public int getMaxItemCount() { return 1; }
            @Override public boolean canTakeItems(PlayerEntity player) { return !wasLoaded; }
        });
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 9; col++) addSlot(new Slot(playerInventory, col + row * 9 + 9, 26 + col * 18, 145 + row * 18));
        }
        for (int col = 0; col < 9; col++) addSlot(new Slot(playerInventory, col, 26 + col * 18, 203));
    }

    private static ItemStack findWeapon(PlayerInventory inventory) {
        ItemStack main = inventory.player.getMainHandStack();
        if (main.isOf(MagicWeapons.POTION_BLASTER)) return main;
        ItemStack off = inventory.player.getOffHandStack();
        return off.isOf(MagicWeapons.POTION_BLASTER) ? off : main;
    }

    public ItemStack getWeaponStack() { return weaponStack; }
    public boolean isLoaded() { return weaponStack != null && weaponStack.contains(DataComponentTypes.POTION_CONTENTS); }

    @Override public boolean canUse(PlayerEntity player) { return inventory.canPlayerUse(player); }

    @Override
    public ItemStack quickMove(PlayerEntity player, int index) {
        ItemStack empty = ItemStack.EMPTY;
        if (index < 0 || index >= slots.size()) return empty;
        if (preloaded && index < 2) return empty;
        Slot slot = slots.get(index);
        if (!slot.hasStack()) return empty;
        ItemStack original = slot.getStack();
        ItemStack copy = original.copy();
        if (index < 2) {
            if (!insertItem(original, 2, slots.size(), true)) return empty;
        } else if (slot.getStack().isOf(Items.REDSTONE) || slot.getStack().isOf(Items.POTION)
                || slot.getStack().isOf(Items.SPLASH_POTION) || slot.getStack().isOf(Items.LINGERING_POTION)) {
            if (!insertItem(original, 0, 2, false)) return empty;
        } else return empty;
        if (original.isEmpty()) slot.setStack(ItemStack.EMPTY); else slot.markDirty();
        return copy;
    }

    @Override
    public void onClosed(PlayerEntity player) {
        super.onClosed(player);
        if (!player.getEntityWorld().isClient()) {
            ItemStack potion = inventory.getStack(0);
            ItemStack redstone = inventory.getStack(1);
            // The first successful load consumes one potion and one redstone.
            // Once loaded, both are represented by persistent weapon data and are shown
            // in the GUI every time it is reopened. Firing does not erase the stored charge.
            if (weaponStack != null && weaponStack.isOf(MagicWeapons.POTION_BLASTER)
                    && !weaponStack.contains(DataComponentTypes.POTION_CONTENTS)
                    && !potion.isEmpty() && !redstone.isEmpty()) {
                var contents = potion.get(DataComponentTypes.POTION_CONTENTS);
                if (contents != null) {
                    weaponStack.set(DataComponentTypes.POTION_CONTENTS, contents);
                    potion.decrement(1);
                    redstone.decrement(1);
                }
            }
            if (!preloaded) {
                for (int i = 0; i < inventory.size(); i++) {
                    ItemStack stack = inventory.removeStack(i);
                    if (!stack.isEmpty() && !player.getInventory().insertStack(stack)) player.dropItem(stack, false);
                }
            } else {
                inventory.clear(); // These are display copies; the real charge stays on the weapon.
            }
        }
        inventory.onClose(player);
    }
}

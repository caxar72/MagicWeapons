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

    // Required by the registered ScreenHandlerType.
    public PotionBlasterScreenHandler(int syncId, PlayerInventory playerInventory) {
        this(syncId, playerInventory, new SimpleInventory(2), ItemStack.EMPTY);
    }

    public PotionBlasterScreenHandler(int syncId, PlayerInventory playerInventory, ItemStack weaponStack) {
        this(syncId, playerInventory, new SimpleInventory(2), weaponStack);
    }

    private PotionBlasterScreenHandler(int syncId, PlayerInventory playerInventory, Inventory inventory, ItemStack weaponStack) {
        super(MagicWeapons.POTION_BLASTER_SCREEN, syncId);
        checkSize(inventory, 2);
        this.inventory = inventory;
        this.weaponStack = weaponStack;
        inventory.onOpen(playerInventory.player);

        addSlot(new Slot(inventory, 0, 62, 35) {
            @Override
            public boolean canInsert(ItemStack stack) {
                return stack.isOf(Items.POTION) || stack.isOf(Items.SPLASH_POTION) || stack.isOf(Items.LINGERING_POTION);
            }
            @Override public int getMaxItemCount() { return 1; }
        });
        addSlot(new Slot(inventory, 1, 98, 35) {
            @Override public boolean canInsert(ItemStack stack) { return stack.isOf(Items.REDSTONE); }
            @Override public int getMaxItemCount() { return 1; }
        });

        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 9; col++) {
                addSlot(new Slot(playerInventory, col + row * 9 + 9, 8 + col * 18, 84 + row * 18));
            }
        }
        for (int col = 0; col < 9; col++) {
            addSlot(new Slot(playerInventory, col, 8 + col * 18, 142));
        }
    }

    @Override
    public boolean canUse(PlayerEntity player) {
        return inventory.canPlayerUse(player);
    }

    @Override
    public ItemStack quickMove(PlayerEntity player, int index) {
        ItemStack empty = ItemStack.EMPTY;
        if (index < 0 || index >= slots.size()) return empty;
        Slot slot = slots.get(index);
        if (!slot.hasStack()) return empty;
        ItemStack original = slot.getStack();
        ItemStack copy = original.copy();
        if (index < 2) {
            if (!insertItem(original, 2, slots.size(), true)) return empty;
        } else if (!insertItem(original, 0, 2, false)) {
            return empty;
        }
        if (original.isEmpty()) slot.setStack(ItemStack.EMPTY); else slot.markDirty();
        return copy;
    }

    @Override
    public void onClosed(PlayerEntity player) {
        super.onClosed(player);
        if (!player.getEntityWorld().isClient()) {
            ItemStack potion = inventory.getStack(0);
            ItemStack redstone = inventory.getStack(1);
            boolean validPotion = !potion.isEmpty() && (potion.isOf(Items.POTION)
                    || potion.isOf(Items.SPLASH_POTION) || potion.isOf(Items.LINGERING_POTION));

            // Loading consumes one potion and one redstone and stores the potion effect on the blaster.
            if (validPotion && !redstone.isEmpty() && redstone.isOf(Items.REDSTONE)
                    && !weaponStack.isEmpty() && weaponStack.isOf(MagicWeapons.POTION_BLASTER)) {
                if (potion.contains(DataComponentTypes.POTION_CONTENTS)) {
                    weaponStack.set(DataComponentTypes.POTION_CONTENTS, potion.get(DataComponentTypes.POTION_CONTENTS));
                    potion.decrement(1);
                    redstone.decrement(1);
                }
            }

            // Anything not used for a successful charge is returned to the player.
            for (int i = 0; i < inventory.size(); i++) {
                ItemStack stack = inventory.removeStack(i);
                if (!stack.isEmpty() && !player.getInventory().insertStack(stack)) player.dropItem(stack, false);
            }
        }
        inventory.onClose(player);
    }
}

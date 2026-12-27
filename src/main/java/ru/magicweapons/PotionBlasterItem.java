package ru.magicweapons;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.thrown.PotionEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.screen.SimpleNamedScreenHandlerFactory;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;

public final class PotionBlasterItem extends Item {
    public PotionBlasterItem(Settings settings) { super(settings); }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack held = user.getStackInHand(hand);
        if (world.isClient) return TypedActionResult.success(held);

        // Shift + right click fires using a potion and redstone from the player's inventory.
        if (user.isSneaking()) {
            int potionSlot = findPotion(user);
            int redstoneSlot = findRedstone(user);
            if (potionSlot < 0 || redstoneSlot < 0) {
                user.sendMessage(Text.translatable("message.magicweapons.need_ammo"), true);
                return TypedActionResult.fail(held);
            }
            ItemStack potion = user.getInventory().removeStack(potionSlot, 1);
            user.getInventory().removeStack(redstoneSlot, 1);
            ItemStack projectileStack = Items.SPLASH_POTION.getDefaultStack();
            if (potion.contains(DataComponentTypes.POTION_CONTENTS)) {
                projectileStack.set(DataComponentTypes.POTION_CONTENTS, potion.get(DataComponentTypes.POTION_CONTENTS));
            }
            PotionEntity projectile = new PotionEntity(world, user);
            projectile.setItem(projectileStack);
            projectile.setVelocity(user, user.getPitch(), user.getYaw(), 0.0F, 1.45F, 1.0F);
            world.spawnEntity(projectile);
            world.playSound(null, user.getX(), user.getY(), user.getZ(), SoundEvents.ENTITY_WITCH_THROW,
                    SoundCategory.PLAYERS, 1.0F, 0.85F + world.random.nextFloat() * 0.2F);
            user.getItemCooldownManager().set(this, 12);
            return TypedActionResult.success(held);
        }

        user.openHandledScreen(new SimpleNamedScreenHandlerFactory(
                (syncId, inventory, player) -> new PotionBlasterScreenHandler(syncId, inventory),
                Text.translatable("screen.magicweapons.potion_blaster")));
        return TypedActionResult.success(held);
    }

    private static int findPotion(PlayerEntity player) {
        for (int i = 0; i < player.getInventory().size(); i++) {
            ItemStack stack = player.getInventory().getStack(i);
            if (stack.isOf(Items.POTION) || stack.isOf(Items.SPLASH_POTION) || stack.isOf(Items.LINGERING_POTION)) return i;
        }
        return -1;
    }

    private static int findRedstone(PlayerEntity player) {
        for (int i = 0; i < player.getInventory().size(); i++) {
            if (player.getInventory().getStack(i).isOf(Items.REDSTONE)) return i;
        }
        return -1;
    }
}

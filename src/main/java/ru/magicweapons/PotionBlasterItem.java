package ru.magicweapons;

import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.SimpleNamedScreenHandlerFactory;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.world.World;

public final class PotionBlasterItem extends Item {
    public PotionBlasterItem(Settings settings) { super(settings); }

    @Override
    public ActionResult use(World world, PlayerEntity user, Hand hand) {
        ItemStack weapon = user.getStackInHand(hand);
        if (!user.isSneaking()) {
            // Normal right-click fires; sneak + right-click opens the loading panel.
            user.swingHand(hand);
            if (world.isClient()) return ActionResult.SUCCESS;
            var contents = weapon.get(DataComponentTypes.POTION_CONTENTS);
            if (contents == null) {
                user.sendMessage(Text.translatable("message.magicweapons.not_loaded"), true);
                return ActionResult.FAIL;
            }
            // Build the projectile from a separate stack. Never pass the weapon stack
            // to the projectile and never decrement or remove its stored potion data.
            ItemStack projectileStack = Items.SPLASH_POTION.getDefaultStack();
            projectileStack.set(DataComponentTypes.POTION_CONTENTS, contents);
            PotionBoltEntity projectile = new PotionBoltEntity(world, user, projectileStack);
            projectile.setVelocity(user, user.getPitch(), user.getYaw(), 0.0F, 1.9F, 0.0F);
            projectile.setNoGravity(true);
            world.spawnEntity(projectile);
            // One stored potion charge is consumed by exactly one successful shot.
            weapon.remove(DataComponentTypes.POTION_CONTENTS);
            world.playSound(null, user.getX(), user.getY(), user.getZ(), SoundEvents.ENTITY_WITCH_THROW,
                    SoundCategory.PLAYERS, 1.0F, 0.9F + world.getRandom().nextFloat() * 0.2F);
            // Keep the loaded potion inside the blaster: the first charge is reusable.
            user.getItemCooldownManager().set(weapon, 12);
            return ActionResult.SUCCESS;
        }

        // Sneak + right-click opens the loading panel.
        user.swingHand(hand);
        if (world.isClient()) return ActionResult.SUCCESS;
        user.openHandledScreen(new SimpleNamedScreenHandlerFactory(
                (syncId, inventory, player) -> new PotionBlasterScreenHandler(syncId, inventory, weapon),
                Text.translatable("screen.magicweapons.potion_blaster")));
        return ActionResult.SUCCESS;
    }
}

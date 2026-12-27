package ru.magicweapons;

import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.thrown.SplashPotionEntity;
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
    public PotionBlasterItem(Settings settings) {
        super(settings);
    }

    @Override
    public ActionResult use(World world, PlayerEntity user, Hand hand) {
        ItemStack weapon = user.getStackInHand(hand);
        if (world.isClient()) return ActionResult.SUCCESS;

        // Shift + right click fires ONLY a potion already loaded into this weapon.
        if (user.isSneaking()) {
            if (!weapon.contains(DataComponentTypes.POTION_CONTENTS)) {
                user.sendMessage(Text.translatable("message.magicweapons.not_loaded"), true);
                return ActionResult.FAIL;
            }

            ItemStack projectileStack = Items.SPLASH_POTION.getDefaultStack();
            projectileStack.set(DataComponentTypes.POTION_CONTENTS,
                    weapon.get(DataComponentTypes.POTION_CONTENTS));

            SplashPotionEntity projectile = new SplashPotionEntity(world, user, projectileStack);
            projectile.setVelocity(user, user.getPitch(), user.getYaw(), 0.0F, 1.45F, 1.0F);
            world.spawnEntity(projectile);
            world.playSound(null, user.getX(), user.getY(), user.getZ(), SoundEvents.ENTITY_WITCH_THROW,
                    SoundCategory.PLAYERS, 1.0F, 0.85F + world.getRandom().nextFloat() * 0.2F);

            // A loaded potion is a single-use charge. Inventory potions are never used as ammunition.
            weapon.remove(DataComponentTypes.POTION_CONTENTS);
            user.getItemCooldownManager().set(weapon, 12);
            return ActionResult.SUCCESS;
        }

        user.openHandledScreen(new SimpleNamedScreenHandlerFactory(
                (syncId, inventory, player) -> new PotionBlasterScreenHandler(syncId, inventory, weapon),
                Text.translatable("screen.magicweapons.potion_blaster")));
        return ActionResult.SUCCESS;
    }
}

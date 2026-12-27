package ru.magicweapons;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.projectile.thrown.ThrownItemEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.Entity;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.world.World;

/** A fast, straight-flying potion bottle. Unlike a splash potion it does not burst on impact. */
public final class PotionBoltEntity extends ThrownItemEntity {
    public PotionBoltEntity(EntityType<? extends PotionBoltEntity> type, World world) {
        super(type, world);
    }

    public PotionBoltEntity(World world, net.minecraft.entity.LivingEntity owner, ItemStack potion) {
        super(MagicWeapons.POTION_BOLT, owner, world, potion);
    }

    @Override
    protected void onEntityHit(EntityHitResult hit) {
        super.onEntityHit(hit);
        Entity target = hit.getEntity();
        PotionContentsComponent contents = getStack().get(DataComponentTypes.POTION_CONTENTS);
        if (!getEntityWorld().isClient() && target instanceof LivingEntity living && contents != null) {
            contents.apply(living, 1.0F);
        }
    }

    @Override
    protected Item getDefaultItem() {
        return Items.SPLASH_POTION;
    }

    @Override
    public void tick() {
        super.tick();
        if (getEntityWorld().isClient()) {
            getEntityWorld().addParticle(ParticleTypes.WITCH, getX(), getY(), getZ(),
                    (random.nextDouble() - 0.5) * 0.025,
                    (random.nextDouble() - 0.5) * 0.025,
                    (random.nextDouble() - 0.5) * 0.025);
            if (age % 2 == 0) getEntityWorld().addParticle(ParticleTypes.END_ROD, getX(), getY(), getZ(), 0, 0, 0);
        }
    }
}

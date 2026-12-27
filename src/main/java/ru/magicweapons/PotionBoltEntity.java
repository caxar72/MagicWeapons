package ru.magicweapons;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.projectile.thrown.ThrownItemEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.world.World;

/** A fast, straight-flying potion bottle. Unlike a splash potion it does not burst on impact. */
public final class PotionBoltEntity extends ThrownItemEntity {
    public PotionBoltEntity(EntityType<? extends PotionBoltEntity> type, World world) {
        super(type, world);
    }

    public PotionBoltEntity(World world, LivingEntity owner, ItemStack potion) {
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

        // Spawn particles on the server so nearby clients receive them.
        if (getEntityWorld() instanceof ServerWorld serverWorld) {
            serverWorld.spawnParticles(
                    ParticleTypes.WITCH,
                    getX(), getY(), getZ(),
                    2,
                    0.0125, 0.0125, 0.0125,
                    0.01
            );

            if (age % 2 == 0) {
                serverWorld.spawnParticles(
                        ParticleTypes.END_ROD,
                        getX(), getY(), getZ(),
                        1,
                        0.01, 0.01, 0.01,
                        0.005
                );
            }
        }
    }
}

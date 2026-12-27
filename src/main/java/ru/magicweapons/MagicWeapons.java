package ru.magicweapons;

import net.fabricmc.api.ModInitializer;
import net.minecraft.item.Item;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.entity.EntityType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.resource.featuretoggle.FeatureFlags;
import net.minecraft.screen.ScreenHandlerType;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class MagicWeapons implements ModInitializer {
    public static final String MOD_ID = "magicweapons";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static final EntityType<PotionBoltEntity> POTION_BOLT = Registry.register(
            Registries.ENTITY_TYPE, Identifier.of(MOD_ID, "potion_bolt"),
            EntityType.Builder.<PotionBoltEntity>create(PotionBoltEntity::new, SpawnGroup.MISC)
                    .dimensions(0.25F, 0.25F).maxTrackingRange(64).trackingTickInterval(1)
                    .build(RegistryKey.of(RegistryKeys.ENTITY_TYPE, Identifier.of(MOD_ID, "potion_bolt"))));
    public static final Item POTION_BLASTER = registerItem("potion_blaster");
    public static final ScreenHandlerType<PotionBlasterScreenHandler> POTION_BLASTER_SCREEN =
            Registry.register(Registries.SCREEN_HANDLER, Identifier.of(MOD_ID, "potion_blaster"),
                    new ScreenHandlerType<>(PotionBlasterScreenHandler::new, FeatureFlags.VANILLA_FEATURES));

    private static Item registerItem(String name) {
        Identifier id = Identifier.of(MOD_ID, name);
        RegistryKey<Item> key = RegistryKey.of(RegistryKeys.ITEM, id);
        return Registry.register(Registries.ITEM, id,
                new PotionBlasterItem(new Item.Settings().registryKey(key).maxCount(1)));
    }

    @Override
    public void onInitialize() {
        LOGGER.info("Magic Weapons loaded: Potion Blaster ready.");
    }
}

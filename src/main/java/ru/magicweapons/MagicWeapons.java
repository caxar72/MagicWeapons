package ru.magicweapons;

import net.fabricmc.api.ModInitializer;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class MagicWeapons implements ModInitializer {
    public static final String MOD_ID = "magicweapons";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static final Item POTION_BLASTER = registerItem("potion_blaster");

    private static Item registerItem(String name) {
        Identifier id = Identifier.of(MOD_ID, name);
        RegistryKey<Item> key = RegistryKey.of(RegistryKeys.ITEM, id);
        return Registry.register(Registries.ITEM, id, new Item(new Item.Settings().registryKey(key).maxCount(1)));
    }

    @Override
    public void onInitialize() {
        LOGGER.info("Magic Weapons loaded! Potion Blaster registered.");
    }
}

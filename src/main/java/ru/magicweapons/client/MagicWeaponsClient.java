package ru.magicweapons.client;

import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.gui.screen.ingame.HandledScreens;
import ru.magicweapons.MagicWeapons;

public final class MagicWeaponsClient implements ClientModInitializer {
    @Override public void onInitializeClient() {
        HandledScreens.register(MagicWeapons.POTION_BLASTER_SCREEN, PotionBlasterScreen::new);
    }
}

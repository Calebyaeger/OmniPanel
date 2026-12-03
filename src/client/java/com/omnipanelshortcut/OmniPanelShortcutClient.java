package com.omnipanelshortcut;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;

/**
 * Client-side F6 keybind. The Paper OmniPanel plugin remains responsible
 * for opening the panel and enforcing its normal permissions.
 */
public final class OmniPanelShortcutClient implements ClientModInitializer {
    private static final KeyMapping.Category CATEGORY = KeyMapping.Category.register(
            Identifier.fromNamespaceAndPath("omnipanelshortcut", "main")
    );

    private static KeyMapping openPanelKey;

    @Override
    public void onInitializeClient() {
        openPanelKey = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.omnipanelshortcut.open_panel",
                InputConstants.Type.KEYSYM,
                InputConstants.KEY_F6,
                CATEGORY
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openPanelKey.consumeClick()) {
                Minecraft minecraft = client;
                if (minecraft.player != null && minecraft.getConnection() != null) {
                    minecraft.getConnection().sendCommand("panel");
                }
            }
        });
    }
}

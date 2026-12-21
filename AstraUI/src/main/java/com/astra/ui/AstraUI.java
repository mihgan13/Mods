package com.astra.ui;

import com.astra.ui.config.AstraConfig;
import com.astra.ui.gui.AstraUIScreen;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import com.mojang.blaze3d.platform.InputConstants;
import org.lwjgl.glfw.GLFW;

public final class AstraUI implements ClientModInitializer {
    public static final String MOD_ID = "astraui";
    public static final String MOD_NAME = "AstraUI";

    private static KeyMapping openMenuKey;

    @Override
    public void onInitializeClient() {
        AstraConfig.load();

        openMenuKey = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "key.astraui.open_menu",
                InputConstants.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                KeyMapping.Category.MISC
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openMenuKey.consumeClick()) {
                Minecraft.getInstance().gui.setScreen(new AstraUIScreen());
            }
        });
    }
}

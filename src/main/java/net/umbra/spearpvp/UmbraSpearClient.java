package net.umbra.spearpvp;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;
import org.lwjgl.glfw.GLFW;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class UmbraSpearClient implements ClientModInitializer {
    public static final String MOD_ID = "umbra-spear-pvp";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    private static KeyMapping lungeKey;
    private static KeyMapping settingsKey;

    @Override
    public void onInitializeClient() {
        Config.load();

        KeyMapping.Category category = KeyMapping.Category.register(
                Identifier.fromNamespaceAndPath(MOD_ID, "main"));

        lungeKey = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "key.umbra-spear-pvp.lunge", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_G, category));
        settingsKey = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "key.umbra-spear-pvp.settings", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_H, category));

        ClientTickEvents.END_CLIENT_TICK.register(mc -> {
            try {
                while (settingsKey.consumeClick()) {
                    if (mc.screen == null) {
                        mc.setScreen(new SettingsScreen(null));
                    }
                }
                boolean want = lungeKey.isDown();
                while (lungeKey.consumeClick()) {
                    want = true; // a quick tap still counts
                }
                SpearLunger.tick(mc, want);
            } catch (Throwable t) {
                LOGGER.error("Umbra Spear PvP error, resetting", t);
                SpearLunger.reset();
            }
        });

        LOGGER.info("Umbra Spear PvP loaded");
    }
}

package com.darkenderpower.alienized;

import net.minecraft.client.settings.KeyBinding;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import org.lwjgl.input.Keyboard;

public class AllKeybinds {

    public static KeyBinding alienOverlayKey;

    public static void init() {
        alienOverlayKey = keyBinding("Toggle Overlay Visibility", Keyboard.KEY_SPACE);
    }

    private static KeyBinding keyBinding(String description, int key) {
        KeyBinding keyBinding = new KeyBinding(description, key, "@{MOD_NAME}");
        ClientRegistry.registerKeyBinding(keyBinding);
        return keyBinding;
    }
}

package com.darkenderpower.alienized.foundation.events;

import com.darkenderpower.alienized.AllKeybinds;
import com.darkenderpower.alienized.Internal;
import com.darkenderpower.alienized.foundation.utils.ClientUtils;
import com.darkenderpower.alienized.test.TestingGui;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraftforge.client.event.GuiScreenEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import org.lwjgl.input.Keyboard;

//TODO make not static methods
@Mod.EventBusSubscriber(Side.CLIENT)
public class InputEvents {



    @SubscribeEvent
    public static void onGuiKeyboardEvent(GuiScreenEvent.KeyboardInputEvent.Pre event) {
        event.setCanceled(handleKeyboardEvent(event.getGui()));
    }

    private static boolean handleKeyboardEvent(GuiScreen guiScreen) {
        char typedChar = Keyboard.getEventCharacter();
        int keyCode = Keyboard.getEventKey();
        boolean keyState = Keyboard.getEventKeyState();

        if(keyCode == Keyboard.KEY_F && !(guiScreen instanceof TestingGui)) {
            ClientUtils.displayScreen(new TestingGui());
            return true;
        } else if(handleAlienOverlay(guiScreen, keyCode, keyState)) {
            return true;
        }

        return false;
    }

    private static boolean handleAlienOverlay(GuiScreen guiScreen, int keyCode, boolean keyState) {
        if(AllKeybinds.alienOverlayKey.isActiveAndMatches(keyCode) && keyState) {
            if(guiScreen instanceof GuiContainer) {
                Internal.alienOverlay.toggleVisibility();
                return true;
            }
        }

        return false;
    }
}

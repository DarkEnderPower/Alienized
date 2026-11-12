package com.darkenderpower.alienized.foundation.events;

import com.darkenderpower.alienized.foundation.utils.ClientUtils;
import com.darkenderpower.alienized.test.TestingGui;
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
        event.setCanceled(handleKeyboardEvent());
    }



    private static boolean handleKeyboardEvent() {
        char typedChar = Keyboard.getEventCharacter();
        int keyCode = Keyboard.getEventKey();
        boolean keyState = Keyboard.getEventKeyState();

        if(keyCode == Keyboard.KEY_F) {
            ClientUtils.displayScreen(new TestingGui());
            return true;
        }

        return false;
    }
}

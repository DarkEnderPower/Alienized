package com.darkenderpower.alienized.foundation.ui.utils;

import com.darkenderpower.alienized.foundation.utils.ClientUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.init.SoundEvents;
import net.minecraft.util.SoundEvent;
import org.lwjgl.opengl.GL11;

public class GuiUtils {

    public static void playSound(SoundEvent sound, float pitch) {
        Minecraft.getMinecraft().getSoundHandler().playSound(PositionedSoundRecord.getMasterRecord(sound, pitch));
    }

    public static void playPressSound() {
        playSound(SoundEvents.UI_BUTTON_CLICK, 1.0F);
    }

    public static void scissor(Area area) {
        GL11.glEnable(GL11.GL_SCISSOR_TEST);
        GL11.glScissor(
            area.getX(),
            ClientUtils.getMc().displayHeight - area.getHeight() - area.getY(),
            area.getWidth(),
            area.getHeight());
    }

}

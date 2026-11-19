package com.darkenderpower.alienized.foundation.ui.sem;

import com.darkenderpower.alienized.foundation.ui.elements.AbstractElement;
import com.darkenderpower.alienized.foundation.ui.utils.ElementsUtils;
import com.darkenderpower.alienized.foundation.utils.ClientUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.input.Mouse;

import java.util.ArrayList;
import java.util.List;

//Screen elements manager
public class SEM {

    private final InputHandler inputHandler = new InputHandler();

    private final List<RenderPanel> panels = new ArrayList<>();

    private boolean normalScaling = true;

    public void render() {
        Minecraft mc = Minecraft.getMinecraft();
        GuiScreen guiScreen = ClientUtils.getCurrentScreen();
        int mouseX = Mouse.getEventX() * guiScreen.width / mc.displayWidth;
        int mouseY = guiScreen.height - Mouse.getEventY() * guiScreen.height / mc.displayHeight - 1;

        ScaledResolution sr = new ScaledResolution(mc);
        int scale = sr.getScaleFactor();

        GlStateManager.pushMatrix();

        GlStateManager.scale((float) 1 / scale, (float) 1 / scale, (float) 1 / scale);

        panels.forEach(p -> p.update(mouseX * scale, mouseY * scale));
        panels.forEach(AbstractElement::render);

        GlStateManager.popMatrix();
    }

    public RenderPanel panel() {
        RenderPanel panel = new RenderPanel(this);
        panels.add(panel);
        return panel;
    }

    public InputHandler getInputHandler() {
        return inputHandler;
    }

    public void handleMouseInput() {
        panels.forEach(RenderPanel::handleMouseInput);
    }

    public void handleKeyboardInput() {
        panels.forEach(RenderPanel::handleKeyboardInput);
    }

    public void setNormalScaling(boolean normalScaling) {
        this.normalScaling = normalScaling;
    }

    public void clearElements() {
        panels.forEach(RenderPanel::clearElements);
    }
}

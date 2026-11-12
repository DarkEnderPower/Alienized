package com.darkenderpower.alienized.foundation.ui.elements.sem;


import com.darkenderpower.alienized.foundation.ui.elements.AbstractElement;
import com.darkenderpower.alienized.foundation.ui.elements.utils.ElementsUtils;
import com.darkenderpower.alienized.foundation.ui.elements.utils.IInteractable;
import com.darkenderpower.alienized.foundation.utils.ClientUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.input.Mouse;

import java.util.ArrayList;
import java.util.List;

//Screen element manager
public class SEM {

    private final InputHandler inputHandler = new InputHandler();

    private final List<AbstractElement<?>> elements = new ArrayList<>();

    private boolean normalScaling = true;

    public void element(AbstractElement<?> e) {
        elements.add(e);
    }

    public void elements(List<AbstractElement<?>> list) {
        elements.addAll(list);
    }

    public void render() {
        Minecraft mc = Minecraft.getMinecraft();
        GuiScreen guiScreen = ClientUtils.getCurrentScreen();
        int mouseX = Mouse.getEventX() * guiScreen.width / mc.displayWidth;
        int mouseY = guiScreen.height - Mouse.getEventY() * guiScreen.height / mc.displayHeight - 1;

        ScaledResolution sr = new ScaledResolution(mc);
        int scale = sr.getScaleFactor();

        elements.forEach(e -> e.update(mouseX * scale, mouseY * scale));

        GlStateManager.pushMatrix();
        if(normalScaling) {
            GlStateManager.scale((float) 1 / scale, (float) 1 / scale, (float) 1 / scale);
        }

        elements.forEach(AbstractElement::render);

        GlStateManager.popMatrix();


    }

    public void handleMouseInput() {
        inputHandler.handleMouseInput(ElementsUtils.getInteractable(elements));
    }

    public void handleKeyboardInput() {
        inputHandler.handleKeyboardInput(ElementsUtils.getInteractable(elements));
    }

    public void setNormalScaling(boolean normalScaling) {
        this.normalScaling = normalScaling;
    }

    public void clearElements() {
        elements.clear();
    }
}

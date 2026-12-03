package com.darkenderpower.alienized.foundation.ui.sem;

import com.darkenderpower.alienized.foundation.ui.elements.AbstractElement;
import com.darkenderpower.alienized.foundation.ui.utils.ElementsUtils;
import com.darkenderpower.alienized.foundation.ui.utils.GuiRender;
import com.darkenderpower.alienized.foundation.utils.ClientUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import org.lwjgl.input.Mouse;

import java.util.ArrayList;
import java.util.List;

//Screen elements manager
public class SEM {

    private final InputHandler inputHandler = new InputHandler();

    private final List<AbstractElement<?>> elements = new ArrayList<>();
    private boolean normalScaling = true;

    public void render() {
        Minecraft mc = Minecraft.getMinecraft();
        GuiScreen guiScreen = ClientUtils.getCurrentScreen();
        int mouseX = Mouse.getEventX() * guiScreen.width / mc.displayWidth;
        int mouseY = guiScreen.height - Mouse.getEventY() * guiScreen.height / mc.displayHeight - 1;

        int scale = mc.gameSettings.guiScale;

        elements.forEach(p -> p.update(mouseX * scale, mouseY * scale));


        GuiRender.renderWithoutScale(() -> elements.forEach(AbstractElement::render));
    }

    public SEM element(AbstractElement<?>...e) {
        elements.addAll(List.of(e));
        return this;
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

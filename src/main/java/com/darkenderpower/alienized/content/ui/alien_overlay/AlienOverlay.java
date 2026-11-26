package com.darkenderpower.alienized.content.ui.alien_overlay;

import com.darkenderpower.alienized.foundation.ui.elements.AbstractElement;
import com.darkenderpower.alienized.foundation.ui.elements.buttons.SimpleButton;
import com.darkenderpower.alienized.foundation.ui.sem.SEM;
import com.darkenderpower.alienized.foundation.ui.utils.GuiRender;
import com.darkenderpower.alienized.foundation.utils.ClientUtils;
import com.darkenderpower.alienized.widgetsTest.WidgetBase;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.input.Mouse;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class AlienOverlay {

    private boolean visible = false;
    private GuiContainer guiContainer;

    private final SEM sem = new SEM();

    //TODO
    private final List<WidgetBase<?>> widgets = new ArrayList<>();

    public void render() {
        if(visible) {
            Minecraft mc = Minecraft.getMinecraft();
            int mouseX = Mouse.getEventX() * guiContainer.width / mc.displayWidth;
            int mouseY = guiContainer.height - Mouse.getEventY() * guiContainer.height / mc.displayHeight - 1;

            GlStateManager.pushMatrix();
            GlStateManager.translate(0, 0, 300);
            GuiRender.renderWithoutScale(() -> {


                GuiRender.drawRect(0, 0, mc.displayWidth, mc.displayHeight, 0, new Color(0, 0, 0, 150));

                widgets.forEach(w -> w.update(mouseX, mouseY));
                widgets.forEach(AbstractElement::render);

            });
            GlStateManager.popMatrix();
        }
    }

    public void update() {
        GuiScreen guiScreen = ClientUtils.getCurrentScreen();
        if(visible) {
            if(guiScreen == null || guiScreen != guiContainer) {
                turnOff();
            }
        }
    }

    public void turnOn() {
        guiContainer = (GuiContainer) ClientUtils.getCurrentScreen();
        visible = true;
    }

    public void turnOff() {
        visible = false;
    }

    public void toggleVisibility() {
        if(visible) {
            turnOff();
        } else {
            turnOn();
        }
    }

    public boolean isVisible() {
        return visible;
    }

    public void addWidget(WidgetBase<?> widget) {
        widgets.add(widget);
        widget.onCreation();
    }

}

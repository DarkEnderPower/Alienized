package com.darkenderpower.alienized.test;

import com.darkenderpower.alienized.AllColors;
import com.darkenderpower.alienized.foundation.ui.elements.SimpleButton;
import com.darkenderpower.alienized.foundation.ui.elements.list.ListElement;
import com.darkenderpower.alienized.foundation.ui.elements.list.ListSlider;
import com.darkenderpower.alienized.foundation.ui.elements.sem.SEM;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;

import java.awt.*;
import java.io.IOException;

public class TestingGui extends GuiScreen {

    private SimpleButton button;
    private ListElement listElement;
    private ListSlider listSlider;

    private final SEM sem = new SEM();

    @Override
    public void initGui() {
        int windowWidth = mc.displayWidth;
        int windowHeight = mc.displayHeight;

        sem.clearElements();

        sem.element(button = new SimpleButton()
            .onClick(() -> System.out.println("DA"))
            .playSound(true)
            .bounds(30, 30, 20, 20));


        listElement = new ListElement()
            .vertical()
            .bounds(100, 100, 200, 500);

        for(int i = 0; i < 10; i++) {
            listElement.entry(new SimpleButton().color(AllColors.MOD_COLOR), 5, 50);
        }

        listElement.entry(new SimpleButton().color(Color.BLACK), 5, 50);
        listElement.entry(new SimpleButton().color(Color.RED), 5, 50);
        listElement.entry(new SimpleButton().color(Color.BLUE), 5, 50);
        listElement.entry(new SimpleButton().color(Color.GRAY), 5, 50);
        listElement.entry(new SimpleButton().color(Color.GREEN), 5, 200);
        listElement.entry(new SimpleButton().color(Color.YELLOW), 5, 50);
        listElement.entry(new SimpleButton().color(Color.WHITE), 5, 50);

        sem.element(listElement);

        listSlider = new ListSlider()
            .vertical()
            .bounds(350, 100, 10, 500)
            .size(50)
            .bindScrollValue(listElement.getScrollValue());


        sem.element(listSlider);

    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        sem.render();
    }

    @Override
    public void handleMouseInput() throws IOException {
        super.handleMouseInput();
        sem.handleMouseInput();
    }

    @Override
    public void handleKeyboardInput() throws IOException {
        super.handleKeyboardInput();
        sem.handleKeyboardInput();
    }
}

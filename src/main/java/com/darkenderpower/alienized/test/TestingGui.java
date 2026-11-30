package com.darkenderpower.alienized.test;

import com.darkenderpower.alienized.AllColors;
import com.darkenderpower.alienized.Internal;
import com.darkenderpower.alienized.foundation.ui.elements.buttons.SimpleButton;
import com.darkenderpower.alienized.foundation.ui.elements.buttons.StateButton;
import com.darkenderpower.alienized.foundation.ui.elements.list.ListElement;
import com.darkenderpower.alienized.foundation.ui.elements.list.ListSlider;
import com.darkenderpower.alienized.foundation.ui.render.drawables.DrawableColor;
import com.darkenderpower.alienized.foundation.ui.sem.RenderPanel;
import com.darkenderpower.alienized.foundation.ui.sem.SEM;
import com.darkenderpower.alienized.foundation.ui.utils.ClickStage;
import com.darkenderpower.alienized.widgetsTest.TimedClient;
import com.darkenderpower.alienized.widgetsTest.WidgetBase;
import com.darkenderpower.alienized.widgetsTest.widgetData.WidgetData;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.text.Style;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.TextFormatting;

import java.awt.*;
import java.io.IOException;


public class TestingGui extends GuiScreen {

    private final SEM sem = new SEM();

    WidgetData data = new WidgetData()
        .intData("One", 1)
        .intData("Two", 2)
        .intData("Three", 3)
        .stringData("Str", "Abobus")
        .stringData("Str2", "2Abobus2");

    @Override
    public void initGui() {
        int windowWidth = mc.displayWidth;
        int windowHeight = mc.displayHeight;

        sem.clearElements();
        RenderPanel panel = sem.panel();

        panel.element(new SimpleButton()
            .drawable(new DrawableColor(Color.BLACK))
                .onClick(() -> System.out.println("da"))
            .clickStage(ClickStage.START)
            .bounds(500, 100, 60, 60)
        );

        panel.element(new KeyboardClickTestElement()
//            .onClick(Keyboard.KEY_F, () -> System.out.println("KEY_F"))
//            .onClick(Keyboard.KEY_G, () -> System.out.println("KEY_G"))
//            .onClick(Keyboard.KEY_Q, () -> System.out.println("KEY_Q"))
//            .onClick(Keyboard.KEY_SPACE, () -> System.out.println("KEY_SPACE"))
            .clickStage(ClickStage.BOTH)
            .bounds(600, 100, 60, 60));

        panel.element(new StateButton()
            .inactiveDrawable(new DrawableColor(Color.BLACK))
            .state(new StateButton.State(new DrawableColor(Color.CYAN), () -> {}))
            .state(new StateButton.State(new DrawableColor(Color.RED), () -> {}))
            .state(new StateButton.State(new DrawableColor(Color.BLACK), () -> {}))
            .initState(2)
            .bounds(30, 30, 40, 40));

        ListElement listElement = new ListElement(true)
            .bounds(100, 100, 200, 500);

        for(int i = 0; i < 10; i++) {
            listElement.entry(new SimpleButton().drawable(new DrawableColor(AllColors.MOD_COLOR)), 5, 50);
        }

        listElement.entry(new SimpleButton().drawable(new DrawableColor(Color.BLACK)), 5, 50);
        listElement.entry(new SimpleButton().drawable(new DrawableColor(Color.RED)), 5, 50);
        listElement.entry(new SimpleButton().drawable(new DrawableColor(Color.BLUE)), 5, 50);
        listElement.entry(new SimpleButton().drawable(new DrawableColor(Color.GRAY)), 5, 50);
        listElement.entry(new SimpleButton().drawable(new DrawableColor(Color.GREEN)), 5, 200);
        listElement.entry(new SimpleButton().drawable(new DrawableColor(Color.YELLOW)), 5, 50);
        listElement.entry(new SimpleButton().drawable(new DrawableColor(Color.WHITE)), 5, 50);

        panel.element(listElement);

        ListSlider listSlider = new ListSlider(true, 50, listElement)
            .bounds(350, 100, 10, 400);


        panel.element(listSlider);


        panel.element(new SimpleButton()
            .drawable(new DrawableColor(Color.CYAN))
            .onClick(TimedClient::testNewWidget)
            .bounds(300, 50, 40, 40));

        panel.element(new SimpleButton()
            .drawable(new DrawableColor(Color.RED))
            .onClick(() -> System.out.println(data))
            .bounds(360, 50, 40, 40));

        panel.element(new SimpleButton()
            .drawable(new DrawableColor(Color.GREEN))
            .onClick(() -> {
                NBTTagCompound nbt = data.serializeNBT();

                WidgetData widgetData = new WidgetData();
                widgetData.deserializeNBT(nbt);

                //System.out.println(widgetData);
            })
            .bounds(420, 50, 40, 40));

    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        sem.render();

        TextComponentString parent = new TextComponentString("1 ");
        parent.setStyle(new Style().setColor(TextFormatting.AQUA));

        parent.appendSibling(new TextComponentString("Blue text ")
            .setStyle(new Style().setColor(TextFormatting.BLUE)));

        parent.appendSibling(new TextComponentString("Red text")
            .setStyle(new Style().setColor(TextFormatting.RED).setItalic(true)));

        drawString(fontRenderer, parent.getFormattedText(), 10, 10, -1);


    }

    //TODO Вообще логично бы выпилить код майна на клики мыши и клавы
    // и сделать всё нужное самой, не знаю вынести в универсальное гуи или метод
    @Override
    public void handleMouseInput() throws IOException {
        sem.handleMouseInput();
        super.handleMouseInput();
    }

    @Override
    public void handleKeyboardInput() throws IOException {
        sem.handleKeyboardInput();
        super.handleKeyboardInput();
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }

}

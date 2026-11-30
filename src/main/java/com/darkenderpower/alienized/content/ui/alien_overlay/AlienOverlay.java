package com.darkenderpower.alienized.content.ui.alien_overlay;

import com.darkenderpower.alienized.Internal;
import com.darkenderpower.alienized.foundation.network.packets.PacketHandler;
import com.darkenderpower.alienized.foundation.ui.elements.AbstractElement;
import com.darkenderpower.alienized.foundation.ui.sem.SEM;
import com.darkenderpower.alienized.foundation.ui.utils.GuiRender;
import com.darkenderpower.alienized.foundation.utils.ClientUtils;
import com.darkenderpower.alienized.widgetsTest.GetWidgetsFromServerPacket;
import com.darkenderpower.alienized.widgetsTest.SendNewWidgetDataToServerPacket;
import com.darkenderpower.alienized.widgetsTest.WidgetBase;
import com.darkenderpower.alienized.widgetsTest.widgetData.IData;
import com.darkenderpower.alienized.widgetsTest.widgetData.IntData;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

import javax.annotation.Nullable;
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
            if (!widgets.isEmpty()) {
                WidgetBase<?> widget = Internal.overlayClient.getWidgets().getFirst();
                if(widget != null) {
                    //System.out.println(widget.getWidgetData().toString());
                    //System.out.println(widget.getWidgetData().getData("aboba2").getData());
                }
            }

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

    public boolean handleMouseInput() {
        if(visible) {



            return true;
        }

        return false;
    }

    public boolean handleKeyboardInput() {
        if(visible) {
            int keyCode = Keyboard.getEventKey();
            if(keyCode == Keyboard.KEY_Q) {
                IData<Integer> intData = new IntData();
                intData.setData(100);
                PacketHandler.INSTANCE.sendToServer(new SendNewWidgetDataToServerPacket(widgets.getFirst().getUuid(), "aboba2", intData));
            }

            return true;
        }

        return false;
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
        PacketHandler.INSTANCE.sendToServer(new GetWidgetsFromServerPacket());
        visible = true;
    }

    public void turnOff() {
        visible = false;
        clearWidgets();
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
    }

    public void clearWidgets() {
        widgets.clear();
    }

    public void removeWidget(String uuid) {
        int index = -1;

        for(int i = 0; i < widgets.size(); i++) {
            if(widgets.get(i).getUuid().equals(uuid)) {
                index = i;
                break;
            }
        }

        if(index != -1) {
            widgets.remove(index);
        }
    }

    @Nullable
    public WidgetBase<?> getWidgetByUuid(String uuid) {
        for(WidgetBase<?> widget : widgets) {
            if(widget.getUuid().equals(uuid)) {
                return widget;
            }
        }

        return null;
    }

    public List<WidgetBase<?>> getWidgets() {
        return widgets;
    }
}

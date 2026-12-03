package com.darkenderpower.alienized.foundation.ui.utils;

import com.darkenderpower.alienized.AllColors;
import com.darkenderpower.alienized.foundation.utils.ClientUtils;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

import java.awt.*;

@SideOnly(Side.CLIENT)
public class GuiRender {

    public static void renderWithoutScale(Runnable render) {
        int scale = ClientUtils.getMc().gameSettings.guiScale;
        GlStateManager.pushMatrix();
        GlStateManager.scale((float) 1 / scale, (float) 1 / scale, (float) 1 / scale);
        render.run();
        GlStateManager.popMatrix();
    }

    public static void drawModalRectWithCustomSizedTexture(Area area, ResourceLocation rc) {
        float f = 1.0F / area.getWidth();
        float f1 = 1.0F / area.getHeight();

        //TODO NOT HERE
        GlStateManager.color(1, 1, 1, 1);
        ClientUtils.getMc().getTextureManager().bindTexture(rc);

        Tessellator tessellator = Tessellator.getInstance();
        BufferBuilder bufferbuilder = tessellator.getBuffer();
        bufferbuilder.begin(7, DefaultVertexFormats.POSITION_TEX);

        bufferbuilder.pos(area.getX(), area.getY() + area.getHeight(), 0)
            .tex(0, area.getHeight() * f1).endVertex();
        bufferbuilder.pos(area.getX() + area.getWidth(), area.getY() + area.getHeight(), 0)
            .tex(area.getWidth() * f, area.getHeight() * f1).endVertex();
        bufferbuilder.pos(area.getX() + area.getWidth(), area.getY(), 0)
            .tex(area.getWidth() * f, 0).endVertex();
        bufferbuilder.pos(area.getX(), area.getY(), 0)
            .tex(0, 0).endVertex();

        tessellator.draw();
    }

    public static void drawModGuiBackground(Area area, GuiScreen guiScreen) {
        drawModGuiBackground(area, guiScreen, AllColors.TINT);
    }

    public static void drawModGuiBackground(Area area, GuiScreen guiScreen , Color c) {
        drawRect(0, 0, area.getWidth(), area.getHeight(), 0, c);
        net.minecraftforge.common.MinecraftForge.EVENT_BUS.post(new net.minecraftforge.client.event.GuiScreenEvent.BackgroundDrawnEvent(guiScreen));
    }

    /**
     * Draw border Around given area
     */
    public static void drawBorder(Area area, int thickness, int z, Color c) {

        //top
        drawRect(area.getX() - thickness, area.getY() - thickness, area.getWidth() + thickness * 2, thickness, z, c);
        //left
        drawRect(area.getX() - thickness, area.getY(), thickness, area.getHeight(), z, c);
        //bottom
        drawRect(area.getX() - thickness, area.getY() + area.getHeight(), area.getWidth() + thickness * 2, thickness, z, c);
        //right
        drawRect(area.getX() + area.getWidth(), area.getY(), thickness, area.getHeight(), z, c);
    }

    public static void drawRect(int x, int y, int w, int h, int z, Color c) {
        int color = c.getRGB();
        float r = (float)(color >> 24 & 255) / 255.0F;
        float g = (float)(color >> 16 & 255) / 255.0F;
        float b = (float)(color >> 8 & 255) / 255.0F;
        float a = (float)(color & 255) / 255.0F;
        Tessellator tessellator = Tessellator.getInstance();
        BufferBuilder bufferBuilder = tessellator.getBuffer();

        GlStateManager.disableLighting();
        GlStateManager.enableBlend();
        GlStateManager.disableTexture2D();
        GlStateManager.tryBlendFuncSeparate(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
        GlStateManager.color(g, b, a, r);
        buildCubeBox(bufferBuilder, x, y, w, h, z);
        tessellator.draw();
        GlStateManager.enableTexture2D();
        GlStateManager.disableBlend();
    }

    public static void buildCubeBox(BufferBuilder bufferBuilder, int x, int y, int w, int h, int z) {
        bufferBuilder.begin(7, DefaultVertexFormats.POSITION);
        bufferBuilder.pos(x, y + h, z).endVertex();
        bufferBuilder.pos(x + w, y + h, z).endVertex();
        bufferBuilder.pos(x + w, y, z).endVertex();
        bufferBuilder.pos(x, y, z).endVertex();
    }

}


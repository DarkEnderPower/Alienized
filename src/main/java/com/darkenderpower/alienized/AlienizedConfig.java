package com.darkenderpower.alienized;

import net.minecraftforge.common.config.Config;

@Config(modid = "@{MOD_ID}", name = "@{MOD_NAME}")
public class AlienizedConfig {

    @Config.LangKey("config.alienized.guiConfigs")
    public static GuiConfigs guiConfigs = new GuiConfigs();

    //================================= Gui Configs =================================//
    public static class GuiConfigs {

        @Config.LangKey("config.alienized.guiGeneral")
        public GeneralGuiConfigs generalGuiConfigs = new GeneralGuiConfigs();

    }

    public static class GeneralGuiConfigs {

        @Config.LangKey("config.alienized.smoothSlider")
        public boolean smoothSlider = true;

        @Config.LangKey("config.alienized.inverseScrolling")
        public boolean inverseScrolling = true;

    }

}

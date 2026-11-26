/*
 * Copyright (c) 2026 CleanroomMC contributors
 * SPDX-License-Identifier: LGPL-3.0-only
 */

package com.darkenderpower.alienized;

import com.darkenderpower.alienized.foundation.network.packets.PacketHandler;
import com.darkenderpower.alienized.foundation.proxy.CommonProxy;
import com.darkenderpower.alienized.widgetsTest.WidgetRegister;
import com.darkenderpower.alienized.widgetsTest.widgetData.DataRegister;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.SidedProxy;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLServerStartedEvent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;

@Mod(modid = "@{MOD_ID}", name = "@{MOD_NAME}", version = "@{MOD_VERSION}")
public class Alienized {

    @Deprecated
    public static final boolean debug = true;

    public static final Logger LOGGER = LogManager.getLogger("@{MOD_ID}");

    @Mod.Instance("@{MOD_ID}")
    public static Alienized INSTANCE;

    @SidedProxy(
        modId = "@{MOD_ID}",
        clientSide = "com.darkenderpower.alienized.foundation.proxy.ClientProxy",
        serverSide = "com.darkenderpower.alienized.foundation.proxy.CommonProxy")
    public static CommonProxy proxy;

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        PacketHandler.init();
        WidgetRegister.init();
        DataRegister.init();
        proxy.preInit(event);
    }

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        proxy.init(event);
    }

    @Mod.EventHandler
    public void postInit(FMLPostInitializationEvent event) {
        proxy.postInit(event);
    }

    @Mod.EventHandler
    public void onServerStarted(FMLServerStartedEvent event) {
        Internal.initCommon();
    }

    public static ResourceLocation asLocation(String name) {
        return new ResourceLocation("@{MOD_ID}", name);
    }

    public static String asName(String name) {
        return "@{MOD_ID}" + ":" + name;
    }
}

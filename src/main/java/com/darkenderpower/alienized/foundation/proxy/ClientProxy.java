package com.darkenderpower.alienized.foundation.proxy;

import com.darkenderpower.alienized.AllKeybinds;
import com.darkenderpower.alienized.Internal;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;


public class ClientProxy
        extends CommonProxy {

    @Override
    public void preInit(FMLPreInitializationEvent event) {
    }

    @Override
    public void init(FMLInitializationEvent event) {
        AllKeybinds.init();
    }

    @Override
    public void postInit(FMLPostInitializationEvent event) {
    }
}

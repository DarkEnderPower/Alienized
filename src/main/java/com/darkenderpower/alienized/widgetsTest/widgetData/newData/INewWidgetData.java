package com.darkenderpower.alienized.widgetsTest.widgetData.newData;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.util.INBTSerializable;

public interface INewWidgetData<V> extends INBTSerializable<NBTTagCompound> {

    V get();
}

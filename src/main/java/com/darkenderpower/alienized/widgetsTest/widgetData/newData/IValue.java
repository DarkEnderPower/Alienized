package com.darkenderpower.alienized.widgetsTest.widgetData.newData;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.util.INBTSerializable;

public interface IValue <V> extends INBTSerializable<NBTTagCompound> {

    void setValue(V value);

    V getValue();

    boolean compare(V other);
}

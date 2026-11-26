package com.darkenderpower.alienized.widgetsTest.widgetData;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.util.INBTSerializable;

public interface IData<T> extends INBTSerializable<NBTTagCompound> {

    void setData(T data);

    T getData();

    boolean compare(T other);

    String getUniqueId();
}

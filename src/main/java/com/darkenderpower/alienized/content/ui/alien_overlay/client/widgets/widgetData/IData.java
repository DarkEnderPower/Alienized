package com.darkenderpower.alienized.content.ui.alien_overlay.client.widgets.widgetData;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.util.INBTSerializable;
import org.jetbrains.annotations.NotNull;

public interface IData<T> extends INBTSerializable<NBTTagCompound> {

    void setData(@NotNull T data);

    T getData();

    boolean compare(T other);

}

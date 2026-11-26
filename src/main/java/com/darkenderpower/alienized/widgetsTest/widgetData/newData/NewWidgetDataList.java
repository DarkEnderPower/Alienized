package com.darkenderpower.alienized.widgetsTest.widgetData.newData;

import com.darkenderpower.alienized.widgetsTest.widgetData.IData;
import net.minecraft.nbt.NBTTagCompound;

import java.util.List;

public class NewWidgetDataList
    implements INewWidgetData<List<IData<?>>> {

    @Override
    public List<IData<?>> get() {
        return List.of();
    }

    @Override
    public NBTTagCompound serializeNBT() {
        return null;
    }

    @Override
    public void deserializeNBT(NBTTagCompound nbt) {

    }

}

package com.darkenderpower.alienized.content.ui.alien_overlay.client.widgets.widgetData.allData;

import com.darkenderpower.alienized.content.ui.alien_overlay.client.widgets.widgetData.AbstractData;
import net.minecraft.nbt.NBTTagCompound;

public class DoubleData
    extends AbstractData<Double> {

    @Override
    public NBTTagCompound serializeNBT() {
        NBTTagCompound nbt = new NBTTagCompound();
        nbt.setDouble("doubleData", data);
        return nbt;
    }

    @Override
    public void deserializeNBT(NBTTagCompound nbt) {
        data = nbt.getDouble("doubleData");
    }

}

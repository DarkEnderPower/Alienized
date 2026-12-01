package com.darkenderpower.alienized.content.ui.alien_overlay.client.widgets.widgetData.allData;

import com.darkenderpower.alienized.content.ui.alien_overlay.client.widgets.widgetData.AbstractData;
import net.minecraft.nbt.NBTTagCompound;

public class IntData
    extends AbstractData<Integer> {

    @Override
    public NBTTagCompound serializeNBT() {
        NBTTagCompound nbt = new NBTTagCompound();
        nbt.setInteger("intData", data);
        return nbt;
    }

    @Override
    public void deserializeNBT(NBTTagCompound nbt) {
        data = nbt.getInteger("intData");
    }

}

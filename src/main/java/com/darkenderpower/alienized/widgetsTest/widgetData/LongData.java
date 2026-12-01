package com.darkenderpower.alienized.widgetsTest.widgetData;

import net.minecraft.nbt.NBTTagCompound;

public class LongData
    extends AbstractData<Long> {

     @Override
    public NBTTagCompound serializeNBT() {
        NBTTagCompound nbt = new NBTTagCompound();
        nbt.setLong("longData", data);
        return nbt;
    }

    @Override
    public void deserializeNBT(NBTTagCompound nbt) {
        data = nbt.getLong("longData");
    }

}

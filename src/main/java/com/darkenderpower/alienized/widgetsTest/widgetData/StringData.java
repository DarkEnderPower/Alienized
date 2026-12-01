package com.darkenderpower.alienized.widgetsTest.widgetData;

import net.minecraft.nbt.NBTTagCompound;

public class StringData
    extends AbstractData<String> {

    @Override
    public NBTTagCompound serializeNBT() {
        NBTTagCompound nbt = new NBTTagCompound();
        nbt.setString("stringData", data);
        return nbt;
    }

    @Override
    public void deserializeNBT(NBTTagCompound nbt) {
        data = nbt.getString("stringData");
    }

}

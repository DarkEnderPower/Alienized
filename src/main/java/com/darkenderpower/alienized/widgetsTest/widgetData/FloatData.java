package com.darkenderpower.alienized.widgetsTest.widgetData;

import net.minecraft.nbt.NBTTagCompound;

public class FloatData
    extends AbstractData<Float> {

    @Override
    public NBTTagCompound serializeNBT() {
        NBTTagCompound nbt = new NBTTagCompound();
        nbt.setFloat("floatData", data);
        return nbt;
    }

    @Override
    public void deserializeNBT(NBTTagCompound nbt) {
        data = nbt.getFloat("floatData");
    }

}

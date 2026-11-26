package com.darkenderpower.alienized.widgetsTest.widgetData.newData;

import net.minecraft.nbt.NBTTagCompound;

public class IntValue
    extends AbstractValue<Integer> {

    @Override
    public NBTTagCompound serializeNBT() {
        NBTTagCompound nbt = new NBTTagCompound();
        nbt.setInteger("intValue", value);
        return nbt;
    }

    @Override
    public void deserializeNBT(NBTTagCompound nbt) {
        value = nbt.getInteger("intValue");
    }
}

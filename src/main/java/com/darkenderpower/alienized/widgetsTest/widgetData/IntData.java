package com.darkenderpower.alienized.widgetsTest.widgetData;

import com.darkenderpower.alienized.Alienized;
import net.minecraft.nbt.NBTTagCompound;


public class IntData
    extends AbstractData<Integer> {

    public IntData() {
    }

    public IntData(int data) {
        this.data = data;
    }

    @Override
    public String getUniqueId() {
        return Alienized.asName("intData");
    }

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

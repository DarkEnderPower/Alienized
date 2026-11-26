package com.darkenderpower.alienized.widgetsTest.widgetData;

import com.darkenderpower.alienized.Alienized;
import net.minecraft.nbt.NBTTagCompound;

public class DoubleData
    extends AbstractData<Double> {

    public DoubleData() {
    }

    public DoubleData(double data) {
        this.data = data;
    }

    @Override
    public String getUniqueId() {
        return Alienized.asName("doubleData");
    }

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

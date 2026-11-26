package com.darkenderpower.alienized.widgetsTest.widgetData;

import com.darkenderpower.alienized.Alienized;
import net.minecraft.nbt.NBTTagCompound;

public class FloatData
    extends AbstractData<Float> {

    public FloatData() {
    }

    public FloatData(float data) {
        this.data = data;
    }

    @Override
    public String getUniqueId() {
        return Alienized.asName("floatData");
    }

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

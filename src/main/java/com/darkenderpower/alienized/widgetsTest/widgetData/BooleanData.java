package com.darkenderpower.alienized.widgetsTest.widgetData;

import com.darkenderpower.alienized.Alienized;
import net.minecraft.nbt.NBTTagCompound;


public class BooleanData
    extends AbstractData<Boolean> {

    @Override
    public String getUniqueId() {
        return Alienized.asName("booleanData");
    }

    @Override
    public NBTTagCompound serializeNBT() {
        NBTTagCompound nbt = new NBTTagCompound();
        nbt.setBoolean("booleanData", data);
        return nbt;
    }

    @Override
    public void deserializeNBT(NBTTagCompound nbt) {
        data = nbt.getBoolean("booleanData");
    }

}

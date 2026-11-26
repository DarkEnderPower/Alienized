package com.darkenderpower.alienized.widgetsTest.widgetData;

import com.darkenderpower.alienized.Alienized;
import net.minecraft.nbt.NBTTagCompound;


public class LongData
    extends AbstractData<Long> {

    public LongData() {
    }

    public LongData(long data) {
        this.data = data;
    }

    @Override
    public String getUniqueId() {
        return Alienized.asName("longData");
    }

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

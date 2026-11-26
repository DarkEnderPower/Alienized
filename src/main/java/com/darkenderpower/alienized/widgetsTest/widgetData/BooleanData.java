package com.darkenderpower.alienized.widgetsTest.widgetData;

import com.darkenderpower.alienized.Alienized;
import net.minecraft.nbt.NBTTagCompound;


public class BooleanData
    extends AbstractData<Boolean> {

    private boolean booleanData = true;

    public BooleanData() {
    }

    public BooleanData(boolean booleanData) {
        this.booleanData = booleanData;
    }

    @Override
    public String getUniqueId() {
        return Alienized.asName("booleanData");
    }

    @Override
    public NBTTagCompound serializeNBT() {
        NBTTagCompound nbt = new NBTTagCompound();
        nbt.setBoolean("booleanData", booleanData);
        return nbt;
    }

    @Override
    public void deserializeNBT(NBTTagCompound nbt) {
        booleanData = nbt.getBoolean("booleanData");
    }

}

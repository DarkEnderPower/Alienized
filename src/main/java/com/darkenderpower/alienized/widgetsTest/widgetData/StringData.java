package com.darkenderpower.alienized.widgetsTest.widgetData;

import com.darkenderpower.alienized.Alienized;
import net.minecraft.nbt.NBTTagCompound;


public class StringData
    extends AbstractData<String> {

    private String stringData = "";

    public StringData() {
    }

    public StringData(String stringData) {
        this.stringData = stringData;
    }

    @Override
    public String getUniqueId() {
        return Alienized.asName("stringData");
    }

    @Override
    public NBTTagCompound serializeNBT() {
        NBTTagCompound nbt = new NBTTagCompound();
        nbt.setString("stringData", stringData);
        return nbt;
    }

    @Override
    public void deserializeNBT(NBTTagCompound nbt) {
        stringData = nbt.getString("stringData");
    }

}

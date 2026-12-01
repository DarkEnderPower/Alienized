package com.darkenderpower.alienized.content.ui.alien_overlay.client.widgets.widgetData.allData;

import com.darkenderpower.alienized.content.ui.alien_overlay.client.widgets.widgetData.AbstractData;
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

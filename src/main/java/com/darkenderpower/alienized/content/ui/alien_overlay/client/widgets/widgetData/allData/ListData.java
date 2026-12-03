package com.darkenderpower.alienized.content.ui.alien_overlay.client.widgets.widgetData.allData;

import com.darkenderpower.alienized.content.ui.alien_overlay.client.widgets.widgetData.AbstractData;
import com.darkenderpower.alienized.content.ui.alien_overlay.client.widgets.widgetData.AllDataTypes;
import com.darkenderpower.alienized.content.ui.alien_overlay.client.widgets.widgetData.IData;
import com.darkenderpower.alienized.foundation.utils.Registry;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;

import java.util.ArrayList;
import java.util.List;

public class ListData extends AbstractData<List<Registry<IData<?>>>> {

    @Override
    public List<Registry<IData<?>>> getData() {
        return List.copyOf(data);
    }

    @Override
    public NBTTagCompound serializeNBT() {
        NBTTagCompound nbt = new NBTTagCompound();
        NBTTagList tagList = new NBTTagList();

        data.forEach(data -> {
            NBTTagCompound dataNbt = new NBTTagCompound();

            dataNbt.setString("dataId", data.registryId());
            dataNbt.putTag("dataNbt", data.entry().serializeNBT());

            tagList.appendTag(dataNbt);
        });

        nbt.putTag("data", tagList);

        return nbt;
    }


    @SuppressWarnings("ConstantConditions")
    @Override
    public void deserializeNBT(NBTTagCompound nbt) {
        data = new ArrayList<>();

        NBTTagList tagList = (NBTTagList) nbt.getTag("data");

        for(int i = 0; i < tagList.tagCount(); i++) {
            NBTTagCompound dataNbt = tagList.getCompoundTagAt(i);

            IData<?> d = AllDataTypes.getDataById(dataNbt.getString("dataId"));
            d.deserializeNBT((NBTTagCompound) dataNbt.getTag("dataNbt"));

            data.add(new Registry<>(dataNbt.getString("dataName"), d));

        }
    }

}

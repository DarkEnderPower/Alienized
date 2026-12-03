package com.darkenderpower.alienized.content.ui.alien_overlay.client.widgets.widgetData;

import com.darkenderpower.alienized.foundation.utils.Registry;
import com.darkenderpower.alienized.foundation.utils.StringBuilder;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraftforge.common.util.INBTSerializable;

import java.util.*;

public class WidgetData
    implements INBTSerializable<NBTTagCompound> {

    private final Map<String, Registry<IData<?>>> dataList = new HashMap<>();

    public <V> WidgetData data(String name, DataRegistryEntry<V> entry, V value) {
        IData<V> data = entry.get();
        data.setData(value);
        dataList.put(name, new Registry<>(entry.registryId(), entry.get()));
        return this;
    }

    public WidgetData data(String name, DataRegistryEntry<?> entry) {
        dataList.put(name, new Registry<>(entry.registryId(), entry.get()));
        return this;
    }

    public WidgetData data(String name, String registryId, IData<?> data) {
        dataList.put(name, new Registry<>(registryId, data));
        return this;
    }



    @SuppressWarnings("ConstantConditions")
    public WidgetData data(String name, String registryId, NBTTagCompound nbt) {
        IData<?> data = AllDataTypes.getDataById(registryId);
        data.deserializeNBT(nbt);
        dataList.put(name, new Registry<>(registryId, data));
        return this;
    }

    public IData<?> getData(String name) {
        return dataList.get(name).entry();
    }

    public Map<String, Registry<IData<?>>> getAllData() {
        return dataList;
    }

    public int getIntData(String name) {
        IData<?> data = getData(name);
        if(data == null) {
            return 0;
        } else {
            return (int) data.getData();
        }
    }

    public long getLongData(String name) {
        IData<?> data = getData(name);
        if(data == null) {
            return 0;
        } else {
            return (long) data.getData();
        }
    }

    public float getFloatData(String name) {
        IData<?> data = getData(name);
        if(data == null) {
            return 0.0F;
        } else {
            return (float) data.getData();
        }
    }

    public double getDoubleData(String name) {
        IData<?> data = getData(name);
        if(data == null) {
            return 0.0D;
        } else {
            return (double) data.getData();
        }
    }

    public boolean getBooleanData(String name) {
        IData<?> data = getData(name);
        if(data == null) {
            return false;
        } else {
            return (boolean) data.getData();
        }
    }

    public String getStringData(String name) {
        IData<?> data = getData(name);
        if(data == null) {
            return "";
        } else {
            return (String) data.getData();
        }
    }

    public ItemStack getItemStackData(String name) {
        IData<?> data = getData(name);
        if(data == null) {
            return ItemStack.EMPTY;
        } else {
            return (ItemStack) data.getData();
        }
    }

    @SuppressWarnings("unchecked")
    public List<IData<?>> getListData(String name) {
        IData<?> data = getData(name);
        if(data == null) {
            return null;
        } else {
            return (List<IData<?>>) data.getData();
        }
    }

    @Override
    public NBTTagCompound serializeNBT() {
        NBTTagCompound nbt = new NBTTagCompound();
        NBTTagList tagList = new NBTTagList();

        dataList.forEach((name, data) -> {
            NBTTagCompound dataNbt = new NBTTagCompound();

            dataNbt.setString("dataName", name);
            dataNbt.setString("dataId", data.registryId());
            dataNbt.putTag("dataNbt", data.entry().serializeNBT());

            tagList.appendTag(dataNbt);
        });

        nbt.putTag("data", tagList);

        return nbt;
    }

    @Override
    public void deserializeNBT(NBTTagCompound nbt) {
        NBTTagList tagList = (NBTTagList) nbt.getTag("data");

        for(int i = 0; i < tagList.tagCount(); i++) {
            NBTTagCompound dataNbt = tagList.getCompoundTagAt(i);
            data(
                dataNbt.getString("dataName"),
                dataNbt.getString("dataId"),
                (NBTTagCompound) dataNbt.getTag("dataNbt")
            );
        }
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = StringBuilder.start()
            .nextLine()
            .text("Data count: " + dataList.size()).nextLine();

        dataList.forEach((s, registry) ->
            stringBuilder
                .text("Data name: " + s).nextLine()
                .text("Data id: " + registry.registryId()).nextLine()
                .text("Data: " + registry.entry().getData()).nextLine()
                .text("----------------------------------------------").nextLine()
        );

        return stringBuilder.finish();
    }

}

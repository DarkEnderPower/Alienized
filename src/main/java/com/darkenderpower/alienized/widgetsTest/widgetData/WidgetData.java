package com.darkenderpower.alienized.widgetsTest.widgetData;

import com.darkenderpower.alienized.foundation.utils.StringBuilder;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraftforge.common.util.INBTSerializable;

import javax.annotation.Nullable;
import java.util.*;


public class WidgetData implements INBTSerializable<NBTTagCompound> {

    private final Map<String, IData<?>> dataList = new HashMap<>();

    public WidgetData data(String name, IData<?> data) {
        dataList.put(name, data);
        return this;
    }

    public WidgetData data(Map<String, IData<?>> list) {
        dataList.putAll(list);
        return this;
    }

    @Nullable
    public IData<?> getData(String name) {
        return dataList.get(name);
    }

    public Map<String, IData<?>> getAllData() {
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

    @Override
    public NBTTagCompound serializeNBT() {
        NBTTagCompound nbt = new NBTTagCompound();
        NBTTagList tagList = new NBTTagList();

        dataList.forEach((name, data) -> {
            NBTTagCompound dataNbt = new NBTTagCompound();

            dataNbt.setString("dataName", name);
            dataNbt.setString("dataId", data.getUniqueId());
            dataNbt.putTag("dataNbt", data.serializeNBT());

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

            IData<?> data = DataRegister.getDataById(dataNbt.getString("dataId"));
            data.deserializeNBT((NBTTagCompound) dataNbt.getTag("dataNbt"));
            data(dataNbt.getString("dataName"), data);
        }
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = StringBuilder.start()
            .nextLine()
            .text("Data count: " + dataList.size()).nextLine();

        dataList.forEach((s, data) ->
            stringBuilder
                .text("Data name: " + s).nextLine()
                .text("Data id: " + data.getUniqueId()).nextLine()
                .text("Data: " + data.getData()).nextLine()
                .text("----------------------------------------------").nextLine()
        );

        return stringBuilder.finish();
    }

}

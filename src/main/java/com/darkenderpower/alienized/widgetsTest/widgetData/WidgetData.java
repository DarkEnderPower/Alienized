package com.darkenderpower.alienized.widgetsTest.widgetData;

import com.darkenderpower.alienized.foundation.utils.StringBuilder;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraftforge.common.util.INBTSerializable;

import javax.annotation.Nullable;
import java.util.*;
import java.util.function.Supplier;


public class WidgetData
    implements INBTSerializable<NBTTagCompound> {

    private final Map<String, IData<?>> dataList = new HashMap<>();

    public WidgetData data(String name, IData<?> data) {
        dataList.put(name, data);
        return this;
    }

    public WidgetData data(Map<String, IData<?>> list) {
        dataList.putAll(list);
        return this;
    }

    public IData<?> getData(String name) {
        return dataList.get(name);
    }

    public Map<String, IData<?>> getAllData() {
        return dataList;
    }

    public WidgetData intData(String name) {
        newEmptyData(name, IntData::new);
        return this;
    }

    public WidgetData intData(String name, int data) {
        newData(name, IntData::new, data);
        return this;
    }

    public WidgetData longData(String name, long data) {
        newData(name, LongData::new, data);
        return this;
    }

    public WidgetData longData(String name) {
        newEmptyData(name, LongData::new);
        return this;
    }

    public WidgetData booleanData(String name, boolean data) {
        newData(name, BooleanData::new, data);
        return this;
    }

    public WidgetData booleanData(String name) {
        newEmptyData(name, BooleanData::new);
        return this;
    }

    public WidgetData floatData(String name, float data) {
        newData(name, FloatData::new, data);
        return this;
    }

    public WidgetData floatData(String name) {
        newEmptyData(name, FloatData::new);
        return this;
    }

    public WidgetData doubleData(String name, double data) {
        newData(name, DoubleData::new, data);
        return this;
    }

    public WidgetData doubleData(String name) {
        newEmptyData(name, DoubleData::new);
        return this;
    }

    public WidgetData stringData(String name, String data) {
        newData(name, StringData::new, data);
        return this;
    }

    public WidgetData stringData(String name) {
        newEmptyData(name, StringData::new);
        return this;
    }

    public WidgetData itemStackData(String name, ItemStack data) {
        newData(name, ItemStackData::new, data);
        return this;
    }

    public WidgetData itemStackData(String name) {
        newEmptyData(name, ItemStackData::new);
        return this;
    }

    private <D> void newData(String name, Supplier<IData<D>> supplier, D data) {
        IData<D> newData = supplier.get();
        newData.setData(data);
        data(name, newData);
    }

    private void newEmptyData(String name, Supplier<IData<?>> supplier) {
        data(name, supplier.get());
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

        Map<String, IData<?>> dataList123 = new HashMap<>();

        for(int i = 0; i < tagList.tagCount(); i++) {
            NBTTagCompound dataNbt = tagList.getCompoundTagAt(i);

            IData<?> data = DataRegister.getDataById(dataNbt.getString("dataId"));
            data.deserializeNBT((NBTTagCompound) dataNbt.getTag("dataNbt"));

            data(dataNbt.getString("dataName"), data);

            dataList123.put(dataNbt.getString("dataName"), data);

            System.out.println("DataList123");

            dataList123.forEach((s, iData) -> System.out.println("Data name: " + s + "    DataId: " + iData.getUniqueId() + "      Data:" + iData.getData()));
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

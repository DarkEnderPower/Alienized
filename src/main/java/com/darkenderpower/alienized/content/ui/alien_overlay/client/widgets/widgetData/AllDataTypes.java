package com.darkenderpower.alienized.content.ui.alien_overlay.client.widgets.widgetData;

import com.darkenderpower.alienized.Alienized;
import com.darkenderpower.alienized.content.ui.alien_overlay.client.widgets.widgetData.allData.*;
import com.darkenderpower.alienized.foundation.utils.Registry;
import net.minecraft.item.ItemStack;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public class AllDataTypes {

    private static final List<DataRegistryEntry<?>> dataTypes = new ArrayList<>();

    public static final DataRegistryEntry<Integer> IntData = registerData(Alienized.asName("intData"), com.darkenderpower.alienized.content.ui.alien_overlay.client.widgets.widgetData.allData.IntData::new);
    public static final DataRegistryEntry<String> StringData = registerData(Alienized.asName("stringData"), StringData::new);
    public static final DataRegistryEntry<ItemStack> ItemStackData = registerData(Alienized.asName("itemStackData"), com.darkenderpower.alienized.content.ui.alien_overlay.client.widgets.widgetData.allData.ItemStackData::new);
    public static final DataRegistryEntry<Boolean> BooleanData = registerData(Alienized.asName("booleanData"), com.darkenderpower.alienized.content.ui.alien_overlay.client.widgets.widgetData.allData.BooleanData::new);
    public static final DataRegistryEntry<Double> DoubleData = registerData(Alienized.asName("doubleData"), com.darkenderpower.alienized.content.ui.alien_overlay.client.widgets.widgetData.allData.DoubleData::new);
    public static final DataRegistryEntry<Float> FloatData = registerData(Alienized.asName("floatData"), com.darkenderpower.alienized.content.ui.alien_overlay.client.widgets.widgetData.allData.FloatData::new);
    public static final DataRegistryEntry<Long> LongData = registerData(Alienized.asName("longData"), LongData::new);
    public static final DataRegistryEntry<List<Registry<IData<?>>>> ListData = registerData(Alienized.asName("listData"), ListData::new);

    public static DataRegistryEntry<?> getEntryById(String registryId) {
        for(DataRegistryEntry<?> entry : dataTypes) {
            if(entry.registryId().equals(registryId)) {
                return entry;
            }
        }

        return null;
    }

    public static IData<?> getDataById(String registryId) {
        for(DataRegistryEntry<?> entry : dataTypes) {
            if(entry.registryId().equals(registryId)) {
                return entry.get();
            }
        }

        return null;
    }

    public static <T> DataRegistryEntry<T> registerData(String registryId, Supplier<IData<T>> data) {
        DataRegistryEntry<T> entry = new DataRegistryEntry<>(registryId, data);
        dataTypes.add(entry);

        return entry;
    }

}

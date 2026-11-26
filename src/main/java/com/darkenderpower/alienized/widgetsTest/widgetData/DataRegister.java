package com.darkenderpower.alienized.widgetsTest.widgetData;

import com.darkenderpower.alienized.foundation.utils.RegisterEntry;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class DataRegister {

    private static final Map<String, IData<?>> dataTypes = new HashMap<>();

    private static final List<RegisterEntry<String, IData<?>>> dataTypes = new ArrayList<>();

    private static final List<IData<?>> dataToRegister = new ArrayList<>();

    public static void init() {
        registerDefaultData();

        for(IData<?> data : dataToRegister) {
            dataTypes.put(data.getUniqueId(), data);
        }
    }

    public static IData<?> getDataById(String id) {
        return dataTypes.get(id);
    }

    public static void registerData(IData<?> data) {
        dataToRegister.add(data);
    }

    private static void registerDefaultData() {
        registerData(new IntData());
        registerData(new StringData());
        registerData(new ItemStackData());
        registerData(new BooleanData());
        registerData(new DoubleData());
        registerData(new FloatData());
        registerData(new LongData());
    }

}

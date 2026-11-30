package com.darkenderpower.alienized.widgetsTest.widgetData;

import com.darkenderpower.alienized.Alienized;
import com.darkenderpower.alienized.foundation.utils.RegisterEntry;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;


public class DataRegister {

    private static final Map<String, Supplier<IData<?>>> dataTypes = new HashMap<>();

    private static final Map<String, Supplier<IData<?>>> dataToRegister = new HashMap<>();

    public static void init() {
        registerDefaultData();

        dataTypes.putAll(dataToRegister);
        dataToRegister.clear();
    }

    public static IData<?> getDataById(String id) {
        return dataTypes.get(id).get();
    }

    public static void registerData(String id, Supplier<IData<?>> data) {
        dataToRegister.put(id, data);
    }

    private static void registerDefaultData() {
        registerData(Alienized.asName("intData"), IntData::new);
        registerData(Alienized.asName("stringData"), StringData::new);
        registerData(Alienized.asName("itemStackData"), ItemStackData::new);
        registerData(Alienized.asName("booleanData"), BooleanData::new);
        registerData(Alienized.asName("doubleData"), DoubleData::new);
        registerData(Alienized.asName("floatData"), FloatData::new);
        registerData(Alienized.asName("longData"), LongData::new);
    }

}

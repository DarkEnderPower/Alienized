package com.darkenderpower.alienized;

import com.darkenderpower.alienized.foundation.registry.items.ItemBuilder;
import net.minecraft.item.Item;

import java.util.ArrayList;
import java.util.List;

public class AllItems {

    public static final List<Item> ITEMS = new ArrayList<>();

    public static final Item ALIEN_MIRROR = item("alien_mirror", new Item())
        .creativeTab(AllCreativeTabs.ALIENIZED_TAB)
        .stackSize(1)
        .register();

    private static ItemBuilder item(String name, Item item) {
        return new ItemBuilder(Alienized.asLocation("item_" + name), item);
    }
}

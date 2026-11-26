package com.darkenderpower.alienized.foundation.registry.items;

import com.darkenderpower.alienized.AllCreativeTabs;
import com.darkenderpower.alienized.AllItems;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.util.ResourceLocation;

public class ItemBuilder {

    private final ResourceLocation rc;
    private final Item item;

    private CreativeTabs creativeTab;
    private int maxStackSize = 64;
    private int maxDamage;

    public ItemBuilder(ResourceLocation rc, Item item) {
        this.rc = rc;
        this.item = item;
    }

    public ItemBuilder creativeTab(CreativeTabs creativeTab) {
        this.creativeTab = creativeTab;
        return this;
    }

    public ItemBuilder stackSize(int maxStackSize) {
        this.maxStackSize = maxStackSize;
        return this;
    }

    public ItemBuilder durability(int maxDamage) {
        this.maxDamage = maxDamage;
        return this;
    }

    public Item register() {
        item.setRegistryName(rc);
        item.setTranslationKey(rc.toString());

        item.setCreativeTab(creativeTab);
        item.setMaxStackSize(maxStackSize);
        item.setMaxDamage(maxDamage);

        if(creativeTab != null) {
            AllItems.ITEMS.add(item);
        }

        return item;
    }
}

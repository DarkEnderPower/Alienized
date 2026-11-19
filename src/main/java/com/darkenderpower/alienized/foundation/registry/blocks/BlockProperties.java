package com.darkenderpower.alienized.foundation.registry.blocks;

import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.util.ResourceLocation;

public record BlockProperties(
    ResourceLocation rc,
    Material material,
    float hardness,
    float resistance,
    int lightValue,
    SoundType soundType,
    CreativeTabs creativeTab,
    boolean registerItem) {
}

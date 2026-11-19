package com.darkenderpower.alienized.foundation.registry.blocks;

import com.darkenderpower.alienized.AllCreativeTabs;
import net.minecraft.block.Block;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.util.ResourceLocation;

import java.util.function.Consumer;
import java.util.function.Function;

public class BlockBuilder <B extends AlienizedBlock> {

    private final ResourceLocation rc;
    private final Function<BlockProperties, B> block;

    private Material material;
    private float hardness;
    private float resistance;
    private int lightValue;
    private SoundType soundType = SoundType.STONE;
    private boolean registerItem = false;
    private CreativeTabs creativeTab = AllCreativeTabs.ALIENIZED_TAB;

    public BlockBuilder(ResourceLocation rc, Function<BlockProperties, B> block) {
        this.rc = rc;
        this.block = block;
    }

    public BlockBuilder<B> initialProperties(Consumer<BlockBuilder<B>> blockBuilder) {
        blockBuilder.accept(this);
        return this;
    }

    public BlockBuilder<B> hardness(float blockHardness) {
        this.hardness = blockHardness;
        return this;
    }

    public BlockBuilder<B> resistance(float resistance) {
        this.resistance = resistance;
        return this;
    }

    public BlockBuilder<B> lightValue(int lightValue) {
        this.lightValue = lightValue;
        return this;
    }

    public BlockBuilder<B> material(Material material) {
        this.material = material;
        return this;
    }

    public BlockBuilder<B> soundType(SoundType soundType) {
        this.soundType = soundType;
        return this;
    }

    public BlockBuilder<B> item() {
        registerItem = true;
        return this;
    }

    public BlockBuilder<B> creativeTab(CreativeTabs creativeTab) {
        this.creativeTab = creativeTab;
        return this;
    }

    public Block register() {
        BlockProperties properties = new BlockProperties(
            rc,
            material,
            hardness,
            resistance,
            lightValue,
            soundType,
            creativeTab,
            registerItem);

        return block.apply(properties);
    }
}

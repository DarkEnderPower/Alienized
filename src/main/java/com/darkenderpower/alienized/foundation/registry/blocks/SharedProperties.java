package com.darkenderpower.alienized.foundation.registry.blocks;

import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;

import java.util.function.Consumer;

public class SharedProperties {

    public static <B extends AlienizedBlock> Consumer<BlockBuilder<B>> wood() {
        return (builder) -> builder
            .material(Material.WOOD)
            .hardness(2.0F)
            .resistance(5.0F)
            .soundType(SoundType.WOOD);
    }

    public static <B extends AlienizedBlock> Consumer<BlockBuilder<B>> stone() {
        return (builder) -> builder
            .material(Material.ROCK)
            .hardness(1.5F)
            .resistance(10.0F)
            .soundType(SoundType.STONE);
    }

    public static <B extends AlienizedBlock> Consumer<BlockBuilder<B>> metal() {
        return (builder) -> builder
            .material(Material.IRON)
            .hardness(5.0F)
            .resistance(10.0F)
            .soundType(SoundType.METAL);
    }

}

package com.darkenderpower.alienized;

import com.darkenderpower.alienized.foundation.registry.blocks.AlienizedBlock;
import com.darkenderpower.alienized.foundation.registry.blocks.BlockBuilder;
import com.darkenderpower.alienized.foundation.registry.blocks.BlockProperties;
import com.darkenderpower.alienized.foundation.registry.blocks.SharedProperties;
import net.minecraft.block.Block;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public class AllBlocks {

    public static final List<Block> BLOCKS = new ArrayList<>();

    public static final Block BLOCK_ABBA = block("abba", AlienizedBlock::new)
        .initialProperties(SharedProperties.stone())
        .item()
        .creativeTab(AllCreativeTabs.ALIENIZED_TAB)
        .register();

    private static <B extends AlienizedBlock> BlockBuilder<B> block(String name, Function<BlockProperties, B> block) {
        return new BlockBuilder<>(Alienized.asLocation("block_" + name), block);
    }

}

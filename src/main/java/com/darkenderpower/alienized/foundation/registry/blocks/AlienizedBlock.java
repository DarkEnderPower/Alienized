package com.darkenderpower.alienized.foundation.registry.blocks;

import com.darkenderpower.alienized.AllBlocks;
import com.darkenderpower.alienized.AllItems;
import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;

public class AlienizedBlock
    extends Block {

    public AlienizedBlock(BlockProperties properties) {
        super(properties.material());

        setRegistryName(properties.rc());
        setTranslationKey(properties.rc().toString());

        setHardness(properties.hardness());
        setResistance(properties.resistance());
        setLightLevel(properties.lightValue());
        setSoundType(properties.soundType());

        if(properties.creativeTab() != null) {
            setCreativeTab(properties.creativeTab());
        }

        if(properties.registerItem()) {
            AllBlocks.BLOCKS.add(this);
        }

        AllItems.ITEMS.add(new ItemBlock(this).setRegistryName(properties.rc()));
    }

}

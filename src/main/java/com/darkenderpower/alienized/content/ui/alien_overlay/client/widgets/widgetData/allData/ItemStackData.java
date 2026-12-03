package com.darkenderpower.alienized.content.ui.alien_overlay.client.widgets.widgetData.allData;

import com.darkenderpower.alienized.content.ui.alien_overlay.client.widgets.widgetData.AbstractData;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import org.jspecify.annotations.NonNull;

public class ItemStackData
    extends AbstractData<ItemStack> {

    @Override
    public void setData(@NonNull ItemStack stack) {
        data = stack.copy();
    }

    @Override
    public boolean compare(ItemStack other) {
        return ItemStack.areItemStacksEqualUsingNBTShareTag(data, other);
    }

    @Override
    public NBTTagCompound serializeNBT() {
        NBTTagCompound stackNbt = new NBTTagCompound();
        data.writeToNBT(stackNbt);
        NBTTagCompound nbt = new NBTTagCompound();
        nbt.setTag("itemStackData", stackNbt);
        return nbt;
    }

    @Override
    public void deserializeNBT(NBTTagCompound nbt) {
        data = new ItemStack((NBTTagCompound) nbt.getTag("itemStackData"));
    }

}

package com.darkenderpower.alienized.widgetsTest.widgetData;

import com.darkenderpower.alienized.Alienized;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;


public class ItemStackData
    extends AbstractData<ItemStack> {

    @Override
    public void setData(ItemStack stack) {
        data = stack.copy();
    }

    @Override
    public boolean compare(ItemStack other) {
        return ItemStack.areItemStacksEqualUsingNBTShareTag(data, other);
    }

    @Override
    public String getUniqueId() {
        return Alienized.asName("itemStackData");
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

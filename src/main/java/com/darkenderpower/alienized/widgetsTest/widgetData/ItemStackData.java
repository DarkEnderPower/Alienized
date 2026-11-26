package com.darkenderpower.alienized.widgetsTest.widgetData;

import com.darkenderpower.alienized.Alienized;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;


public class ItemStackData
    extends AbstractData<ItemStack> {

    private ItemStack itemStackData = ItemStack.EMPTY;

    public ItemStackData() {
    }

    public ItemStackData(ItemStack itemStackData) {
        this.itemStackData = itemStackData;
    }

    @Override
    public void setData(ItemStack stack) {
        itemStackData = stack.copy();
    }

    @Override
    public boolean compare(ItemStack other) {
        return ItemStack.areItemStacksEqualUsingNBTShareTag(itemStackData, other);
    }

    @Override
    public String getUniqueId() {
        return Alienized.asName("itemStackData");
    }

    @Override
    public NBTTagCompound serializeNBT() {
        NBTTagCompound stackNbt = new NBTTagCompound();
        itemStackData.writeToNBT(stackNbt);
        NBTTagCompound nbt = new NBTTagCompound();
        nbt.setTag("itemStackData", stackNbt);
        return nbt;
    }

    @Override
    public void deserializeNBT(NBTTagCompound nbt) {
        itemStackData = new ItemStack((NBTTagCompound) nbt.getTag("itemStackData"));
    }

}

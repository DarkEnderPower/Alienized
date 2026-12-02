package com.darkenderpower.alienized.test.widgetsTest;

import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.util.INBTSerializable;

public class BigItemStack implements INBTSerializable<NBTTagCompound> {

    private ItemStack stack = ItemStack.EMPTY;
    private int count;

    public BigItemStack() {
    }

    //todo Change to item?
    public BigItemStack(ItemStack stack, int count) {
        stack.setCount(1);
        this.stack = stack;
        this.count = count;
    }

    public ItemStack getItemStack() {
        if(count == 0) {
            return ItemStack.EMPTY;
        }

        ItemStack out = stack.copy();
        int c = Math.min(count, 64);
        out.setCount(c);
        shrink(c);

        return out;
    }

    public ItemStack getStack() {
        return stack;
    }

    public void setStack(ItemStack stack) {
        this.stack = stack;
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }

    public void grow(int quantity) {
        count += quantity;
    }

    public void shrink(int quantity) {
        count -= quantity;
        if(count < 0) {
            count = 0;
        }
    }

    @Override
    public NBTTagCompound serializeNBT() {
        NBTTagCompound stackNbt = new NBTTagCompound();
        stack.writeToNBT(stackNbt);

        NBTTagCompound nbt = new NBTTagCompound();
        nbt.setTag("itemStack", stackNbt);
        nbt.setInteger("count", count);

        return nbt;
    }

    @Override
    public void deserializeNBT(NBTTagCompound nbt) {
        stack = new ItemStack((NBTTagCompound) nbt.getTag("itemStack"));
        count = nbt.getInteger("count");
    }
}

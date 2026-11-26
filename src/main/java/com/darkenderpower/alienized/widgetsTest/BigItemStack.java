package com.darkenderpower.alienized.widgetsTest;

import net.minecraft.item.ItemStack;

public class BigItemStack {

    private ItemStack stack;
    private int count;

    public BigItemStack(ItemStack stack, int count) {
        stack.setCount(1);
        this.stack = stack;
        this.count = count;
    }

    //TODO DOCS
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
}

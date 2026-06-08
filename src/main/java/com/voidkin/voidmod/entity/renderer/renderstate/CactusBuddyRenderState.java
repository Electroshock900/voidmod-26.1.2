package com.voidkin.voidmod.entity.renderer.renderstate;

import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class CactusBuddyRenderState extends LivingEntityRenderState {
    public ItemStack stackInHand;
    public boolean isHolding;

    public CactusBuddyRenderState(){
        this.stackInHand = ItemStack.EMPTY;
    }

}

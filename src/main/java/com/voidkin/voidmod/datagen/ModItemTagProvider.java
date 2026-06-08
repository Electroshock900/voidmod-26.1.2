package com.voidkin.voidmod.datagen;

import com.voidkin.voidmod.VoidMod;
import com.voidkin.voidmod.item.ModItems;
import com.voidkin.voidmod.tags.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.ItemTags;
import net.neoforged.neoforge.common.data.ItemTagsProvider;

import java.util.concurrent.CompletableFuture;

public class ModItemTagProvider extends ItemTagsProvider {
    public ModItemTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, VoidMod.MODID);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {

        tag(ModTags.Items.TRANSFORMABLE_ITEMS)
                .add(ModItems.DARK_SHARDS.get());

        tag(ModTags.Items.DARKNESS_REPAIRABLES)
                .add(ModItems.DARK_SHARDS.get());

        //tag(ItemTags.SWORDS)

        tag(ItemTags.HEAD_ARMOR).add(ModItems.DARK_HELMET.get());
        tag(ItemTags.CHEST_ARMOR).add(ModItems.DARK_CHESTPLATE.get());
        tag(ItemTags.LEG_ARMOR).add(ModItems.DARK_LEGGINGS.get());
        tag(ItemTags.FOOT_ARMOR).add(ModItems.DARK_BOOTS.get());

    }
}

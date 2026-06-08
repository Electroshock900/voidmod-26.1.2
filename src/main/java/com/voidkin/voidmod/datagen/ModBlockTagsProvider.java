package com.voidkin.voidmod.datagen;

import com.voidkin.voidmod.VoidMod;
import com.voidkin.voidmod.block.ModBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagsProvider extends BlockTagsProvider {
    public ModBlockTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, String modId) {
        super(output, lookupProvider, VoidMod.MODID);
    }
public ModBlockTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, VoidMod.MODID);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ModBlocks.DARK_SHARD_ORE.get())
                .add(ModBlocks.DEEPSLATE_DARK_SHARD_ORE.get())
                .add(ModBlocks.NETHER_DARK_SHARD_ORE.get())
                .add(ModBlocks.DARK_SHARD_BLOCK.get());
        tag(BlockTags.NEEDS_IRON_TOOL)
                .add(ModBlocks.DARK_SHARD_ORE.get())
                .add(ModBlocks.DEEPSLATE_DARK_SHARD_ORE.get())
                .add(ModBlocks.NETHER_DARK_SHARD_ORE.get())
                .add(ModBlocks.DARK_SHARD_BLOCK.get());
    }

}

package com.voidkin.voidmod.datagen;

import com.voidkin.voidmod.block.ModBlocks;
import com.voidkin.voidmod.item.ModItems;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.entries.LootPoolEntryContainer;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;

import java.util.Set;

public class ModBlockLootTableProvider extends BlockLootSubProvider {
    public ModBlockLootTableProvider(HolderLookup.Provider registries) {
            super(Set.of(), FeatureFlags.REGISTRY.allFlags(), registries);
        }

    @Override
    protected void generate() {
        add(ModBlocks.DARK_SHARD_ORE.get(), createOreDrop(ModBlocks.DARK_SHARD_ORE.get(), ModItems.DARK_SHARDS.get()));

        dropSelf(ModBlocks.BLOCK1.get());

        dropSelf(ModBlocks.DARK_SHARD_BLOCK.get());
        //dropSelf(ModBlocks.NETHER_DARK_SHARD_ORE.get());
        //dropSelf(ModBlocks.DEEPSLATE_DARK_SHARD_ORE.get());
        add(ModBlocks.DEEPSLATE_DARK_SHARD_ORE.get(),createMultipleOreDrops(ModBlocks.DEEPSLATE_DARK_SHARD_ORE.get(),ModItems.DARK_SHARDS.get(), 4,13));
        add(ModBlocks.NETHER_DARK_SHARD_ORE.get(),createMultipleOreDrops(ModBlocks.NETHER_DARK_SHARD_ORE.get(),ModItems.DARK_SHARDS.get(), 4,13));

    }

    protected LootTable.Builder createMultipleOreDrops(Block block, Item item, float minDrops, float maxDrops) {
        HolderLookup.RegistryLookup<Enchantment> enchantments = this.registries.lookupOrThrow(Registries.ENCHANTMENT);
        return this.createSilkTouchDispatchTable(block, this.applyExplosionDecay(block,
                LootItem.lootTableItem(item)
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(minDrops, maxDrops)))
                        .apply(ApplyBonusCount.addOreBonusCount(enchantments.getOrThrow(Enchantments.FORTUNE)))));
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return ModBlocks.BLOCKS.getEntries().stream().map(Holder::value)::iterator;
    }
}

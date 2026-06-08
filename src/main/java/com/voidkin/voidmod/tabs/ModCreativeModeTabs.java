package com.voidkin.voidmod.tabs;

import com.voidkin.voidmod.VoidMod;
import com.voidkin.voidmod.block.ModBlocks;
import com.voidkin.voidmod.item.ModItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, VoidMod.MODID);

    public static final Supplier<CreativeModeTab> VOID_BLOCKS = CREATIVE_MODE_TABS.register("void_blocks_tab",
            ()-> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.ITEM1.get()))
                    .title(Component.translatable("creativetab.voidmod.void_blocks"))
                    .displayItems(((itemDisplayParameters, output) -> {
                        output.accept(ModBlocks.DARK_SHARD_ORE);
                        output.accept(ModBlocks.DEEPSLATE_DARK_SHARD_ORE);
                        output.accept(ModBlocks.RAW_DARK_SHARD_BLOCK);
                        output.accept(ModBlocks.NETHER_DARK_SHARD_ORE);
                        output.accept(ModBlocks.DARK_SHARD_BLOCK);
                        output.accept(ModBlocks.DARK_WOOD);
                        output.accept(ModBlocks.DARK_PLANKS);
                        output.accept(ModBlocks.DARK_STAIRS);
                        output.accept(ModBlocks.DARK_SLAB);
                        output.accept(ModBlocks.DARK_BUTTON);
                        output.accept(ModBlocks.DARK_PRESSURE_PLATE);
                        output.accept(ModBlocks.DARK_DOOR);
                        output.accept(ModBlocks.DARK_TRAPDOOR);
                        output.accept(ModBlocks.DARK_FENCE);
                        output.accept(ModBlocks.DARK_FENCE_GATE);
                        output.accept(ModBlocks.DARK_WALL);

                    }))
                    .build());

    public static final Supplier<CreativeModeTab> VOID_ITEMS = CREATIVE_MODE_TABS.register("void_items_tab",
            ()-> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.ITEM1.get()))
                    .title(Component.translatable("creativetab.voidmod.void_items"))
                    .displayItems(((itemDisplayParameters, output) -> {
                        output.accept(ModItems.ITEM1);
                        output.accept(ModItems.CACTUS_SPINE);
                        output.accept(ModItems.ARES_BOW);
                        output.accept(ModItems.ARES_ARROW);
                        output.accept(ModItems.DARK_SHARDS);
                        output.accept(ModItems.DARK_SWORD);
                        output.accept(ModItems.DARK_PICKAXE);
                        output.accept(ModItems.DARK_AXE);
                        output.accept(ModItems.DARK_SHOVEL);
                        output.accept(ModItems.DARK_HOE);
                        output.accept(ModItems.DARK_PAXEL);
                        output.accept(ModItems.DARK_HELMET);
                        output.accept(ModItems.DARK_HAMMER);
                        output.accept(ModItems.DARK_CHESTPLATE);
                        output.accept(ModItems.DARK_LEGGINGS);
                        output.accept(ModItems.DARK_BOOTS);
                        output.accept(ModItems.DARK_HORSE_ARMOR);
                        output.accept(ModItems.DARK_WOLF_ARMOR);


                    }))
                    .build());





    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}

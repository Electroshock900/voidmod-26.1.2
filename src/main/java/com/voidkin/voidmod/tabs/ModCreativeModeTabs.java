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
                        output.accept(ModBlocks.NETHER_DARK_SHARD_ORE);
                        output.accept(ModBlocks.DARK_SHARD_BLOCK);

                    }))
                    .build());

    public static final Supplier<CreativeModeTab> VOID_ITEMS = CREATIVE_MODE_TABS.register("void_items_tab",
            ()-> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.ITEM1.get()))
                    .title(Component.translatable("creativetab.voidmod.void_items"))
                    .displayItems(((itemDisplayParameters, output) -> {
                        output.accept(ModItems.ITEM1);
                    }))
                    .build());





    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}

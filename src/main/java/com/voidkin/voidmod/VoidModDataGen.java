package com.voidkin.voidmod;

import com.voidkin.voidmod.datagen.*;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.Collections;
import java.util.List;

@EventBusSubscriber(modid = VoidMod.MODID)
public class VoidModDataGen {
    @SubscribeEvent
    public static void gatherClientData(GatherDataEvent.Client event){
        DataGenerator generator = event.getGenerator();
        PackOutput packOutput = generator.getPackOutput();
        var lookUpProvider = event.getLookupProvider();
                generator.addProvider(true, new ModModelProvider(packOutput));
                generator.addProvider(true, new ModBlockTagsProvider(packOutput,lookUpProvider));
                generator.addProvider(true, new LootTableProvider(packOutput, Collections.emptySet(),
                        List.of(new LootTableProvider.SubProviderEntry(ModBlockLootTableProvider::new, LootContextParamSets.BLOCK)), lookUpProvider));

                generator.addProvider(true, new ModRecipeProvider.Runner(packOutput, lookUpProvider));
                generator.addProvider(true, new ModItemTagProvider(packOutput,lookUpProvider));

                generator.addProvider(true, new ModEquipmentAsset(packOutput));
    }
}

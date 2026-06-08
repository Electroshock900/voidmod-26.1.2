package com.voidkin.voidmod.datagen;

import com.voidkin.voidmod.VoidMod;
import com.voidkin.voidmod.block.ModBlocks;
import com.voidkin.voidmod.block.custom.VoidLampBlock;
import com.voidkin.voidmod.item.ModArmorMaterials;
import com.voidkin.voidmod.item.ModItems;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.data.models.model.TexturedModel;
import net.minecraft.data.PackOutput;

public class ModModelProvider extends ModelProvider {
    public ModModelProvider(PackOutput output) {
        super(output, VoidMod.MODID);
    }


    @Override
    protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
        itemModels.generateFlatItem(ModItems.ITEM1.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.DARK_PAXEL.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.DARK_HAMMER.get(), ModelTemplates.FLAT_ITEM);

        itemModels.generateFlatItem(ModItems.DARK_SHARDS.get(), ModelTemplates.FLAT_ITEM);

        /* BLOCKS */
        blockModels.createTrivialCube(ModBlocks.BLOCK1.get());
        blockModels.createTrivialCube(ModBlocks.DARK_SHARD_ORE.get());
        blockModels.createTrivialCube(ModBlocks.DEEPSLATE_DARK_SHARD_ORE.get());
        blockModels.createTrivialCube(ModBlocks.NETHER_DARK_SHARD_ORE.get());
        blockModels.createTrivialCube(ModBlocks.DARK_SHARD_BLOCK.get());

        itemModels.generateTrimmableItem(ModItems.DARK_HELMET.get(), ModArmorMaterials.DARKNESS_KEY, ItemModelGenerators.TRIM_PREFIX_HELMET, false);
        itemModels.generateTrimmableItem(ModItems.DARK_CHESTPLATE.get(), ModArmorMaterials.DARKNESS_KEY, ItemModelGenerators.TRIM_PREFIX_CHESTPLATE, false);
        itemModels.generateTrimmableItem(ModItems.DARK_LEGGINGS.get(), ModArmorMaterials.DARKNESS_KEY, ItemModelGenerators.TRIM_PREFIX_LEGGINGS, false);
        itemModels.generateTrimmableItem(ModItems.DARK_BOOTS.get(), ModArmorMaterials.DARKNESS_KEY, ItemModelGenerators.TRIM_PREFIX_BOOTS, false);

        itemModels.generateFlatItem(ModItems.DARK_WOLF_ARMOR.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.DARK_HORSE_ARMOR.get(), ModelTemplates.FLAT_ITEM);

        blockModels.family(ModBlocks.DARK_PLANKS.get())
                .stairs(ModBlocks.DARK_STAIRS.get())
                .slab(ModBlocks.DARK_SLAB.get())
                .pressurePlate(ModBlocks.DARK_PRESSURE_PLATE.get())
                .button(ModBlocks.DARK_BUTTON.get())
                .fence(ModBlocks.DARK_FENCE.get())
                .fenceGate(ModBlocks.DARK_FENCE_GATE.get())
                .wall(ModBlocks.DARK_WALL.get())
                .door(ModBlocks.DARK_DOOR.get())
                .trapdoor(ModBlocks.DARK_TRAPDOOR.get());

        blockModels.blockStateOutput.accept(
                MultiVariantGenerator.dispatch(ModBlocks.VOID_LAMP.get())
                        .with(BlockModelGenerators.createBooleanModelDispatch(VoidLampBlock.CLICKED,
                                BlockModelGenerators.plainVariant(blockModels.createSuffixedVariant(ModBlocks.VOID_LAMP.get(), "_on", ModelTemplates.CUBE_ALL, TextureMapping::cube)),
                                BlockModelGenerators.plainVariant(TexturedModel.CUBE.create(ModBlocks.VOID_LAMP.get(), blockModels.modelOutput))
                                ))
        );
    }
}

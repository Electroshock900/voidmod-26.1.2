package com.voidkin.voidmod.block;

import com.voidkin.voidmod.VoidMod;
import com.voidkin.voidmod.block.custom.VoidLampBlock;
import com.voidkin.voidmod.item.ModItems;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Function;


public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(VoidMod.MODID);

    public static final DeferredBlock<Block> DARK_SHARD_ORE = registerBlock("dark_shard_ore",
            properties -> new DropExperienceBlock(UniformInt.of(2,4), properties.strength(4f)
                    .requiresCorrectToolForDrops().sound(SoundType.AMETHYST)));
    public static final DeferredBlock<Block> DEEPSLATE_DARK_SHARD_ORE = registerBlock("deepslate_dark_shard_ore",
            properties -> new DropExperienceBlock(UniformInt.of(2,4), properties.strength(5f)
                    .requiresCorrectToolForDrops().sound(SoundType.AMETHYST)));
    public static final DeferredBlock<Block> NETHER_DARK_SHARD_ORE = registerBlock("nether_dark_shard_ore",
            properties -> new DropExperienceBlock(UniformInt.of(2,4), properties.strength(3f)
                    .requiresCorrectToolForDrops().sound(SoundType.AMETHYST)));

    public static final DeferredBlock<Block> DARK_SHARD_BLOCK = registerBlock("dark_shard_block",
            properties -> new Block(properties.strength(6f)
                    .requiresCorrectToolForDrops().sound(SoundType.BONE_BLOCK)));
    public static final DeferredBlock<Block> RAW_DARK_SHARD_BLOCK = registerBlock("raw_dark_shard_block",
            properties -> new Block(properties.strength(4f)
                    .requiresCorrectToolForDrops().sound(SoundType.BONE_BLOCK)));


/* DARK WOOD STUFF */
    public static final DeferredBlock<Block> DARK_WOOD = registerBlock("dark_wood",
            properties -> new Block(properties.strength(2f, 3f)
                    .requiresCorrectToolForDrops().sound(SoundType.WOOD)));

    public static final DeferredBlock<Block> DARK_PLANKS = registerBlock("dark_planks",
            properties -> new Block(properties.strength(2f, 3f).sound(SoundType.WOOD)));

    public static final DeferredBlock<Block> DARK_STAIRS = registerBlock("dark_stairs",
            properties -> new StairBlock(ModBlocks.DARK_PLANKS.get().defaultBlockState(),
                    properties.strength(2f).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> DARK_SLAB = registerBlock("dark_slab",
            properties -> new SlabBlock(properties.strength(2f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> DARK_PRESSURE_PLATE = registerBlock("dark_pressure_plate",
            properties -> new PressurePlateBlock(BlockSetType.IRON,
                    properties.strength(2f).requiresCorrectToolForDrops().forceSolidOn().noCollision().pushReaction(PushReaction.DESTROY)));
    public static final DeferredBlock<Block> DARK_BUTTON = registerBlock("dark_button",
            properties -> new ButtonBlock(BlockSetType.IRON, 20,
                    properties.strength(2f).requiresCorrectToolForDrops().noCollision().pushReaction(PushReaction.DESTROY)));

    public static final DeferredBlock<Block> DARK_FENCE = registerBlock("dark_fence",
            properties -> new FenceBlock(properties.strength(2f).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> DARK_FENCE_GATE = registerBlock("dark_fence_gate",
            properties -> new FenceGateBlock(WoodType.DARK_OAK, properties.strength(2f).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> DARK_WALL = registerBlock("dark_wall",
            properties -> new WallBlock(properties.strength(2f).requiresCorrectToolForDrops().forceSolidOn()));

    public static final DeferredBlock<Block> DARK_DOOR = registerBlock("dark_door",
            properties -> new DoorBlock(BlockSetType.DARK_OAK, properties.strength(2f)
                    .requiresCorrectToolForDrops().noOcclusion().pushReaction(PushReaction.DESTROY)));
    public static final DeferredBlock<Block> DARK_TRAPDOOR = registerBlock("dark_trapdoor",
            properties -> new TrapDoorBlock(BlockSetType.DARK_OAK, properties.strength(2f)
                    .requiresCorrectToolForDrops().noOcclusion().isValidSpawn(Blocks::never)));




    public static final DeferredBlock<Block> VOID_LAMP = registerBlock("zircon_lamp",
            properties -> new VoidLampBlock(properties.strength(2f)
                    .requiresCorrectToolForDrops().lightLevel(state -> state.getValue(VoidLampBlock.CLICKED) ? 15 : 0)));

    public static final DeferredBlock<Block> BLOCK1 = registerBlock("block1",
            properties -> new Block(properties.strength(7f)
                    .requiresCorrectToolForDrops().sound(SoundType.METAL)));


    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Function<BlockBehaviour.Properties, T> function) {
        DeferredBlock<T> toReturn = BLOCKS.registerBlock(name, function);
        registerBlockItem(name, toReturn);
        return toReturn;
    }
    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block){
        ModItems.ITEMS.registerItem(name, properties -> new BlockItem(block.get(), properties.useBlockDescriptionPrefix()));
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}

package com.voidkin.voidmod.tags;

import com.voidkin.voidmod.VoidMod;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class ModTags {
    public static class Blocks {
        public static final TagKey<Block> NEEDS_DARK_TOOL = createTag("needs_dark_tool");
        public static final TagKey<Block> INCORRECT_FOR_DARK_TOOL = createTag("incorrect_for_dark_tool");
        public static final TagKey<Block> INCORRECT_FOR_CACTUS_TOOL = createTag("incorrect_for_cactus_tool");
        public static final TagKey<Block> PAXEL_MINEABLE = createTag("mineable/paxel");

        private static TagKey<Block> createTag(String name) {
            return BlockTags.create(Identifier.fromNamespaceAndPath(VoidMod.MODID, name));
        }
    }

    public static class Items {
        public static final TagKey<Item> TRANSFORMABLE_ITEMS = createTag("transformable_items");
        public static final TagKey<Item> DARKNESS_REPAIRABLES = createTag("darkness_repairables");
        public static final TagKey<Item> CACTUS_REPAIRABLES = createTag("cactus_repairables");

        private static TagKey<Item> createTag(String name) {
            return ItemTags.create(Identifier.fromNamespaceAndPath(VoidMod.MODID, name));
        }
    }
}

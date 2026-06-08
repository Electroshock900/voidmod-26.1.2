package com.voidkin.voidmod.datagen;

import com.voidkin.voidmod.VoidMod;
import com.voidkin.voidmod.block.ModBlocks;
import com.voidkin.voidmod.item.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.SimpleCookingRecipeBuilder;
import net.minecraft.world.item.crafting.AbstractCookingRecipe;
import net.minecraft.world.item.crafting.CookingBookCategory;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends RecipeProvider {
    public ModRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
        super(registries, output);
    }

    public static class Runner extends RecipeProvider.Runner{

        public Runner(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> registries) {
            super(packOutput, registries);
        }

        @Override
        protected RecipeProvider createRecipeProvider(HolderLookup.Provider provider, RecipeOutput recipeOutput) {
            return new ModRecipeProvider(provider, recipeOutput);
        }

        @Override
        public String getName() {
            return "Void Mod Recipies";
        }
    }
    @Override
    protected void buildRecipes() {
    //nineBlockStorageRecipes(RecipeCategory.MISC, ModItems.DARK_SHARDS, RecipeCategory.BUILDING_BLOCKS, ModBlocks.DARK_SHARD_BLOCK, getSimpleRecipeName(ModBlocks.DARK_SHARD_BLOCK), VoidMod.MODID + ":" + getSimpleRecipeName(ModBlocks.DARK_SHARD_BLOCK), getSimpleRecipeName(ModItems.DARK_SHARDS), VoidMod.MODID + ":" + getSimpleRecipeName(ModItems.DARK_SHARDS));
        shaped(RecipeCategory.MISC, ModBlocks.DARK_SHARD_BLOCK.get())
                .pattern("###")
                .pattern("###")
                .pattern("###")
                .define('#', ModItems.DARK_SHARDS.get())
                .unlockedBy(getHasName(ModItems.DARK_SHARDS.get()), has(ModItems.DARK_SHARDS.get()))
                .group("dark_shards")
                .save(output);

        shapeless(RecipeCategory.MISC, ModItems.DARK_SHARDS.get(), 9)
                .requires(ModBlocks.DARK_SHARD_BLOCK)
                .unlockedBy(getHasName(ModBlocks.DARK_SHARD_BLOCK.get()),has(ModBlocks.DARK_SHARD_BLOCK))
                .group("dark_shards")
                .save(output);

        stairBuilder(ModBlocks.DARK_STAIRS.get(), Ingredient.of(ModBlocks.DARK_PLANKS.get()))
                .group("dark_planks")
                .unlockedBy(getHasName(ModBlocks.DARK_PLANKS.get()), has(ModBlocks.DARK_PLANKS.get()))
                .save(output);
        slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DARK_SLAB.get(), ModBlocks.DARK_PLANKS.get());

        buttonBuilder(ModBlocks.DARK_BUTTON.get(), Ingredient.of(ModItems.DARK_SHARDS))
                .group("dark_planks")
                .unlockedBy(getHasName(ModBlocks.DARK_PLANKS.get()), has(ModBlocks.DARK_PLANKS.get()))
                .save(output);
        pressurePlate(ModBlocks.DARK_PRESSURE_PLATE.get(), ModBlocks.DARK_PLANKS.get());

        fenceBuilder(ModBlocks.DARK_FENCE.get(), Ingredient.of(ModBlocks.DARK_PLANKS.get()))
                .group("dark_planks")
                .unlockedBy(getHasName(ModBlocks.DARK_PLANKS.get()), has(ModBlocks.DARK_PLANKS.get()))
                .save(output);
        fenceGateBuilder(ModBlocks.DARK_FENCE_GATE.get(), Ingredient.of(ModBlocks.DARK_PLANKS.get()))
                .group("dark_planks")
                .unlockedBy(getHasName(ModBlocks.DARK_PLANKS.get()), has(ModBlocks.DARK_PLANKS.get()))
                .save(output);
        wall(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DARK_WALL.get(), ModBlocks.DARK_PLANKS.get());

        doorBuilder(ModBlocks.DARK_DOOR.get(), Ingredient.of(ModBlocks.DARK_PLANKS.get()))
                .group("dark_planks")
                .unlockedBy(getHasName(ModBlocks.DARK_PLANKS.get()), has(ModBlocks.DARK_PLANKS.get()))
                .save(output);
        trapdoorBuilder(ModBlocks.DARK_TRAPDOOR.get(), Ingredient.of(ModBlocks.DARK_SHARD_BLOCK.get()))
                .group("dark_planks")
                .unlockedBy(getHasName(ModBlocks.DARK_SHARD_BLOCK.get()), has(ModBlocks.DARK_SHARD_BLOCK.get()))
                .save(output);





        List<ItemLike> DARK_SHARD_SMELTABLES = List.of(ModBlocks.DARK_SHARD_ORE,
                ModBlocks.DEEPSLATE_DARK_SHARD_ORE, ModBlocks.NETHER_DARK_SHARD_ORE,
                ModItems.RAW_DARK_SHARDS);

        oreSmelting(DARK_SHARD_SMELTABLES, RecipeCategory.MISC, CookingBookCategory.MISC, ModItems.DARK_SHARDS.get(), 0.25f, 200, "dark_shards");
        oreBlasting(DARK_SHARD_SMELTABLES, RecipeCategory.MISC, CookingBookCategory.MISC, ModItems.DARK_SHARDS.get(), 0.25f, 100, "dark_shards");
        oreSmelting(List.of(ModBlocks.RAW_DARK_SHARD_BLOCK), RecipeCategory.MISC, CookingBookCategory.MISC, ModBlocks.DARK_SHARD_BLOCK.get(),2.0f, 300, "dark_shards");
        oreBlasting(List.of(ModBlocks.RAW_DARK_SHARD_BLOCK), RecipeCategory.MISC, CookingBookCategory.MISC, ModBlocks.DARK_SHARD_BLOCK.get(),2.0f, 150, "dark_shards");



    }

    @Override
    protected <T extends AbstractCookingRecipe> void oreCooking(AbstractCookingRecipe.Factory<T> factory, List<ItemLike> smeltables,
                                                                RecipeCategory craftingCategory, CookingBookCategory cookingCategory, ItemLike result,
                                                                float experience, int cookingTime, String group, String fromDesc) {
        for(ItemLike itemlike : smeltables) {
            SimpleCookingRecipeBuilder.generic(Ingredient.of(itemlike), craftingCategory, cookingCategory, result, experience, cookingTime, factory).group(group).unlockedBy(getHasName(itemlike), has(itemlike))
                    .save(output, VoidMod.MODID + ":" + getItemName(result) + fromDesc + "_" + getItemName(itemlike));
        }
    }
}

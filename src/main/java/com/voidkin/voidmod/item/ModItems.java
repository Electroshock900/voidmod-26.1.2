package com.voidkin.voidmod.item;

import com.voidkin.voidmod.VoidMod;
import com.voidkin.voidmod.item.custom.AresBowItem;
import com.voidkin.voidmod.item.custom.HammerItem;
import com.voidkin.voidmod.item.custom.PaxelItem;
import com.voidkin.voidmod.item.custom.projectiles.AresArrowItem;
import com.voidkin.voidmod.item.custom.projectiles.Cactus_Spine_Item;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ShovelItem;
import net.minecraft.world.item.equipment.ArmorType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(VoidMod.MODID);

    public static final DeferredItem<Item> ITEM1 = ITEMS.registerSimpleItem("item1");
    public static final DeferredItem<Item> RAW_DARK_SHARDS = ITEMS.registerSimpleItem("raw_dark_shards");
    public static final DeferredItem<Item> DARK_SHARDS = ITEMS.registerSimpleItem("dark_shards");


/* TOOLS */
    public static final DeferredItem<Item> DARK_SWORD = ITEMS.registerItem("dark_sword",
            properties -> new Item(properties.sword(ModToolMaterials.DARKNESS, 3f, -2.4f)));
    public static final DeferredItem<Item> DARK_PICKAXE = ITEMS.registerItem("dark_pickaxe",
            properties -> new Item(properties.pickaxe(ModToolMaterials.DARKNESS, 1f, -2.8f)));
    public static final DeferredItem<Item> DARK_SHOVEL = ITEMS.registerItem("dark_shovel",
            properties -> new ShovelItem(ModToolMaterials.DARKNESS, 1.5f, -3f, properties));
    public static final DeferredItem<Item> DARK_AXE = ITEMS.registerItem("dark_axe",
            properties -> new AxeItem(ModToolMaterials.DARKNESS, 6f, -3.2f, properties));
    public static final DeferredItem<Item> DARK_HOE = ITEMS.registerItem("dark_hoe",
            properties -> new HoeItem(ModToolMaterials.DARKNESS, 0f, -3f, properties));

    public static final DeferredItem<Item> DARK_PAXEL = ITEMS.registerItem("dark_paxel",
            properties -> new PaxelItem(ModToolMaterials.DARKNESS, 4f, -2.6f, properties));
    public static final DeferredItem<Item> DARK_HAMMER = ITEMS.registerItem("dark_hammer",
            properties -> new HammerItem(properties.pickaxe(ModToolMaterials.DARKNESS, 7f, -3.4F),1));


/* ARMOR */
    public static final DeferredItem<Item> DARK_HELMET = ITEMS.registerItem("dark_helmet",
            properties -> new Item(properties.humanoidArmor(ModArmorMaterials.DARKNESS_ARMOR_MATERIAL, ArmorType.HELMET)));
    public static final DeferredItem<Item> DARK_CHESTPLATE = ITEMS.registerItem("dark_chestplate",
            properties -> new Item(properties.humanoidArmor(ModArmorMaterials.DARKNESS_ARMOR_MATERIAL, ArmorType.CHESTPLATE)));
    public static final DeferredItem<Item> DARK_LEGGINGS = ITEMS.registerItem("dark_leggings",
            properties -> new Item(properties.humanoidArmor(ModArmorMaterials.DARKNESS_ARMOR_MATERIAL, ArmorType.LEGGINGS)));
    public static final DeferredItem<Item> DARK_BOOTS = ITEMS.registerItem("dark_boots",
            properties -> new Item(properties.humanoidArmor(ModArmorMaterials.DARKNESS_ARMOR_MATERIAL, ArmorType.BOOTS)));

    public static final DeferredItem<Item> DARK_WOLF_ARMOR = ITEMS.registerItem("dark_wolf_armor",
            properties -> new Item(properties.wolfArmor(ModArmorMaterials.DARKNESS_ARMOR_MATERIAL))
            );
    public static final DeferredItem<Item> DARK_HORSE_ARMOR = ITEMS.registerItem("dark_horse_armor",
            properties -> new Item(properties.horseArmor(ModArmorMaterials.DARKNESS_ARMOR_MATERIAL))
            );


    public static final DeferredItem<Item> CACTUS_SPINE = ITEMS.registerItem("cactus_spine",
            //properties -> new Cactus_Spine_Item(properties.stacksTo(64)));
            Cactus_Spine_Item::new,properties -> properties);

    public static final DeferredItem<Item> ARES_BOW = ITEMS.registerItem("ares_bow",
            properties -> new AresBowItem(properties.stacksTo(1)));

    public static final DeferredItem<Item> ARES_ARROW = ITEMS.registerItem("ares_arrow",
            AresArrowItem::new, properties -> properties.stacksTo(32));


    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}

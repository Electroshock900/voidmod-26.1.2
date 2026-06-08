package com.voidkin.voidmod.item;

import com.voidkin.voidmod.tags.ModTags;
import net.minecraft.world.item.ToolMaterial;

public class ModToolMaterials {
    public static final ToolMaterial DARKNESS = new ToolMaterial(ModTags.Blocks.INCORRECT_FOR_DARK_TOOL,
            1300, 3f, 3f, 27, ModTags.Items.DARKNESS_REPAIRABLES);
    public static final ToolMaterial CACTUS = new ToolMaterial(ModTags.Blocks.INCORRECT_FOR_CACTUS_TOOL,
            500, 3.0f, 2.0f, 7, ModTags.Items.CACTUS_REPAIRABLES);
}

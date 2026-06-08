package com.voidkin.voidmod;

import com.voidkin.voidmod.entity.ModEntities;
import com.voidkin.voidmod.entity.model.AresArrowModel;
import com.voidkin.voidmod.entity.model.CactusSpineModel;
import com.voidkin.voidmod.entity.model.Cactus_Buddy_Model;
import com.voidkin.voidmod.entity.renderer.AresArrowRenderer;
import com.voidkin.voidmod.entity.renderer.CactusSpineRenderer;
import com.voidkin.voidmod.entity.renderer.Cactus_Buddy_Renderer;
import com.voidkin.voidmod.item.ModItems;
import com.voidkin.voidmod.item.custom.projectiles.Cactus_Spine_Item;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.ComputeFovModifierEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

// This class will not load on dedicated servers. Accessing client side code from here is safe.
@Mod(value = VoidMod.MODID, dist = Dist.CLIENT)
// You can use EventBusSubscriber to automatically register all static methods in the class annotated with @SubscribeEvent
@EventBusSubscriber(modid = VoidMod.MODID, value = Dist.CLIENT)
public class VoidModClient {
    public VoidModClient(ModContainer container) {
        // Allows NeoForge to create a config screen for this mod's configs.
        // The config screen is accessed by going to the Mods screen > clicking on your mod > clicking on config.
        // Do not forget to add translations for your config options to the en_us.json file.
        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
    }

    @SubscribeEvent
    static void onClientSetup(FMLClientSetupEvent event) {
        // Some client setup code
        VoidMod.LOGGER.info("HELLO FROM CLIENT SETUP");
        VoidMod.LOGGER.info("MINECRAFT NAME >> {}", Minecraft.getInstance().getUser().getName());
    }

    @SubscribeEvent
    public static void onComputeFovModifierEvent(ComputeFovModifierEvent event) {
        if (event.getPlayer().isUsingItem() && event.getPlayer().getUseItem().getItem() == ModItems.ARES_BOW.get()) {
            float fovModifier = 1f;
            int ticksUsingItem = event.getPlayer().getTicksUsingItem();
            float scale = Math.min(ticksUsingItem / 20.0F, 1.0F);
            fovModifier *= 1.0F - Mth.square(scale) * 0.15F;
            event.setNewFovModifier(Mth.lerp(Minecraft.getInstance().options.fovEffectScale().get().floatValue(), 1.0F, fovModifier));
        }
    }

    @SubscribeEvent // on the mod event bus only on the physical client
    public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
        // Add our layer here.
        event.registerLayerDefinition(Cactus_Buddy_Model.LAYER_LOCATION, Cactus_Buddy_Model::createBodyLayer);
        event.registerLayerDefinition(AresArrowModel.LAYER, AresArrowModel::createBodyLayer);
        event.registerLayerDefinition(CactusSpineModel.LAYER, CactusSpineModel::createBodyLayer);
    }

    @SubscribeEvent // on the mod event bus only on the physical client
    public static void registerEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.CACTUS_BUDDY.get(), Cactus_Buddy_Renderer::new);
        event.registerEntityRenderer(ModEntities.ARES_ARROW.get(), AresArrowRenderer::new);
        event.registerEntityRenderer(ModEntities.CACTUS_SPINE.get(), CactusSpineRenderer::new);

    }
}
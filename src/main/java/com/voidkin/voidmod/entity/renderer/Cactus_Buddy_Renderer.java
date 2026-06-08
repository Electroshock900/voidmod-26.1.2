package com.voidkin.voidmod.entity.renderer;

import com.google.common.collect.Maps;

import com.voidkin.voidmod.VoidMod;

import com.voidkin.voidmod.entity.custom.Cactus_Buddy;
import com.voidkin.voidmod.entity.model.Cactus_Buddy_Model;
import com.voidkin.voidmod.entity.renderer.renderstate.CactusBuddyRenderState;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;

import com.voidkin.voidmod.entity.variants.CactusBuddyVariant;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Util;

import java.util.Map;

public class Cactus_Buddy_Renderer extends MobRenderer<Cactus_Buddy, CactusBuddyRenderState, Cactus_Buddy_Model> {
    public Cactus_Buddy_Renderer(EntityRendererProvider.Context context){
        super(context, new Cactus_Buddy_Model(context.bakeLayer(Cactus_Buddy_Model.LAYER_LOCATION)),0.4F);
    }

    @Override
    public CactusBuddyRenderState createRenderState() {
        return new CactusBuddyRenderState();
    }

    private static final Map<CactusBuddyVariant, Identifier> LOCATION_BY_VARIANT =
            Util.make(Maps.newEnumMap(CactusBuddyVariant.class), map -> {
                map.put(CactusBuddyVariant.REGULAR,
                        Identifier.fromNamespaceAndPath(VoidMod.MODID, "textures/entity/custom/cactus_buddy.png"));
                map.put(CactusBuddyVariant.BLOOD,
                        Identifier.fromNamespaceAndPath(VoidMod.MODID, "textures/entity/custom/cactus_buddy_nether.png"));
                map.put(CactusBuddyVariant.DRY,
                        Identifier.fromNamespaceAndPath(VoidMod.MODID, "textures/entity/custom/cactus_buddy_ender.png"));

            });

    @Override
    public Identifier getTextureLocation(CactusBuddyRenderState livingEntityRenderState) {
        return Identifier.fromNamespaceAndPath(VoidMod.MODID, "textures/entity/custom/cactus_buddy.png");
    }

}

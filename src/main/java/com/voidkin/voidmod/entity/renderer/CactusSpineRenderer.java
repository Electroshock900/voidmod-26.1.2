package com.voidkin.voidmod.entity.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.voidkin.voidmod.VoidMod;
import com.voidkin.voidmod.entity.model.CactusSpineModel;
import com.voidkin.voidmod.entity.projectiles.Cactus_Spine;
import com.voidkin.voidmod.entity.renderer.renderstate.CactusSpineRenderState;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Entity;

public class CactusSpineRenderer extends EntityRenderer<Cactus_Spine, CactusSpineRenderState> {
    private final CactusSpineModel model;

    public CactusSpineRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.model = new CactusSpineModel(context.bakeLayer(ModelLayers.ARROW));
    }

    public void submit(CactusSpineRenderState state, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState camera) {
        poseStack.pushPose();
        poseStack.mulPose(Axis.YP.rotationDegrees(state.yRot - 90.0F));
        poseStack.mulPose(Axis.ZP.rotationDegrees(state.xRot));
        submitNodeCollector.submitModel(this.model, state, poseStack, this.getTextureLocation(state), state.lightCoords, OverlayTexture.NO_OVERLAY, state.outlineColor, (ModelFeatureRenderer.CrumblingOverlay)null);
        poseStack.popPose();
        super.submit(state, poseStack, submitNodeCollector, camera);
    }

    @Override
    public CactusSpineRenderState createRenderState() {
        return new CactusSpineRenderState();
    }

    protected Identifier getTextureLocation(CactusSpineRenderState var1) {
        return Identifier.fromNamespaceAndPath(VoidMod.MODID,"cactus_spine");
    }



    public void extractRenderState(Cactus_Spine entity, CactusSpineRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        state.xRot = entity.getXRot(partialTicks);
        state.yRot = entity.getYRot(partialTicks);
        state.shake = (float)entity.shakeTime - partialTicks;
    }
}


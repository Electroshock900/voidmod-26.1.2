package com.voidkin.voidmod.entity.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.voidkin.voidmod.VoidMod;
import com.voidkin.voidmod.entity.model.AresArrowModel;
import com.voidkin.voidmod.entity.projectiles.AresArrow;
import com.voidkin.voidmod.entity.renderer.renderstate.AresArrowRenderState;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;

public class AresArrowRenderer extends EntityRenderer<AresArrow, AresArrowRenderState> {
    private final AresArrowModel model;

    public AresArrowRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.model = new AresArrowModel(context.bakeLayer(ModelLayers.ARROW));
    }

    public void submit(AresArrowRenderState state, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState camera) {
        poseStack.pushPose();
        poseStack.mulPose(Axis.YP.rotationDegrees(state.yRot - 90.0F));
        poseStack.mulPose(Axis.ZP.rotationDegrees(state.xRot));
        submitNodeCollector.submitModel(this.model, state, poseStack, this.getTextureLocation(state), state.lightCoords, OverlayTexture.NO_OVERLAY, state.outlineColor, (ModelFeatureRenderer.CrumblingOverlay)null);
        poseStack.popPose();
        super.submit(state, poseStack, submitNodeCollector, camera);
    }

    @Override
    public AresArrowRenderState createRenderState() {
        return new AresArrowRenderState();
    }

    protected Identifier getTextureLocation(AresArrowRenderState var1) {
        return Identifier.fromNamespaceAndPath(VoidMod.MODID,"ares_arrow");
    }

    public void extractRenderState(AresArrow entity, AresArrowRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        state.xRot = entity.getXRot(partialTicks);
        state.yRot = entity.getYRot(partialTicks);
        state.shake = (float)entity.shakeTime - partialTicks;
    }
}


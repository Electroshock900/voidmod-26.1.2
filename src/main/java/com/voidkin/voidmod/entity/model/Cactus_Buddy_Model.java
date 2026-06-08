package com.voidkin.voidmod.entity.model;// Made with Blockbench 4.8.3
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import com.voidkin.voidmod.VoidMod;
import com.mojang.blaze3d.vertex.PoseStack;
import com.voidkin.voidmod.entity.renderer.Cactus_Buddy_Renderer;
import com.voidkin.voidmod.entity.renderer.renderstate.CactusBuddyRenderState;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;

public class Cactus_Buddy_Model extends EntityModel<CactusBuddyRenderState> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(Identifier.fromNamespaceAndPath(VoidMod.MODID, "cactus_buddy"), "main");
	private final ModelPart bone;
	private final ModelPart head;

	public Cactus_Buddy_Model(ModelPart root) {
        super(root);
        this.bone = root.getChild("bone");
		this.head = bone.getChild("head");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create().texOffs(0, 0).addBox(-2.0F, -6.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 24.0F, 0.0F, 0.0F, -1.5708F, 0.0F));

		PartDefinition head = bone.addOrReplaceChild("head", CubeListBuilder.create().texOffs(2, 2).addBox(-1.0F, -6.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -2.0F, 0.0F));

		PartDefinition flower = head.addOrReplaceChild("flower", CubeListBuilder.create().texOffs(6, 11).addBox(-1.0F, -0.25F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -6.0F, 0.0F));

		PartDefinition flower_petals = flower.addOrReplaceChild("flower_petals", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition cube_r1 = flower_petals.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(10, 0).addBox(-1.0F, 0.4226F, 0.9063F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.5708F, 0.4363F));

		PartDefinition cube_r2 = flower_petals.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(10, 0).addBox(-1.0F, 0.4226F, 0.9063F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 1.5708F, -0.4363F));

		PartDefinition cube_r3 = flower_petals.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(10, 0).addBox(-1.0F, 0.4226F, 0.9063F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -2.7053F, 0.0F, 3.1416F));

		PartDefinition cube_r4 = flower_petals.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(10, 0).addBox(-1.0F, 0.4226F, 0.9063F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.4363F, 0.0F, 0.0F));

		PartDefinition right_arm = bone.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(0, 13).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -4.0F, 2.0F));

		PartDefinition left_arm = bone.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(12, 8).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -4.0F, -2.0F));

		PartDefinition right_leg = bone.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(6, 8).addBox(-1.0F, 0.0F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -2.0F, 0.5F));

		PartDefinition left_leg = bone.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(0, 8).addBox(-1.0F, 0.0F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -2.0F, -0.5F));

		return LayerDefinition.create(meshdefinition, 32, 32);
	}

	@Override
	public void setupAnim(CactusBuddyRenderState state) {
		//this.root().getAllParts().forEach(ModelPart::resetPose);
		//this.applyHeadRotation(netHeadYaw, headPitch, ageInTicks);
        this.bone.visible=true;
		//this.(ModAnimationDefinitions.CACTUS_BUDDY_WALK, limbSwing, limbSwingAmount, 2f, 2.5f);
		//this.animate(((Cactus_Buddy) entity).idleAnimationState, ModAnimationDefinitions.CACTUS_BUDDY_IDLE, ageInTicks, 1f);
		//this.animate(((Cactus_Buddy) entity).attackAnimationState, ModAnimationDefinitions.CACTUS_BUDDY_ATTACK, ageInTicks, 1f);
	}
	private void applyHeadRotation(float pNetHeadYaw, float pHeadPitch, float pAgeInTicks) {
		pNetHeadYaw = Mth.clamp(pNetHeadYaw, -30.0F, 30.0F);
		pHeadPitch = Mth.clamp(pHeadPitch, -25.0F, 45.0F);

		this.head.yRot = pNetHeadYaw * ((float)Math.PI / 180F);
		this.head.xRot = pHeadPitch * ((float)Math.PI / 180F);
	}

    public class CactusBuddyRenderLayer extends RenderLayer<CactusBuddyRenderState, Cactus_Buddy_Model> {
        private final Cactus_Buddy_Model model;

        // Create the render layer. The renderer parameter is required for passing to super.
        // Other parameters can be added as needed. For example, we need the EntityModelSet for model baking.
        public CactusBuddyRenderLayer(Cactus_Buddy_Renderer renderer, EntityModelSet entityModelSet) {
            super(renderer);
            // Bake and store our layer definition, using the ModelLayerLocation from back when we registered the layer definition.
            // If applicable, you can also store multiple models this way and use them below.
            this.model = new Cactus_Buddy_Model(entityModelSet.bakeLayer(LAYER_LOCATION));
        }


        @Override
        public void submit(PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int i, CactusBuddyRenderState cactusBuddyRenderState, float v, float v1) {

        }
    }

}
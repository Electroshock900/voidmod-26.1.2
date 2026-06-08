package com.voidkin.voidmod.entity.projectiles;

import com.mojang.blaze3d.vertex.PoseStack;
import com.voidkin.voidmod.entity.ModEntities;
import com.voidkin.voidmod.entity.renderer.renderstate.CactusSpineRenderState;
import com.voidkin.voidmod.item.ModItems;
import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.Unit;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.Nullable;

import java.util.List;

public class Cactus_Spine extends AbstractArrow {

    private static final EntityDataAccessor<Boolean> IN_GROUND;
    boolean data = this.getEntityData().get(IN_GROUND);

    private ItemStack pickupItemStack;
    private @Nullable ItemStack firedFromWeapon;

    public Cactus_Spine(EntityType<? extends Cactus_Spine> type, Level level) {
        super(type, level);
      }


    public Cactus_Spine(Level level, LivingEntity owner, ItemStack pickupItemStack, @Nullable ItemStack firedFromWeapon) {
        super(ModEntities.CACTUS_SPINE.get(), owner, level, pickupItemStack, firedFromWeapon);
        this.setOwner(owner);
    }
    public Cactus_Spine(EntityType<? extends Cactus_Spine> type, LivingEntity mob, Level level, ItemStack pickupItemStack, @Nullable ItemStack firedFromWeapon) {
        super(ModEntities.CACTUS_SPINE.get(), mob, level, pickupItemStack, firedFromWeapon);
        this.setOwner(mob);
    }

    public Cactus_Spine(EntityType<? extends  Cactus_Spine> type, double x, double y, double z, Level level, ItemStack pickupItemStack, @Nullable ItemStack firedFromWeapon) {
        super(ModEntities.CACTUS_SPINE.get(), x, y, z, level, pickupItemStack, firedFromWeapon);
        this.applyComponentsFromItemStack(pickupItemStack);
        Unit intangible = (Unit)pickupItemStack.remove(DataComponents.INTANGIBLE_PROJECTILE);
        if (intangible != null) {
            this.pickup = AbstractArrow.Pickup.CREATIVE_ONLY;
        }

        this.setPos(x, y, z);
        if (firedFromWeapon != null && level instanceof ServerLevel serverLevel) {
            if (firedFromWeapon.isEmpty()) {
                throw new IllegalArgumentException("Invalid weapon firing an arrow");
            }

            this.firedFromWeapon = firedFromWeapon.copy();
        }
    }
    public Cactus_Spine(Level level, LivingEntity shooter) {
        this(ModEntities.CACTUS_SPINE.get(), level);
        this.setOwner(shooter);
    }



    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        //super.defineSynchedData(builder);
        entityData.set(IN_GROUND, false);
    }

    @Override
    protected void addAdditionalSaveData(ValueOutput output) {
        output.putBoolean("grounded", this.data);
    }

    @Override
    protected void readAdditionalSaveData(ValueInput input) {
        this.data = input.getBooleanOr("grounded", false);
    }

    @Override
    public boolean shouldRenderAtSqrDistance(double distance) {
        return super.shouldRenderAtSqrDistance(distance);
    }

    @Override
    public void shoot(double xd, double yd, double zd, float pow, float uncertainty) {
        super.shoot(xd, yd, zd, pow, uncertainty);
    }

    @Override
    public void lerpMotion(Vec3 movement) {
        super.lerpMotion(movement);
        if (this.isInGround() && movement.lengthSqr() > (double)0.0F) {
            this.setInGround(false);
        }
    }

    protected ItemStack getDefaultPickupItem() {
        return ModItems.CACTUS_SPINE.toStack();
    }
    static{
        IN_GROUND = SynchedEntityData.defineId(AbstractArrow.class, EntityDataSerializers.BOOLEAN);
    }
}

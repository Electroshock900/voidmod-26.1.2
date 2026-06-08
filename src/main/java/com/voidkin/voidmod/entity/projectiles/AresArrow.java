package com.voidkin.voidmod.entity.projectiles;

import com.voidkin.voidmod.entity.ModEntities;
import com.voidkin.voidmod.item.ModItems;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.neoforged.neoforge.common.Tags;
import org.jspecify.annotations.Nullable;

public class AresArrow extends AbstractArrow {
    private static final EntityDataAccessor<Boolean> IN_GROUND = SynchedEntityData.defineId(AresArrow.class,EntityDataSerializers.BOOLEAN);
    boolean data = this.getEntityData().get(IN_GROUND);

    public AresArrow(EntityType<AresArrow> type, Level level) {
        super(type, level);
    }

    public AresArrow(Level level, double x, double y, double z, ItemStack pickupItemStack, @Nullable ItemStack firedFromWeapon) {
        super(ModEntities.ARES_ARROW.get(), x, y, z, level, pickupItemStack, firedFromWeapon);
        //this.updateColor();
    }

    public AresArrow(Level level, LivingEntity owner, ItemStack pickupItemStack, @Nullable ItemStack firedFromWeapon) {
        super(ModEntities.ARES_ARROW.get(), owner, level, pickupItemStack, firedFromWeapon);
        //this.updateColor();
    }
    public AresArrow(Level level, LivingEntity shooter) {
        this(ModEntities.ARES_ARROW.get(), level);
        this.setOwner(shooter);
    }

    @Override
    public void tick() {
        // Always call super unless you have a good reason not to.
        super.tick();
        // Run this code once every 5 ticks.
        if (this.tickCount % 5 == 0) {
            this.level().addParticle(ParticleTypes.LAVA,this.getX(), this.getY(),this.getZ(),0,0,0.3D);
        }
    }

    @Override
    public void defineSynchedData(SynchedEntityData.Builder entityData) {
        entityData.define(IN_GROUND, false);
    }

    @Override
    protected void addAdditionalSaveData(ValueOutput output) {
        output.putBoolean("grounded", this.data);
    }

    @Override
    protected void readAdditionalSaveData(ValueInput input) {
        this.data = input.getBooleanOr("grounded",false);
    }

    @Override
    protected ItemStack getDefaultPickupItem() {
        return ModItems.ARES_ARROW.toStack();
    }

}

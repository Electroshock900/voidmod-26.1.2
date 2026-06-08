package com.voidkin.voidmod.item.custom.projectiles;

import com.voidkin.voidmod.entity.ModEntities;

import com.voidkin.voidmod.entity.projectiles.AresArrow;
import com.voidkin.voidmod.entity.projectiles.Cactus_Spine;
import net.minecraft.core.Direction;
import net.minecraft.core.Position;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.entity.projectile.arrow.Arrow;
import net.minecraft.world.item.*;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import org.jspecify.annotations.Nullable;

public class Cactus_Spine_Item extends Item implements ProjectileItem {
    public Cactus_Spine_Item(Properties properties) {
        super(properties);
    }
    // Use vanilla animation to 'pull back' the pistol while charging it
    @Override
    public ItemUseAnimation getUseAnimation(ItemStack stack) {
        return ItemUseAnimation.SPEAR;
    }

    @Override
    public int getUseDuration(ItemStack stack, LivingEntity entity) {
        return 72000;
    }

    public AbstractArrow createArrow(Level level, ItemStack itemStack, LivingEntity owner, @Nullable ItemStack firedFromWeapon) {
        return new Cactus_Spine(level, owner, itemStack.copyWithCount(1), firedFromWeapon);
    }

    @Override
    public Projectile asProjectile(Level level, Position pos, ItemStack stack, Direction direction) {
        Cactus_Spine jeweledarrow = new Cactus_Spine(ModEntities.CACTUS_SPINE.get(), pos.x(), pos.y(), pos.z(), level, stack.copyWithCount(1), null);
        jeweledarrow.pickup = Cactus_Spine.Pickup.ALLOWED;
        return jeweledarrow;
    }
}

package com.voidkin.voidmod.item.custom;

import com.voidkin.voidmod.entity.ModEntities;
import com.voidkin.voidmod.entity.projectiles.Cactus_Spine;
import com.voidkin.voidmod.item.ModToolMaterials;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.item.Item;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.level.Level;

public class CactusSwordItem extends Item {
    public CactusSwordItem(Item.Properties properties) {
        super(properties.sword(ModToolMaterials.CACTUS,2f,3f).stacksTo(1));
    }

    @Override
    public InteractionResult use(Level world, Player player, InteractionHand hand) {
        player.startUsingItem(hand);

        return InteractionResult.CONSUME;
    }

    // Fire an arrow and play the animation when releasing the mouse button
    @Override
    public boolean releaseUsing(ItemStack stack, Level level, LivingEntity shooter, int ticksRemaining) {
        if (shooter instanceof Player player) {
            if (stack.getDamageValue() >= stack.getMaxDamage() - 1)
                return false;

            // Add a cooldown so you can't fire rapidly
            player.getCooldowns().addCooldown(new ItemStack(this), 5);

            if (!level.isClientSide()) {
                AbstractArrow arrow = new Cactus_Spine(ModEntities.CACTUS_SPINE.get(), level);
                arrow.tickCount = 35;

                arrow.shootFromRotation(player, player.getXRot(), player.getYRot(), 0, 1, 1);
                //arrow.setBaseDamage(3.5);
                arrow.isNoGravity();

                //stack.hurtAndBreak(1, shooter, p -> p.broadcastBreakEvent(shooter.getUsedItemHand()));
                level.addFreshEntity(arrow);

                // Trigger our animation
                // We could trigger this outside of the client-side check if only wanted the animation to play for the shooter
                // But we'll fire it on the server so all nearby players can see it
                //triggerAnim(player.json, GeoItem.getOrAssignId(stack, (ServerLevel)level), "shoot_controller", "shoot");
            }
        }
        return false;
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

}

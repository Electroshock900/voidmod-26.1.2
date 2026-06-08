package com.voidkin.voidmod.item.custom;

import com.voidkin.voidmod.entity.ModEntities;
import com.voidkin.voidmod.entity.projectiles.AresArrow;
import com.voidkin.voidmod.item.ModItems;
import com.voidkin.voidmod.item.custom.projectiles.AresArrowItem;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.tags.ItemTags;

import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.neoforged.neoforge.event.EventHooks;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.function.Predicate;

public class AresBowItem extends BowItem {
    public static final Predicate<ItemStack> ARROW_ONLY = (arrow) -> arrow.is(ModItems.ARES_ARROW.asItem());
    public static final int MAX_DRAW_DURATION = 20;
    public static final int DEFAULT_RANGE = 50;

    public AresBowItem(Properties properties) {
        //super(ModMaterials.CACTUS,0,0.0F,properties);
        super(properties);
    }

    @Override
    public Predicate<ItemStack> getAllSupportedProjectiles() {
        return ARROW_ONLY;
    }

    @Override
    public InteractionResult use(Level pLevel, Player pPlayer, InteractionHand pHand) {
        pPlayer.startUsingItem(pHand);
        ItemStack itemstack = pPlayer.getItemInHand(pHand);
        boolean flag = !pPlayer.getProjectile(itemstack).isEmpty();

        InteractionResult ret = EventHooks.onArrowNock(itemstack, pLevel, pPlayer, pHand, flag);
        if (ret != null) return ret;

        if (!pPlayer.getAbilities().instabuild && !flag) {
            return InteractionResult.FAIL;
        } else {
            pPlayer.startUsingItem(pHand);
            return InteractionResult.CONSUME;
        }

     //   return InteractionResult.consume(player.getItemInHand(hand));
    }
    @Override
    public boolean releaseUsing(ItemStack stack, Level level, LivingEntity entityLiving, int timeLeft) {
        if (entityLiving instanceof Player player) {
            ItemStack itemstack = player.getProjectile(stack);
            if (!itemstack.isEmpty()) {
                int i = this.getUseDuration(stack, entityLiving) - timeLeft;
                i = EventHooks.onArrowLoose(stack, level, player, i, !itemstack.isEmpty());
                if (i < 0) return false;
                float f = getPowerForTime(i);
                if (!((double)f < 0.1)) {
                    List<ItemStack> list = draw(stack, itemstack, player);
                    if (level instanceof ServerLevel serverlevel /**&& !list.isEmpty()**/) {

                            AbstractArrow arrow = new AresArrow(ModEntities.ARES_ARROW.get(),level);
                            arrow.setBaseDamage(13.0); // Stronger than normal
                            arrow.setRemainingFireTicks(13); // Fire effect
                            this.shoot(serverlevel, player, player.getUsedItemHand(), stack, list, f * 3.0F, 3.0F, f == 1.0F, null);
                            //level.addFreshEntity(arrow);
                    }

                    level.playSound(
                            null,
                            player.getX(),
                            player.getY(),
                            player.getZ(),
                            SoundEvents.ARROW_SHOOT,
                            SoundSource.PLAYERS,
                            1.0F,
                            1.0F / (level.getRandom().nextFloat() * 0.4F + 1.2F) + f * 0.5F
                    );
                    /*level.playSound(
                            null,
                            player.getX(),
                            player.getY(),
                            player.getZ(),
                            SoundEvents.FIRECHARGE_USE,
                            SoundSource.PLAYERS,
                            1.0F,
                            1.0F / (level.getRandom().nextFloat() * 0.4F + 1.2F) + f * 0.5F
                    );*/
                    player.awardStat(Stats.ITEM_USED.get(this));
                    return true;
                }
            }
        }
        return true;
        //super.releaseUsing(stack, level, entityLiving, timeLeft);
    }

    @Override
    protected void shootProjectile(
            LivingEntity shooter, Projectile projectile, int index, float velocity, float inaccuracy, float angle, @javax.annotation.Nullable LivingEntity target
    ) {
        projectile.shootFromRotation(shooter, shooter.getXRot(), shooter.getYRot() + angle, 0.0F, velocity, inaccuracy);
    }
    @Override
    protected Projectile createProjectile(Level level, LivingEntity shooter, ItemStack weapon, ItemStack ammo, boolean isCrit) {
        Item var8 = ammo.getItem();
        AresArrowItem var10000;
        if (var8 instanceof AresArrowItem arrowitem1) {
            var10000 = arrowitem1;
        } else {
            var10000 = (AresArrowItem) ModItems.ARES_ARROW.asItem();
        }

        AresArrowItem arrowitem = var10000;
        AbstractArrow abstractarrow = arrowitem.createArrow(level, ammo, shooter, weapon);
        if (isCrit) {
            abstractarrow.setCritArrow(true);
        }

        return ModEntities.ARES_ARROW.get().create(level, EntitySpawnReason.MOB_SUMMONED);
    }

    /**
     * Gets the velocity of the arrow entity from the bow's charge
     */
    public static float getPowerForTime(int charge) {
        float f = (float)charge / 20.0F;
        f = (f * f + f * 2.0F) / 3.0F;
        if (f > 1.0F) {
            f = 1.0F;
        }

        return f;
    }

    // Use vanilla animation to 'pull back' the pistol while charging it
    @Override
    public ItemUseAnimation getUseAnimation(ItemStack stack) {
        return ItemUseAnimation.BOW;
    }


    @Override
       public int getUseDuration (ItemStack p_41454_, LivingEntity pEntity){
           return 72000;//super.getUseDuration(p_41454_);
       }

       public AbstractArrow customArrow (AbstractArrow arrow){
           return ModEntities.ARES_ARROW.get().create(arrow.level(), EntitySpawnReason.MOB_SUMMONED);
       }

       public int getDefaultProjectileRange () {
           return DEFAULT_RANGE;
       }

   }
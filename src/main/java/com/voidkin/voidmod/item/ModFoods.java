package com.voidkin.voidmod.item;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;

public class ModFoods {
    public static final FoodProperties WINGS = new FoodProperties.Builder().nutrition(12).saturationModifier(2.0f).build();

    public static final Consumable WING_CONSUMABLE = Consumables.defaultFood().consumeSeconds(4.0f).onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.ABSORPTION,400,400), 0.3f)).build();
}

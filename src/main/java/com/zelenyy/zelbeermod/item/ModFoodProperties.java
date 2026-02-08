package com.zelenyy.zelbeermod.item;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;

public class ModFoodProperties {

    public static final FoodProperties PINT_LARGER = new FoodProperties.Builder()
            .nutrition(1)
            .saturationModifier(0.5f)
            .alwaysEdible()
            .effect(() -> new MobEffectInstance(MobEffects.CONFUSION, 100), 1f).build();

}

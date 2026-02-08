package com.zelenyy.zelbeermod.item;

import com.zelenyy.zelbeermod.ZelBeerMod;
import com.zelenyy.zelbeermod.item.custom.BeerItem;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import javax.xml.crypto.Data;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(ZelBeerMod.MODID);

    public static final DeferredItem<Item> PINT_GLASS = ITEMS.registerItem(
            "pint_glass",
            Item::new, // The factory that the properties will be passed into.
            new Item.Properties() // The properties to use.
    );

    public static final DeferredItem<Item> PINT_LARGER = ITEMS.registerItem(
            "pint_larger",
            BeerItem::new, // The factory that the properties will be passed into.
            new Item.Properties().food(ModFoodProperties.PINT_LARGER)
    );



    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }

}

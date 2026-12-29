
package io.github.dailytofu.chessweapon;

import java.util.function.Function;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.world.item.Item;

// inspired by fabric creating your first item
public class ModItems {
    public static final Item KNIGHT_WEAPON = register(
            ModItemIds.KNIGHT_WEAPON,
            KnightAction::new,
            new Item.Properties()

    
    );



    public static Item register(ResourceKey<Item> itemKey, Function<Item.Properties, Item> itemFactory, Item.Properties settings) {
        Item item = itemFactory.apply(settings.setId(itemKey));
        Registry.register(BuiltInRegistries.ITEM, itemKey, item); 
        return item;
    }

    public static void intialize(){      
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.COMBAT)
            .register(creativeTab -> creativeTab.accept(KNIGHT_WEAPON));      
    }
} 



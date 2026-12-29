package io.github.dailytofu.chessweapon;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

// inspired by fabric creating your first item
public class ModItemIds {
    public static final ResourceKey<Item> KNIGHT_WEAPON = create("knight_weapon");


    public static ResourceKey<Item> create(String name) {
        return ResourceKey.create(Registries.ITEM, ChessWeapon.id(name));
    }
}

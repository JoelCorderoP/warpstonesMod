package com.pluma.warpstones.registry;

import com.pluma.warpstones.WarpstonesMod;
import com.pluma.warpstones.item.BoundEscapeCrystalItem;
import com.pluma.warpstones.item.EscapeCrystalItem;
import com.pluma.warpstones.item.HomeCrystalItem;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, WarpstonesMod.MODID);

    public static final RegistryObject<Item> HOME_BEACON = ITEMS.register("home_beacon", () ->
        new BlockItem(ModBlocks.HOME_BEACON.get(), new Item.Properties().setId(ITEMS.key("home_beacon")))
    );

    public static final RegistryObject<Item> ESCAPE_BEACON = ITEMS.register("escape_beacon", () ->
        new BlockItem(ModBlocks.ESCAPE_BEACON.get(), new Item.Properties().setId(ITEMS.key("escape_beacon")))
    );

    public static final RegistryObject<Item> HOME_CRYSTAL = ITEMS.register("home_crystal", () ->
        new HomeCrystalItem(new Item.Properties().setId(ITEMS.key("home_crystal")).stacksTo(1).rarity(Rarity.RARE))
    );

    public static final RegistryObject<Item> ESCAPE_CRYSTAL = ITEMS.register("escape_crystal", () ->
        new EscapeCrystalItem(new Item.Properties().setId(ITEMS.key("escape_crystal")).rarity(Rarity.UNCOMMON))
    );

    public static final RegistryObject<Item> BOUND_ESCAPE_CRYSTAL = ITEMS.register("bound_escape_crystal", () ->
        new BoundEscapeCrystalItem(new Item.Properties().setId(ITEMS.key("bound_escape_crystal")).stacksTo(1).rarity(Rarity.EPIC))
    );

    private ModItems() {}
}

package com.pluma.warpstones;

import com.mojang.logging.LogUtils;
import com.pluma.warpstones.network.ModNetworking;
import com.pluma.warpstones.registry.ModBlocks;
import com.pluma.warpstones.registry.ModCreativeTabs;
import com.pluma.warpstones.registry.ModItems;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

@Mod(WarpstonesMod.MODID)
public final class WarpstonesMod {
    public static final String MODID = "warpstones";
    public static final Logger LOGGER = LogUtils.getLogger();

    public WarpstonesMod(FMLJavaModLoadingContext context) {
        var modBusGroup = context.getModBusGroup();
        ModBlocks.BLOCKS.register(modBusGroup);
        ModItems.ITEMS.register(modBusGroup);
        ModCreativeTabs.CREATIVE_MODE_TABS.register(modBusGroup);
        ModNetworking.register();
    }
}

package com.pluma.warpstones.client;

import com.pluma.warpstones.WarpstonesMod;
import com.pluma.warpstones.registry.ModBlocks;
import net.minecraft.client.color.block.BlockTintSources;
import net.minecraft.world.level.material.MapColor;
import net.minecraftforge.client.event.RegisterColorHandlersEvent;
import net.minecraftforge.eventbus.api.listener.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

import java.util.List;

@Mod.EventBusSubscriber(modid = WarpstonesMod.MODID, value = net.minecraftforge.api.distmarker.Dist.CLIENT)
public final class WarpstonesClient {
    /** Diamond block map color — matches Home Crystal tint. */
    public static final int HOME_BEACON_TINT = MapColor.DIAMOND.col;
    /** Red map color — matches Escape Crystal tint. */
    public static final int ESCAPE_BEACON_TINT = MapColor.COLOR_RED.col;

    static {
        RegisterColorHandlersEvent.Block.BUS.addListener(event -> {
            event.register(List.of(BlockTintSources.constant(HOME_BEACON_TINT)), ModBlocks.HOME_BEACON.get());
            event.register(List.of(BlockTintSources.constant(ESCAPE_BEACON_TINT)), ModBlocks.ESCAPE_BEACON.get());
        });
    }

    private WarpstonesClient() {}

    /** Loads this class on the client; block tints are registered on {@link RegisterColorHandlersEvent.Block#BUS} above. */
    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
    }
}

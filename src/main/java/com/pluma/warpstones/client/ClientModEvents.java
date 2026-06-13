package com.pluma.warpstones.client;

import com.pluma.warpstones.WarpstonesMod;
import com.pluma.warpstones.registry.ModBlocks;
import com.pluma.warpstones.registry.ModItems;
import net.minecraft.client.Minecraft;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.listener.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = WarpstonesMod.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE, value = Dist.CLIENT)
public final class ClientModEvents {
    private ClientModEvents() {}

    @SubscribeEvent
    public static void onEscapeCrystalUseOnBeacon(PlayerInteractEvent.RightClickBlock event) {
        if (event.getLevel().isClientSide()) {
            ItemStack stack = event.getItemStack();
            if (!stack.is(ModItems.ESCAPE_CRYSTAL.get())) {
                return;
            }

            BlockState state = event.getLevel().getBlockState(event.getPos());
            if (!state.is(ModBlocks.ESCAPE_BEACON.get())) {
                return;
            }

            Minecraft.getInstance().setScreen(new NameInputScreen(event.getPos(), event.getHand()));
        }
    }
}

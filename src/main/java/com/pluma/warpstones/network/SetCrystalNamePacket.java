package com.pluma.warpstones.network;

import com.pluma.warpstones.util.TeleportHelper;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.level.Level;
import net.minecraftforge.event.network.CustomPayloadEvent;

public class SetCrystalNamePacket {
    private final String name;
    private final BlockPos pos;
    private final InteractionHand hand;

    public SetCrystalNamePacket(String name, BlockPos pos, InteractionHand hand) {
        this.name = name;
        this.pos = pos;
        this.hand = hand;
    }

    public static void encode(SetCrystalNamePacket msg, FriendlyByteBuf buf) {
        buf.writeUtf(msg.name);
        buf.writeBlockPos(msg.pos);
        buf.writeEnum(msg.hand);
    }

    public static SetCrystalNamePacket decode(FriendlyByteBuf buf) {
        return new SetCrystalNamePacket(
                buf.readUtf(),
                buf.readBlockPos(),
                buf.readEnum(InteractionHand.class)
        );
    }

    public static void handle(SetCrystalNamePacket msg, CustomPayloadEvent.Context ctx) {
        ServerPlayer player = ctx.getSender();
        if (player == null) {
            return;
        }

        ResourceKey<Level> dimension = player.level().dimension();
        TeleportHelper.convertUnboundToBoundEscape(
                player,
                msg.hand,
                msg.pos,
                dimension,
                msg.name
        );
    }
}

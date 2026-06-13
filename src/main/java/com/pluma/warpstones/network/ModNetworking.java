package com.pluma.warpstones.network;

import net.minecraft.network.protocol.PacketFlow;
import net.minecraft.resources.Identifier;
import net.minecraftforge.network.Channel;
import net.minecraftforge.network.ChannelBuilder;
import net.minecraftforge.network.SimpleChannel;

public final class ModNetworking {
    private static final int PROTOCOL = 1;

    public static final SimpleChannel CHANNEL = ChannelBuilder.named(
                    Identifier.fromNamespaceAndPath("warpstones", "main"))
            .networkProtocolVersion(PROTOCOL)
            .acceptedVersions(Channel.VersionTest.exact(PROTOCOL))
            .simpleChannel();

    private ModNetworking() {}

    public static void register() {
        CHANNEL.messageBuilder(SetCrystalNamePacket.class, 0)
                .encoder(SetCrystalNamePacket::encode)
                .decoder(SetCrystalNamePacket::decode)
                .direction(PacketFlow.SERVERBOUND)
                .consumerMainThread(SetCrystalNamePacket::handle)
                .add();
        CHANNEL.build();
    }
}

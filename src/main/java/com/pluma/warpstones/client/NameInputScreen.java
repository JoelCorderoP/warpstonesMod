package com.pluma.warpstones.client;

import com.pluma.warpstones.network.ModNetworking;
import com.pluma.warpstones.network.SetCrystalNamePacket;
import net.minecraftforge.network.PacketDistributor;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;

public class NameInputScreen extends Screen {

    private EditBox input;
    private final BlockPos pos;
    private final InteractionHand hand;

    public NameInputScreen(BlockPos pos, InteractionHand hand) {
        super(Component.literal("Name Crystal"));
        this.pos = pos;
        this.hand = hand;
    }

    @Override
    protected void init() {
        int centerX = this.width / 2;
        int centerY = this.height / 2;

        input = new EditBox(
                this.font,
                centerX - 100,
                centerY - 10,
                200,
                20,
                Component.literal("Enter name")
        );

        input.setMaxLength(32);

        this.addRenderableWidget(input);
        this.setInitialFocus(input);

        this.addRenderableWidget(Button.builder(
                Component.literal("Confirm"),
                button -> {
                    ModNetworking.CHANNEL.send(
                            new SetCrystalNamePacket(
                                    input.getValue(),
                                    pos,
                                    hand
                            ),
                            PacketDistributor.SERVER.noArg()
                    );
                    this.onClose();
                }
        ).bounds(centerX - 40, centerY + 20, 80, 20).build());
    }

    @Override
    public void onClose() {
        Minecraft.getInstance().setScreen(null);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
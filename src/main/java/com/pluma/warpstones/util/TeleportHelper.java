package com.pluma.warpstones.util;

import com.pluma.warpstones.WarpstonesMod;
import com.pluma.warpstones.registry.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

import java.util.Collections;
import java.util.Optional;
import java.util.Set;

public final class TeleportHelper {

    private static final Set<net.minecraft.world.entity.Relative> ABSOLUTE_TELEPORT = Collections.emptySet();

    private TeleportHelper() {}

    // ✅ TELEPORT LOGIC
    public static boolean tryTeleport(Player player, TeleportBinding.Binding binding, Block expectedBeacon) {
        if (!(player instanceof ServerPlayer serverPlayer)) {
            return false;
        }

        ServerLevel targetLevel = serverPlayer.level().getServer().getLevel(binding.dimension());

        if (targetLevel == null) {
            player.sendOverlayMessage(Component.translatable("message.warpstones.invalid_dimension"));
            return false;
        }

        BlockPos beaconPos = binding.pos();
        BlockState state = targetLevel.getBlockState(beaconPos);

        if (!state.is(expectedBeacon)) {
            player.sendOverlayMessage(Component.translatable("message.warpstones.beacon_missing"));
            return false;
        }

        Vec3 destination = findStandPosition(targetLevel, beaconPos);

        serverPlayer.teleportTo(
                targetLevel,
                destination.x,
                destination.y,
                destination.z,
                ABSOLUTE_TELEPORT,
                serverPlayer.getYRot(),
                serverPlayer.getXRot(),
                true
        );

        serverPlayer.resetFallDistance();
        serverPlayer.fallDistance = 0.0F;

        targetLevel.playSound(
                null,
                beaconPos,
                SoundEvents.PORTAL_TRIGGER,
                SoundSource.PLAYERS,
                0.75F,
                1.0F
        );

        return true;
    }

    // ✅ READ BINDING
    public static Optional<TeleportBinding.Binding> readBinding(
            Player player,
            ItemStack stack,
            boolean requireBound
    ) {
        Optional<TeleportBinding.Binding> binding = TeleportBinding.getBinding(stack);

        if (binding.isEmpty()) {
            if (requireBound) {
                player.sendOverlayMessage(Component.translatable("message.warpstones.not_bound"));
            }
            return Optional.empty();
        }

        return binding;
    }

    // ✅ BIND HOME CRYSTAL
    public static void bindCrystal(
            Player player,
            ItemStack stack,
            BlockPos pos,
            ResourceKey<Level> dimension,
            Component successMessage
    ) {
        TeleportBinding.setBinding(stack, pos, dimension);

        player.sendOverlayMessage(successMessage);

        player.level().playSound(
                null,
                pos,
                SoundEvents.RESPAWN_ANCHOR_CHARGE,
                SoundSource.PLAYERS,
                0.8F,
                1.2F
        );

        WarpstonesMod.LOGGER.debug(
                "Player {} bound crystal at {} in {}",
                player.getName().getString(),
                pos,
                dimension.identifier()
        );
    }

    // ✅ ✅ UPDATED: ESCAPE CRYSTAL CONVERSION WITH NAME
    public static void convertUnboundToBoundEscape(
            Player player,
            InteractionHand hand,
            BlockPos pos,
            ResourceKey<Level> dimension,
            String name   // ✅ NEW PARAMETER
    ) {
        ItemStack handStack = player.getItemInHand(hand);

        if (!handStack.is(ModItems.ESCAPE_CRYSTAL.get())) {
            return;
        }

        // ✅ Create bound crystal
        ItemStack bound = new ItemStack(ModItems.BOUND_ESCAPE_CRYSTAL.get());

        // ✅ Save binding WITH name
        TeleportBinding.setBinding(bound, pos, dimension, name);

        // ✅ Apply display name
        if (name != null && !name.isEmpty()) {
            bound.set(DataComponents.CUSTOM_NAME, Component.literal(name));
        }

        // ✅ Consume original item
        if (!player.getAbilities().instabuild) {
            handStack.shrink(1);
        }

        // ✅ Give to player
        if (!player.getInventory().add(bound)) {
            player.drop(bound, false);
        }

        player.sendOverlayMessage(Component.translatable(
                "message.warpstones.escape_bound",
                pos.getX(),
                pos.getY(),
                pos.getZ()
        ));

        player.level().playSound(
                null,
                pos,
                SoundEvents.RESPAWN_ANCHOR_CHARGE,
                SoundSource.PLAYERS,
                0.8F,
                1.2F
        );

        WarpstonesMod.LOGGER.debug(
                "Player {} bound escape crystal '{}' at {} in {}",
                player.getName().getString(),
                name,
                pos,
                dimension.identifier()
        );
    }

    // ✅ SAFE TELEPORT POSITION
    private static Vec3 findStandPosition(ServerLevel level, BlockPos beaconPos) {
        BlockPos standPos = beaconPos.above();

        if (isSafeStand(level, standPos)) {
            return Vec3.atBottomCenterOf(standPos);
        }

        for (int dy = 0; dy <= 4; dy++) {
            BlockPos candidate = standPos.above(dy);

            if (isSafeStand(level, candidate)) {
                return Vec3.atBottomCenterOf(candidate);
            }
        }

        return Vec3.atBottomCenterOf(standPos);
    }

    // ✅ SAFETY CHECK
    private static boolean isSafeStand(ServerLevel level, BlockPos feetPos) {
        return level.getBlockState(feetPos.below()).isSolidRender() &&
                level.getBlockState(feetPos).isAir() &&
                level.getBlockState(feetPos.above()).isAir();
    }
}
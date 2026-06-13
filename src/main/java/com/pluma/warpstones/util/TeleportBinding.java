package com.pluma.warpstones.util;

import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.Level;

import java.util.Optional;

public final class TeleportBinding {
    private static final String TAG = "WarpstonesBound";
    private static final String X = "x";
    private static final String Y = "y";
    private static final String Z = "z";
    private static final String DIMENSION = "dimension";

    private TeleportBinding() {}

    private static final String NAME = "name";

    public record Binding(BlockPos pos, ResourceKey<Level> dimension,String name) {}

    public static boolean hasBinding(ItemStack stack) {
        return getBinding(stack).isPresent();
    }

    public static Optional<Binding> getBinding(ItemStack stack) {
        CustomData customData = stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY);
        CompoundTag tag = customData.copyTag();


        if (!tag.contains(TAG)) {
            return Optional.empty();
        }

        CompoundTag bound = tag.getCompound(TAG).orElseThrow();
        if (!bound.contains(X) || !bound.contains(Y) || !bound.contains(Z) || !bound.contains(DIMENSION)) {
            return Optional.empty();
        }

        BlockPos pos = new BlockPos(bound.getInt(X).orElseThrow(), bound.getInt(Y).orElseThrow(), bound.getInt(Z).orElseThrow());
        ResourceKey<Level> dimension = ResourceKey.create(
            net.minecraft.core.registries.Registries.DIMENSION,
            Identifier.parse(bound.getString(DIMENSION).orElseThrow())
        );

        String name = bound.getString(NAME).orElse("");

        return Optional.of(new Binding(pos, dimension, name));
    }

    public static void setBinding(ItemStack stack, BlockPos pos, ResourceKey<Level> dimension) {
        setBinding(stack, pos, dimension, "");
    }

    public static void setBinding(ItemStack stack, BlockPos pos, ResourceKey<Level> dimension, String name) {
        CompoundTag bound = new CompoundTag();
        bound.putInt(X, pos.getX());
        bound.putInt(Y, pos.getY());
        bound.putInt(Z, pos.getZ());
        bound.putString(DIMENSION, dimension.identifier().toString());
        bound.putString(NAME, name);

        CompoundTag root = new CompoundTag();
        root.put(TAG, bound);
        stack.set(DataComponents.CUSTOM_DATA, CustomData.of(root));
    }

    public static void clearBinding(ItemStack stack) {
        CustomData customData = stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY);
        CompoundTag tag = customData.copyTag();
        tag.remove(TAG);
        if (tag.isEmpty()) {
            stack.remove(DataComponents.CUSTOM_DATA);
        } else {
            stack.set(DataComponents.CUSTOM_DATA, CustomData.of(tag));
        }
    }
}

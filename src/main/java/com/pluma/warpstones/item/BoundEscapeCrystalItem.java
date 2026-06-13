package com.pluma.warpstones.item;

import com.pluma.warpstones.registry.ModBlocks;
import com.pluma.warpstones.util.TeleportBinding;
import com.pluma.warpstones.util.TeleportHelper;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

import java.util.function.Consumer;

public class BoundEscapeCrystalItem extends Item {
    public BoundEscapeCrystalItem(Properties properties) {
        super(properties);
    }



    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        BlockPos pos = context.getClickedPos();
        BlockState state = level.getBlockState(pos);
        if (!state.is(ModBlocks.ESCAPE_BEACON.get())) {
            return InteractionResult.PASS;
        }

        if (!level.isClientSide()) {
            Player player = context.getPlayer();
            if (player != null) {
                TeleportHelper.bindCrystal(
                    player,
                    context.getItemInHand(),
                    pos,
                    level.dimension(),
                    Component.translatable("message.warpstones.escape_bound", pos.getX(), pos.getY(), pos.getZ())
                );
            }
        }
        return InteractionResult.SUCCESS;
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (level.isClientSide()) {
            return InteractionResult.CONSUME;
        }

        var binding = TeleportHelper.readBinding(player, stack, true);
        if (binding.isEmpty()) {
            return InteractionResult.FAIL;
        }

        if (TeleportHelper.tryTeleport(player, binding.get(), ModBlocks.ESCAPE_BEACON.get())) {
            player.sendOverlayMessage(Component.translatable("message.warpstones.escape_teleport"));
            if (!player.getAbilities().instabuild) {
                stack.shrink(1);
            }
            return InteractionResult.CONSUME;
        }

        return InteractionResult.FAIL;
    }

    @Override
    public boolean isFoil(ItemStack stack) {
        return TeleportBinding.hasBinding(stack);
    }

    private static String formatDimensionName(String path) {
        return switch (path) {
            case "overworld" -> "Overworld";
            case "the_nether" -> "Nether";
            case "the_end" -> "The End";
            default -> path.replace("_", " ");
        };
    }


    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, TooltipDisplay display, Consumer<Component> builder, TooltipFlag tooltipFlag) {
        super.appendHoverText(stack, context, display, builder, tooltipFlag);

        var binding = TeleportBinding.getBinding(stack);
        if (binding.isPresent()){
            var b = binding.get();
            BlockPos pos = b.pos();

            String dimName = b.dimension().identifier().getPath();

            if (!b.name().isEmpty()) {
                builder.accept(Component.translatable("tooltip.warpstones.crystal_name", b.name()));
            }

            builder.accept(Component.literal(
                    "Bound to: X=" + pos.getX() + " Y=" + pos.getY() + " Z=" + pos.getZ()
            ));

            builder.accept(Component.literal(
                    "Dimension: " + formatDimensionName(dimName)
            ));

        } else {
            builder.accept(Component.literal("Not Bound"));
        }
    }


}

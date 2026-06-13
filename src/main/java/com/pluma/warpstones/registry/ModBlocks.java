package com.pluma.warpstones.registry;

import com.pluma.warpstones.WarpstonesMod;
import com.pluma.warpstones.block.EscapeBeaconBlock;
import com.pluma.warpstones.block.HomeBeaconBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, WarpstonesMod.MODID);

    public static final RegistryObject<Block> HOME_BEACON = BLOCKS.register("home_beacon", () ->
        new HomeBeaconBlock(BlockBehaviour.Properties.of()
            .setId(BLOCKS.key("home_beacon"))
            .mapColor(MapColor.DIAMOND)
            .strength(3.0F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.AMETHYST)
            .lightLevel(state -> 8)
        )
    );

    public static final RegistryObject<Block> ESCAPE_BEACON = BLOCKS.register("escape_beacon", () ->
        new EscapeBeaconBlock(BlockBehaviour.Properties.of()
            .setId(BLOCKS.key("escape_beacon"))
            .mapColor(MapColor.FIRE)
            .strength(3.0F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.METAL)
            .lightLevel(state -> 6)
        )
    );

    private ModBlocks() {}
}

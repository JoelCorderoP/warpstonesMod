package com.pluma.warpstones.registry;

import com.pluma.warpstones.WarpstonesMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public final class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
        DeferredRegister.create(Registries.CREATIVE_MODE_TAB, WarpstonesMod.MODID);

    public static final RegistryObject<CreativeModeTab> WARPSTONES_TAB = CREATIVE_MODE_TABS.register("warpstones", () ->
        CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.warpstones"))
            .withTabsBefore(CreativeModeTabs.TOOLS_AND_UTILITIES)
            .icon(() -> ModItems.HOME_CRYSTAL.get().getDefaultInstance())
            .displayItems((parameters, output) -> {
                output.accept(ModItems.HOME_BEACON.get());
                output.accept(ModItems.ESCAPE_BEACON.get());
                output.accept(ModItems.HOME_CRYSTAL.get());
                output.accept(ModItems.ESCAPE_CRYSTAL.get());
            })
            .build()
    );

    private ModCreativeTabs() {}
}

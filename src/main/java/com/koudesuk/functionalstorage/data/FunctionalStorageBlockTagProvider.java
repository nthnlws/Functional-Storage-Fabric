package com.koudesuk.functionalstorage.data;

import com.koudesuk.functionalstorage.registry.FunctionalStorageBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Block;
import net.minecraft.resources.Identifier;

import java.util.concurrent.CompletableFuture;

public class FunctionalStorageBlockTagProvider extends FabricTagsProvider.BlockTagsProvider {
    public FunctionalStorageBlockTagProvider(FabricPackOutput output,
            CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider arg) {
        var drawerBuilder = builder(
                net.minecraft.tags.TagKey.create(net.minecraft.core.registries.Registries.BLOCK,
                        Identifier.fromNamespaceAndPath("functionalstorage", "drawer")));

        // Add wooden drawers to drawer tag and MINEABLE_WITH_AXE
        for (java.util.List<Block> blocks : FunctionalStorageBlocks.DRAWER_TYPES.values()) {
            for (Block block : blocks) {
                drawerBuilder.add(key(block));
                builder(BlockTags.MINEABLE_WITH_AXE).add(key(block));
            }
        }

        // Add framed drawers to MINEABLE_WITH_AXE (they are wood-based)
        for (Block framedDrawer : FunctionalStorageBlocks.FRAMED_DRAWER) {
            builder(BlockTags.MINEABLE_WITH_AXE).add(key(framedDrawer));
        }

        // Add pickaxe-mineable blocks (metal/stone-based) - matches Forge
        // implementation
        builder(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(key(FunctionalStorageBlocks.COMPACTING_DRAWER))
                .add(key(FunctionalStorageBlocks.DRAWER_CONTROLLER))
                .add(key(FunctionalStorageBlocks.ARMORY_CABINET))
                .add(key(FunctionalStorageBlocks.ENDER_DRAWER))
                .add(key(FunctionalStorageBlocks.FRAMED_COMPACTING_DRAWER))
                .add(key(FunctionalStorageBlocks.FLUID_DRAWER_1))
                .add(key(FunctionalStorageBlocks.FLUID_DRAWER_2))
                .add(key(FunctionalStorageBlocks.FLUID_DRAWER_4))
                .add(key(FunctionalStorageBlocks.CONTROLLER_EXTENSION))
                .add(key(FunctionalStorageBlocks.SIMPLE_COMPACTING_DRAWER))
                .add(key(FunctionalStorageBlocks.FRAMED_DRAWER_CONTROLLER))
                .add(key(FunctionalStorageBlocks.FRAMED_SIMPLE_COMPACTING_DRAWER))
                .add(key(FunctionalStorageBlocks.FRAMED_CONTROLLER_EXTENSION));
        for (Block framedFluidDrawer : FunctionalStorageBlocks.FRAMED_FLUID_DRAWER) {
            builder(BlockTags.MINEABLE_WITH_PICKAXE).add(key(framedFluidDrawer));
        }

        // Moving these with block carrying mods (Carry On and the like) could duplicate or lose what they
        // hold, so they opt out through the common tag, with the same blocks as the original
        var relocation = builder(net.minecraft.tags.TagKey.create(net.minecraft.core.registries.Registries.BLOCK,
                Identifier.fromNamespaceAndPath("c", "relocation_not_supported")));
        for (java.util.List<Block> blocks : FunctionalStorageBlocks.DRAWER_TYPES.values()) {
            blocks.forEach(block -> relocation.add(key(block)));
        }
        FunctionalStorageBlocks.FRAMED_DRAWER.forEach(block -> relocation.add(key(block)));
        FunctionalStorageBlocks.FRAMED_FLUID_DRAWER.forEach(block -> relocation.add(key(block)));
        relocation
                .add(key(FunctionalStorageBlocks.COMPACTING_DRAWER))
                .add(key(FunctionalStorageBlocks.DRAWER_CONTROLLER))
                .add(key(FunctionalStorageBlocks.ARMORY_CABINET))
                .add(key(FunctionalStorageBlocks.ENDER_DRAWER))
                .add(key(FunctionalStorageBlocks.FRAMED_COMPACTING_DRAWER))
                .add(key(FunctionalStorageBlocks.FLUID_DRAWER_1))
                .add(key(FunctionalStorageBlocks.FLUID_DRAWER_2))
                .add(key(FunctionalStorageBlocks.FLUID_DRAWER_4))
                .add(key(FunctionalStorageBlocks.CONTROLLER_EXTENSION))
                .add(key(FunctionalStorageBlocks.SIMPLE_COMPACTING_DRAWER))
                .add(key(FunctionalStorageBlocks.FRAMED_DRAWER_CONTROLLER))
                .add(key(FunctionalStorageBlocks.FRAMED_CONTROLLER_EXTENSION))
                .add(key(FunctionalStorageBlocks.FRAMED_SIMPLE_COMPACTING_DRAWER));
    }

    @SuppressWarnings("deprecation")
    private static ResourceKey<Block> key(Block block) {
        return block.builtInRegistryHolder().key();
    }
}

package com.cookiecraftmods.mdm.client.clock;

import com.cookiecraftmods.mdm.block.entity.WallClockBlockEntity;
import com.cookiecraftmods.mdm.init.MdmModBlockEntities;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.core.Registry;

public final class ClockClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        BlockEntityRendererProvider<WallClockBlockEntity, WallClockRenderer.State> black = WallClockRenderer::new;
        BlockEntityRendererProvider<WallClockBlockEntity, WallClockRenderer.State> wooden = WallClockRenderer::new;
        var registry = BuiltInClientRegistries.BLOCK_ENTITY_RENDERER;
        Registry.register(registry, MdmModBlockEntities.BLACK_WALL_CLOCK.getId(), black);
        Registry.register(registry, MdmModBlockEntities.WOODEN_WALL_CLOCK.getId(), wooden);
    }
}
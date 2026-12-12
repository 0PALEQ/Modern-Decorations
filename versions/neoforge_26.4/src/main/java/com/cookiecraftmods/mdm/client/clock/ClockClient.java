package com.cookiecraftmods.mdm.client.clock;

import com.cookiecraftmods.mdm.MdmMod;
import com.cookiecraftmods.mdm.block.entity.WallClockBlockEntity;
import com.cookiecraftmods.mdm.init.MdmModBlockEntities;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.registries.RegisterEvent;

@EventBusSubscriber(modid = MdmMod.MODID, value = Dist.CLIENT)
public final class ClockClient {
    @SubscribeEvent
    public static void register(RegisterEvent event) {
        event.register(ClientRegistries.BLOCK_ENTITY_RENDERER, registry -> {
            BlockEntityRendererProvider<WallClockBlockEntity, WallClockRenderer.State> black = WallClockRenderer::new;
            BlockEntityRendererProvider<WallClockBlockEntity, WallClockRenderer.State> wooden = WallClockRenderer::new;
            registry.register(MdmModBlockEntities.BLACK_WALL_CLOCK.getId(), black);
            registry.register(MdmModBlockEntities.WOODEN_WALL_CLOCK.getId(), wooden);
        });
    }
}
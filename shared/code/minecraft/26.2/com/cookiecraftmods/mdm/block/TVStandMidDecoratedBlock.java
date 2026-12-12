package com.cookiecraftmods.mdm.block;

import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;

public class TVStandMidDecoratedBlock extends TransparentHorizontalFurnitureBlock {

	public TVStandMidDecoratedBlock() {
		super(com.cookiecraftmods.mdm.registry.RegistryProperties.block().sound(FurnitureSounds.WOOD).strength(1f, 10f).noOcclusion().isRedstoneConductor((bs, br, bp) -> false).instrument(NoteBlockInstrument.BASEDRUM));
	}

}

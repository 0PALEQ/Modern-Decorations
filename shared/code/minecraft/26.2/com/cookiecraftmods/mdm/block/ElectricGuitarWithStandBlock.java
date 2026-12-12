package com.cookiecraftmods.mdm.block;


public class ElectricGuitarWithStandBlock extends TransparentHorizontalFurnitureBlock {

	public ElectricGuitarWithStandBlock() {
		super(com.cookiecraftmods.mdm.registry.RegistryProperties.block().sound(FurnitureSounds.WOOD).strength(1f, 10f).noOcclusion().isRedstoneConductor((bs, br, bp) -> false));
	}

}

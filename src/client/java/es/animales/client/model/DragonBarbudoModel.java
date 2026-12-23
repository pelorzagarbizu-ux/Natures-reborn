package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Dragón barbudo: saluda con la mano. Sus movimientos están en tools/gen/movimientos.py. */
public class DragonBarbudoModel extends ReptilModel {
	public DragonBarbudoModel(final ModelPart root) {
		super(root, "dragon_barbudo");
		cria = 1.3F; miraArriba = 20F; miraLado = 35F;
	}
}

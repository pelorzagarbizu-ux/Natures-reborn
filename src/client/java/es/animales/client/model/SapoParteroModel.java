package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Sapo partero: anda a saltitos y pita de noche. Sus movimientos están en tools/gen/movimientos.py. */
public class SapoParteroModel extends AnimadoModel {
	public SapoParteroModel(final ModelPart root) {
		super(root, "sapo_partero");
		cria = 1.3F; miraArriba = 20F; miraLado = 35F;
	}
}

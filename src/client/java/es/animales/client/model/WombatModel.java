package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Wombat: roe sentado, cava y dormita. Sus movimientos están en tools/gen/movimientos.py. */
public class WombatModel extends AnimadoModel {
	public WombatModel(final ModelPart root) {
		super(root, "wombat");
		cria = 1.3F; miraArriba = 25F; miraLado = 40F;
	}
}

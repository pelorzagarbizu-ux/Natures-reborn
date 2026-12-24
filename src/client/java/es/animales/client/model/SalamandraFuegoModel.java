package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Salamandra de fuego: charol negro con llamas. Sus movimientos están en tools/gen/movimientos.py. */
public class SalamandraFuegoModel extends ReptilModel {
	public SalamandraFuegoModel(final ModelPart root) {
		super(root, "salamandra_fuego");
		cria = 1.25F; miraArriba = 15F; miraLado = 30F;
	}
}

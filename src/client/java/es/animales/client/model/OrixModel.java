package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Órix: dos espadas en la frente. Sus movimientos están en tools/gen/movimientos.py. */
public class OrixModel extends AnimadoModel {
	public OrixModel(final ModelPart root) {
		super(root, "orix");
		cria = 1.3F; miraArriba = 25F; miraLado = 40F;
	}
}

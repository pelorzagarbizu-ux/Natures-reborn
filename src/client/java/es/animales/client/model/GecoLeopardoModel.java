package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Geco leopardo: siempre sonriendo. Sus movimientos están en tools/gen/movimientos.py. */
public class GecoLeopardoModel extends ReptilModel {
	public GecoLeopardoModel(final ModelPart root) {
		super(root, "geco_leopardo");
		cria = 1.35F; miraArriba = 20F; miraLado = 40F;
	}
}

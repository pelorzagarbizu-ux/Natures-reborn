package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Fénec: orejas como radares, cava y duerme hecho una rosca. Sus movimientos están en tools/gen/movimientos.py. */
public class FenecModel extends AnimadoModel {
	public FenecModel(final ModelPart root) {
		super(root, "fenec");
		cria = 1.35F; miraArriba = 30F; miraLado = 45F;
	}
}

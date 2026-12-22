package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Rinoceronte: se reboza en barro y embiste con el cuerno por delante. Sus movimientos están en tools/gen/movimientos.py. */
@SuppressWarnings("unused")
public class RinoceronteModel extends AnimadoModel {
	public RinoceronteModel(final ModelPart root) {
		super(root, "rinoceronte");
		cria = 1.35F; miraArriba = 12F; miraLado = 25F;
	}
}

package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Garza real: cuello en gancho al volar. Sus movimientos están en tools/gen/movimientos.py. */
public class GarzaRealModel extends AnimadoModel {
	public GarzaRealModel(final ModelPart root) {
		super(root, "garza_real");
		cria = 1.3F; miraArriba = 25F; miraLado = 50F;
		aletazo = 18F; planea = 0.4F;
	}
}

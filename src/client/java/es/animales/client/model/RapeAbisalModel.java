package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Rape abisal: el farol brilla en la oscuridad (textura aparte). Sus movimientos están en tools/gen/movimientos.py. */
public class RapeAbisalModel extends CetaceoModel {
	public RapeAbisalModel(final ModelPart root) {
		super(root, "rape_abisal");
		cria = 1.2F; miraArriba = 0F; miraLado = 16F;
	}
}

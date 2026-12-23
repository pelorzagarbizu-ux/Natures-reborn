package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Cerdo hormiguero: orejas de antena y uñas de excavadora. Sus movimientos están en tools/gen/movimientos.py. */
public class CerdoHormigueroModel extends AnimadoModel {
	public CerdoHormigueroModel(final ModelPart root) {
		super(root, "cerdo_hormiguero");
		cria = 1.3F; miraArriba = 25F; miraLado = 40F;
	}
}

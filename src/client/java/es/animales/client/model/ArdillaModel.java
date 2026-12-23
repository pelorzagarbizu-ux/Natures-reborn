package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Ardilla: roe a dos manos, da latigazos con la cola y se arropa con ella. Sus movimientos están en tools/gen/movimientos.py. */
public class ArdillaModel extends AnimadoModel {
	public ArdillaModel(final ModelPart root) {
		super(root, "ardilla");
		cria = 1.35F; miraArriba = 30F; miraLado = 50F;
	}
}

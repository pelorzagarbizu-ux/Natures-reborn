package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Búho: gira la cabeza casi del todo y de día duerme con los ojos cerrados. Sus movimientos están en tools/gen/movimientos.py. */
public class BuhoModel extends AnimadoModel {
	public BuhoModel(final ModelPart root) {
		super(root, "buho");
		cria = 1.25F; miraArriba = 25F; miraLado = 75F;
		aletazo = 13F; planea = 0.45F;
	}
}

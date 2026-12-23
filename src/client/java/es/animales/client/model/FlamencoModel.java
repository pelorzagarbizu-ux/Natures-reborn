package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Flamenco: anda de puntillas, filtra con la cabeza del revés y duerme a la pata coja. Sus movimientos están en tools/gen/movimientos.py. */
public class FlamencoModel extends AnimadoModel {
	public FlamencoModel(final ModelPart root) {
		super(root, "flamenco");
		cria = 1.3F; miraArriba = 25F; miraLado = 50F;
	}
}

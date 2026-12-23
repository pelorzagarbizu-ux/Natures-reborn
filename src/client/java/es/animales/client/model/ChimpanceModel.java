package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Chimpancé: despioja, tamborilea en el pecho, lanza piedras y pesca termitas con la mano. Sus movimientos están en tools/gen/movimientos.py. */
public class ChimpanceModel extends AnimadoModel {
	public ChimpanceModel(final ModelPart root) {
		super(root, "chimpance");
		cria = 1.35F; miraArriba = 25F; miraLado = 45F;
	}
}

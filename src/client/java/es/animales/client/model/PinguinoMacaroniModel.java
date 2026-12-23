package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Pingüino macaroni: presume de penachos. Sus movimientos están en tools/gen/movimientos.py. */
public class PinguinoMacaroniModel extends AnimadoModel {
	public PinguinoMacaroniModel(final ModelPart root) {
		super(root, "pinguino_macaroni");
		cria = 1.35F; miraArriba = 25F; miraLado = 50F;
	}
}

package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Lobo de crin: otea por encima de la hierba y ladra ronco. Sus movimientos están en tools/gen/movimientos.py. */
@SuppressWarnings("unused")
public class LoboCrinModel extends AnimadoModel {
	public LoboCrinModel(final ModelPart root) {
		super(root, "lobo_crin");
		cria = 1.35F; miraArriba = 35F; miraLado = 45F;
	}
}

package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Tarsio: todo ojos. Sus movimientos están en tools/gen/movimientos.py. */
public class TarsioModel extends AnimadoModel {
	public TarsioModel(final ModelPart root) {
		super(root, "tarsio");
		cria = 1.3F; miraArriba = 35F; miraLado = 80F;
	}
}

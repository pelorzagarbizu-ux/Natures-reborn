package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Mantis: solo anda con cuatro patas; las otras dos rezan. Sus movimientos están en tools/gen/movimientos.py. */
public class MantisModel extends ArtropodoModel {
	public MantisModel(final ModelPart root) {
		super(root, "mantis");
		cria = 1.2F; miraArriba = 25F; miraLado = 60F;
		zancada = 8F; abre = 0.3F;
	}
}

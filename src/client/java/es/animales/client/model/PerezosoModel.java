package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Perezoso: vive a cámara lenta, colgado boca abajo de las ramas. Sus movimientos están en tools/gen/movimientos.py. */
public class PerezosoModel extends AnimadoModel {
	public PerezosoModel(final ModelPart root) {
		super(root, "perezoso");
		cria = 1.3F; miraArriba = 35F; miraLado = 50F;
	}
}

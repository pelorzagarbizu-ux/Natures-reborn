package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Lémur: toma el sol con los brazos abiertos, agita la cola y salta de lado. Sus movimientos están en tools/gen/movimientos.py. */
public class LemurModel extends AnimadoModel {
	public LemurModel(final ModelPart root) {
		super(root, "lemur");
		cria = 1.4F; miraArriba = 30F; miraLado = 50F;
	}
}

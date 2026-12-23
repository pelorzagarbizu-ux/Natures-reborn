package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Mandril: despioja sentado y bosteza enseñando los colmillos. Sus movimientos están en tools/gen/movimientos.py. */
public class MandrilModel extends AnimadoModel {
	public MandrilModel(final ModelPart root) {
		super(root, "mandril");
		cria = 1.35F; miraArriba = 25F; miraLado = 45F;
	}
}

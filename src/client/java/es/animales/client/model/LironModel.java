package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Lirón: duerme de día hecho una bola. Sus movimientos están en tools/gen/movimientos.py. */
public class LironModel extends AnimadoModel {
	public LironModel(final ModelPart root) {
		super(root, "liron");
		cria = 1.35F; miraArriba = 25F; miraLado = 50F;
	}
}

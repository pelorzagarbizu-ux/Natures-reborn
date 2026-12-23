package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Ornitorrinco: torpe en tierra, un torpedo en el agua. Sus movimientos están en tools/gen/movimientos.py. */
public class OrnitorrincoModel extends AnimadoModel {
	public OrnitorrincoModel(final ModelPart root) {
		super(root, "ornitorrinco");
		cria = 1.35F; miraArriba = 20F; miraLado = 40F;
	}
}

package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Serval: cae en picado sobre la presa, se lame y descansa. Sus movimientos están en tools/gen/movimientos.py. */
public class ServalModel extends AnimadoModel {
	public ServalModel(final ModelPart root) {
		super(root, "serval");
		cria = 1.35F; miraArriba = 30F; miraLado = 45F;
	}
}

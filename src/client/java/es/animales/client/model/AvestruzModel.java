package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Avestruz: corre como nadie y da patadas de kárate. Sus movimientos están en tools/gen/movimientos.py. */
public class AvestruzModel extends AnimadoModel {
	public AvestruzModel(final ModelPart root) {
		super(root, "avestruz");
		cria = 1.3F; miraArriba = 25F; miraLado = 45F;
	}
}

package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Búfalo cafre: se embarra, rumia y amenaza antes de cargar. Sus movimientos están en tools/gen/movimientos.py. */
public class BufaloModel extends AnimadoModel {
	public BufaloModel(final ModelPart root) {
		super(root, "bufalo");
		cria = 1.35F; miraArriba = 25F; miraLado = 35F;
	}
}

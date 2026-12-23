package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Puercoespín: eriza y hace sonar las púas. Sus movimientos están en tools/gen/movimientos.py. */
public class PuercoespinModel extends AnimadoModel {
	public PuercoespinModel(final ModelPart root) {
		super(root, "puercoespin");
		cria = 1.35F; miraArriba = 25F; miraLado = 45F;
	}
}

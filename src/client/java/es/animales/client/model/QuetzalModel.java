package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Quetzal: la cola ondea sola detrás de él. Sus movimientos están en tools/gen/movimientos.py. */
public class QuetzalModel extends AnimadoModel {
	public QuetzalModel(final ModelPart root) {
		super(root, "quetzal");
		cria = 1.3F; miraArriba = 25F; miraLado = 60F;
		aletazo = 10F; planea = 0.4F;
	}
}

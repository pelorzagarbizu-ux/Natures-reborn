package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Mofeta: avisa a pisotones con el plumero tieso y rocía haciendo el pino. Sus movimientos están en tools/gen/movimientos.py. */
@SuppressWarnings("unused")
public class MofetaModel extends AnimadoModel {
	public MofetaModel(final ModelPart root) {
		super(root, "mofeta");
		cria = 1.35F; miraArriba = 30F; miraLado = 40F;
	}
}

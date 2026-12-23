package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Ñu: brinca, cornea el suelo de rodillas y sacude la cabeza. Sus movimientos están en tools/gen/movimientos.py. */
@SuppressWarnings("unused")
public class NuModel extends AnimadoModel {
	public NuModel(final ModelPart root) {
		super(root, "nu");
		cria = 1.35F; miraArriba = 25F; miraLado = 40F;
	}
}

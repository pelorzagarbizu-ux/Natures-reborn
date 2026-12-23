package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Tortuga caimán: su cebo está en la lengua. Sus movimientos están en tools/gen/movimientos.py. */
public class TortugaCaimanModel extends AnimadoModel {
	public TortugaCaimanModel(final ModelPart root) {
		super(root, "tortuga_caiman");
		cria = 1.2F; miraArriba = 20F; miraLado = 30F;
	}
}

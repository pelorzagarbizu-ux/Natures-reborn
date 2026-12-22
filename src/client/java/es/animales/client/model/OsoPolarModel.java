package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Oso polar: espera junto al agujero, rompe el hielo y se alza. Sus movimientos están en tools/gen/movimientos.py. */
@SuppressWarnings("unused")
public class OsoPolarModel extends AnimadoModel {
	public OsoPolarModel(final ModelPart root) {
		super(root, "oso_polar");
		cria = 1.35F; miraArriba = 20F; miraLado = 35F;
	}
}

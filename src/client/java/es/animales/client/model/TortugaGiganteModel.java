package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Tortuga gigante: sin prisa ninguna, y si algo la asusta se mete en casa. Sus movimientos están en tools/gen/movimientos.py. */
public class TortugaGiganteModel extends AnimadoModel {
	public TortugaGiganteModel(final ModelPart root) {
		super(root, "tortuga_gigante");
		cria = 1.3F; miraArriba = 25F; miraLado = 35F;
	}
}

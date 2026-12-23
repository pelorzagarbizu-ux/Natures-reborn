package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Casuario: retumba con la cabeza baja y pelea a patadas. Sus movimientos están en tools/gen/movimientos.py. */
public class CasuarioModel extends AnimadoModel {
	public CasuarioModel(final ModelPart root) {
		super(root, "casuario");
		cria = 1.3F; miraArriba = 25F; miraLado = 45F;
	}
}

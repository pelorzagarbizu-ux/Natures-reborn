package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Secretario: patadas y penacho. Sus movimientos están en tools/gen/movimientos.py. */
public class SecretarioModel extends AnimadoModel {
	public SecretarioModel(final ModelPart root) {
		super(root, "secretario");
		cria = 1.3F; miraArriba = 25F; miraLado = 50F;
	}
}

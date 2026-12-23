package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Colibrí: se queda quieto en el aire batiendo las alas a toda velocidad. Sus movimientos están en tools/gen/movimientos.py. */
public class ColibriModel extends AnimadoModel {
	public ColibriModel(final ModelPart root) {
		super(root, "colibri");
		cria = 1.3F; miraArriba = 20F; miraLado = 50F;
		aletazo = 2.2F; planea = 0F;
	}
}

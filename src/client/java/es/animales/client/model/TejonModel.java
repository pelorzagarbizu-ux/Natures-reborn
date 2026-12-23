package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Tejón: cava, se yergue a olfatear y bufa hinchado. Sus movimientos están en tools/gen/movimientos.py. */
@SuppressWarnings("unused")
public class TejonModel extends AnimadoModel {
	public TejonModel(final ModelPart root) {
		super(root, "tejon");
		cria = 1.35F; miraArriba = 30F; miraLado = 40F;
	}
}

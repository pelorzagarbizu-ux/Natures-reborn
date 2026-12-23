package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Nutria: ondula al nadar, flota boca arriba y come con las manos. Sus movimientos están en tools/gen/movimientos.py. */
public class NutriaModel extends AnimadoModel {
	public NutriaModel(final ModelPart root) {
		super(root, "nutria");
		cria = 1.35F; miraArriba = 30F; miraLado = 40F;
	}
}

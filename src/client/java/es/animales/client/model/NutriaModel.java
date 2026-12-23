package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;

/** Nutria: ondula al nadar, flota boca arriba y come sujetando el pez. Sus movimientos están en tools/gen/movimientos.py. */
@SuppressWarnings("unused")
public class NutriaModel extends AnimadoModel {
	private final ModelPart fish;

	public NutriaModel(final ModelPart root) {
		super(root, "nutria");
		fish = p("head", "fish");
		cria = 1.35F; miraArriba = 30F; miraLado = 40F;
	}

	@Override
	protected void extra(final AnimalRenderState s) {
		fish.visible = s.valor[3] > 0.5F;
	}
}

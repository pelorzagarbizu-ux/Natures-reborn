package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;

/** Yak: rumia, barre la nieve con el morro y se la sacude de encima. Sus movimientos están en tools/gen/movimientos.py. */
public class YakModel extends AnimadoModel {
	private final ModelPart alforjas;

	public YakModel(final ModelPart root) {
		super(root, "yak");
		alforjas = p("body", "bags");
		cria = 1.3F; miraArriba = 25F; miraLado = 35F;
	}

	@Override
	protected void extra(final AnimalRenderState s) {
		alforjas.visible = s.valor[1] > 0.5F;   // solo si lleva cofre
	}
}

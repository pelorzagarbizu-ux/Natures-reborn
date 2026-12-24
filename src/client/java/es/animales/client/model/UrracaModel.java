package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Urraca: la joya solo se ve mientras lleva botín. Sus movimientos están en tools/gen/movimientos.py. */
public class UrracaModel extends AnimadoModel {
	private final ModelPart joya;

	public UrracaModel(final ModelPart root) {
		super(root, "urraca");
		this.joya = this.head.getChild("loot");
		cria = 1.3F; miraArriba = 25F; miraLado = 60F;
		aletazo = 9F; planea = 0.35F;
	}

	@Override
	protected void extra(final AnimalRenderState s) {
		this.joya.visible = s.valor[2] > 0.4F;
	}
}

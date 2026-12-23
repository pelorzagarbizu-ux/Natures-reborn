package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Bufalo;
import net.minecraft.client.model.geom.ModelPart;

/** Búfalo cafre: se embarra, rumia y a veces lleva una garcilla encima. Sus movimientos están en tools/gen/movimientos.py. */
@SuppressWarnings("unused")
public class BufaloModel extends AnimadoModel {
	private final ModelPart bird;

	public BufaloModel(final ModelPart root) {
		super(root, "bufalo");
		bird = p("body", "bird");
		cria = 1.35F; miraArriba = 25F; miraLado = 35F;
	}

	@Override
	protected void extra(final AnimalRenderState s) {
		bird.visible = s.accion == Bufalo.PICABUEYES;
	}
}

package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;

/** Alce: gigante de zancada elástica; las crías no tienen astas. Sus movimientos están en tools/gen/movimientos.py. */
@SuppressWarnings("unused")
public class AlceModel extends AnimadoModel {
	private final ModelPart rAnt, lAnt;

	public AlceModel(final ModelPart root) {
		super(root, "alce");
		rAnt = p("neck", "head", "right_antler"); lAnt = p("neck", "head", "left_antler");
		cria = 1.35F; miraArriba = 15F; miraLado = 30F;
	}

	@Override
	protected void extra(final AnimalRenderState s) {
		rAnt.visible = lAnt.visible = !s.isBaby;
	}
}

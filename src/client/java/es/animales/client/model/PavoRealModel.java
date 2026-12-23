package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.PavoReal;
import net.minecraft.client.model.geom.ModelPart;

/** Pavo real: abre el abanico y lo hace temblar. Sus movimientos están en tools/gen/movimientos.py. */
public class PavoRealModel extends AnimadoModel {
	private final ModelPart train;

	public PavoRealModel(final ModelPart root) {
		super(root, "pavo_real");
		train = p("body", "train");
		cria = 1.35F; miraArriba = 25F; miraLado = 50F;
	}

	@Override
	protected void extra(final AnimalRenderState s) {
		train.visible = s.variante != PavoReal.VARIANTE_HEMBRA && !s.isBaby;   // ni la pava ni los pollos llevan tren
	}
}

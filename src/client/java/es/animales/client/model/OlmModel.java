package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Proteo: ciego, con branquias de pluma que no paran de moverse. Sus movimientos están en tools/gen/movimientos.py. */
public class OlmModel extends ReptilModel {
	private final ModelPart branquiaDer, branquiaIzq;

	public OlmModel(final ModelPart root) {
		super(root, "olm");
		branquiaDer = p("head", "right_gill"); branquiaIzq = p("head", "left_gill"); curva = 0.2F;
		cria = 1.3F; miraArriba = 15F; miraLado = 30F;
	}

	@Override
	protected void extra(final AnimalRenderState s) {
		super.extra(s);
		float a = Mth.sin(s.ageInTicks * 0.14F + s.semilla % 7) * 0.22F, b = Mth.cos(s.ageInTicks * 0.09F) * 0.1F;
		branquiaDer.yRot -= a; branquiaIzq.yRot += a;   // se airean a la vez
		branquiaDer.zRot += b; branquiaIzq.zRot -= b;
	}
}

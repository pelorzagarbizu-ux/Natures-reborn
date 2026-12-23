package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Grulla coronada: una corona de hebras de oro. Sus movimientos están en tools/gen/movimientos.py. */
public class GrullaCoronadaModel extends AnimadoModel {
	private final ModelPart corona;

	public GrullaCoronadaModel(final ModelPart root) {
		super(root, "grulla_coronada");
		this.corona = this.head.getChild("crest");
		cria = 1.3F; miraArriba = 25F; miraLado = 50F;
	}

	/** Las hebras de la corona tiemblan con cualquier cosa. */
	@Override
	protected void extra(final AnimalRenderState s) {
		this.corona.zRot += 0.04F * Mth.sin(s.ageInTicks * 0.35F) + 0.08F * Math.min(1F, s.walkAnimationSpeed) * Mth.sin(s.walkAnimationPos * 1.3F);
	}
}

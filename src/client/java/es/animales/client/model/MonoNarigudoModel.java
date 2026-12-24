package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Mono narigudo: la nariz se le bambolea al andar. Sus movimientos están en tools/gen/movimientos.py. */
public class MonoNarigudoModel extends AnimadoModel {
	private final ModelPart nariz, punta;

	public MonoNarigudoModel(final ModelPart root) {
		super(root, "mono_narigudo");
		this.nariz = this.head.getChild("nose");
		this.punta = this.nariz.getChild("nose_tip");
		cria = 1.35F; miraArriba = 30F; miraLado = 55F;
	}

	/** Una nariz así tiene vida propia. */
	@Override
	protected void extra(final AnimalRenderState s) {
		float k = Math.min(1F, s.walkAnimationSpeed * 1.5F);
		this.nariz.xRot += 0.05F * Mth.sin(s.ageInTicks * 0.08F) + 0.13F * k * Mth.sin(s.walkAnimationPos * 1.3324F);
		this.nariz.zRot += 0.16F * k * Mth.sin(s.walkAnimationPos * 0.6662F);
		this.punta.xRot += 0.14F * k * Mth.sin(s.walkAnimationPos * 1.3324F - 0.7F);
	}
}

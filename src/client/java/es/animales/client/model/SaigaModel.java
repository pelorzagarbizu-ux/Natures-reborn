package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Saiga: la nariz se le bambolea a cada paso. Sus movimientos están en tools/gen/movimientos.py. */
public class SaigaModel extends AnimadoModel {
	private final ModelPart trompa;

	public SaigaModel(final ModelPart root) {
		super(root, "saiga");
		this.trompa = this.head.getChild("trunk");
		cria = 1.35F; miraArriba = 30F; miraLado = 45F;
	}

	@Override
	protected void extra(final AnimalRenderState s) {
		float k = Math.min(1F, s.walkAnimationSpeed * 1.5F);
		this.trompa.xRot += (0.05F * Mth.sin(s.ageInTicks * 0.08F) + 0.12F * k * Mth.sin(s.walkAnimationPos * 1.3324F));
		this.trompa.zRot += 0.1F * k * Mth.sin(s.walkAnimationPos * 0.6662F);
	}
}

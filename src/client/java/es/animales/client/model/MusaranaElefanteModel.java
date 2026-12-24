package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Musaraña elefante: la trompa no para quieta. Sus movimientos están en tools/gen/movimientos.py. */
public class MusaranaElefanteModel extends AnimadoModel {
	private final ModelPart trompa;

	public MusaranaElefanteModel(final ModelPart root) {
		super(root, "musarana_elefante");
		this.trompa = this.head.getChild("trunk");
		cria = 1.35F; miraArriba = 30F; miraLado = 50F;
	}

	@Override
	protected void extra(final AnimalRenderState s) {
		float k = Math.min(1F, s.walkAnimationSpeed * 1.5F);
		this.trompa.yRot += 0.18F * Mth.sin(s.ageInTicks * 0.13F) * Mth.sin(s.ageInTicks * 0.031F);
		this.trompa.xRot += 0.1F * k * Mth.sin(s.walkAnimationPos * 1.3324F);
	}
}

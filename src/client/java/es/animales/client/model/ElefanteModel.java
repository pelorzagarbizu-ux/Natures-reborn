package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Elefante: la trompa se mece al andar. Sus movimientos están en tools/gen/movimientos.py. */
@SuppressWarnings("unused")
public class ElefanteModel extends AnimadoModel {
	private final ModelPart trunk, trunk2, trunk3;

	public ElefanteModel(final ModelPart root) {
		super(root, "elefante");
		trunk = p("head", "trunk"); trunk2 = p("head", "trunk", "trunk2"); trunk3 = p("head", "trunk", "trunk2", "trunk3");
		cria = 1.3F; miraArriba = 15F; miraLado = 25F;
	}

	@Override
	protected void extra(final AnimalRenderState s) {
		float k = Paso.suave(s.walkAnimationSpeed * 3F) * libre, f = s.walkAnimationPos * 0.48F;
		trunk.zRot += Mth.sin(f - 0.8F) * 0.10F * k;
		trunk2.zRot += Mth.sin(f - 1.5F) * 0.12F * k;
		trunk3.zRot += Mth.sin(f - 2.2F) * 0.14F * k;
	}
}

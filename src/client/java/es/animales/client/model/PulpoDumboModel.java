package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Pulpo dumbo: nada con las orejas. Sus movimientos están en tools/gen/movimientos.py. */
public class PulpoDumboModel extends AnimadoModel {
	public PulpoDumboModel(final ModelPart root) {
		super(root, "pulpo_dumbo");
		cria = 1.2F; miraArriba = 20F; miraLado = 35F;
	}

	/** Apunta hacia donde nada. */
	@Override
	protected void extra(final AnimalRenderState s) {
		if (s.nadando) {
			girar(Mth.clamp(s.xRot, -40F, 40F) * Mth.DEG_TO_RAD * 0.5F, s.ladeo * 0.8F, this.body.getInitialPose().y(), this.body.getInitialPose().z());
		}
	}
}

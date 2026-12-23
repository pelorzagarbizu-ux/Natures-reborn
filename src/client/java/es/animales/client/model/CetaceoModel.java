package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Mamíferos marinos: apuntan con todo el cuerpo hacia donde nadan y se ladean en las curvas. */
public abstract class CetaceoModel extends AnimadoModel {
	private final ModelPart jaw;

	protected CetaceoModel(final ModelPart root, final String id) {
		super(root, id);
		this.jaw = op("body", "head", "jaw");
		cria = 1.2F; miraArriba = 0F; miraLado = 14F;
	}

	@Override
	protected float fuerzaNado(final AnimalRenderState s) { return 0.4F + 0.6F * s.nadoVel; }

	@Override
	protected void extra(final AnimalRenderState s) {
		if (s.nadando) {
			girar(Mth.clamp(s.xRot, -60F, 60F) * Mth.DEG_TO_RAD, s.ladeo * 0.9F, this.body.getInitialPose().y(), this.body.getInitialPose().z());
		}
		if (this.jaw != null && s.valor[1] > 0.01F) {   // de caza, con la boca entreabierta
			this.jaw.xRot += (0.12F + Math.max(0F, Mth.sin(s.ageInTicks * 0.3F)) * 0.2F) * s.valor[1];
		}
	}
}

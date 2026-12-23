package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Pulpo: por el fondo camina con los brazos; para huir, sale a chorro con la cabeza por delante. Sus movimientos están en tools/gen/movimientos.py. */
public class PulpoModel extends AnimadoModel {
	private final ModelPart[] brazo = new ModelPart[8], medio = new ModelPart[8];
	private final ModelPart manto;

	public PulpoModel(final ModelPart root) {
		super(root, "pulpo");
		for (int i = 0; i < 8; i++) {
			this.brazo[i] = p("body", "arm" + i);
			this.medio[i] = this.brazo[i].getChild("armb" + i);
		}
		this.manto = p("body", "mantle");
		cria = 1.2F; miraArriba = 15F; miraLado = 30F;
	}

	@Override
	protected float fuerzaNado(final AnimalRenderState s) { return 0.35F + 0.65F * Paso.suave(s.nadoVel * 2F); }

	@Override
	protected void extra(final AnimalRenderState s) {
		float late = Mth.sin(s.ageInTicks * 0.16F) * 0.035F;   // respira hinchando el manto
		this.manto.xScale = 1F + late;
		this.manto.zScale = 1F + late;
		this.manto.yScale = 1F - late * 0.5F;
		if (s.nadando) {
			girar(Mth.clamp(s.xRot, -50F, 50F) * Mth.DEG_TO_RAD * 0.7F, s.ladeo, this.body.getInitialPose().y(), 0F);
			return;
		}
		float k = Paso.suave(s.walkAnimationSpeed / 0.22F);
		if (k > 0.001F) {
			for (int i = 0; i < 8; i++) {
				float f = s.walkAnimationPos * 0.9F + i * 2.4F;
				this.brazo[i].xRot += Math.max(0F, Mth.sin(f)) * 0.45F * k;
				this.brazo[i].yRot += Mth.cos(f) * 0.3F * (i < 4 ? 1F : -1F) * k;
				this.medio[i].xRot -= Math.max(0F, Mth.sin(f)) * 0.35F * k;
			}
		}
	}
}

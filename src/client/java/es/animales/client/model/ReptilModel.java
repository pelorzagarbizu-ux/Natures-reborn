package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Reptiles y anfibios con cola: al andar, el cuerpo se dobla en S y la onda baja por la cola. La lengua (si hay) sale a probar el aire. */
public abstract class ReptilModel extends AnimadoModel {
	private final ModelPart tail, medio, punta;
	protected final ModelPart tongue;
	/** Cuánto se dobla el cuerpo al andar. */
	protected float curva = 0.14F;

	protected ReptilModel(final ModelPart root, final String id) {
		super(root, id);
		this.tail = op("body", "tail");
		this.medio = op("body", "tail", "tail_mid");
		this.punta = this.medio != null ? op("body", "tail", "tail_mid", "tail_tip") : op("body", "tail", "tail_tip");
		this.tongue = this.cuello != null ? op("neck", "head", "tongue") : op("head", "tongue");
	}

	@Override
	protected void extra(final AnimalRenderState s) {
		float k = Paso.suave(s.walkAnimationSpeed / 0.28F) * (s.nadando ? 0.5F : 1F);
		if (k > 0.001F && this.paso != null) {
			float f = this.paso.fase(s.walkAnimationPos) + 0.9F;
			float giro = Mth.cos(f) * this.curva * k;
			this.body.yRot += giro;
			ModelPart suelta = this.cuello != null ? this.cuello : this.head;
			suelta.x += Mth.sin(giro) * (suelta.getInitialPose().z() - this.body.getInitialPose().z());
			suelta.yRot -= giro * 0.6F;
			if (this.tail != null) {
				this.tail.yRot -= Mth.cos(f - 0.7F) * this.curva * 1.9F * k;
			}
			if (this.medio != null) {
				this.medio.yRot -= Mth.cos(f - 1.5F) * this.curva * 2.0F * k;
			}
			if (this.punta != null) {
				this.punta.yRot -= Mth.cos(f - 2.3F) * this.curva * 2.2F * k;
			}
		}
		if (this.tongue != null) {
			float t = s.ageInTicks + s.semilla % 97;
			this.tongue.visible = Mth.sin(t * (s.agresivo ? 0.3F : 0.11F)) > 0.72F;
			this.tongue.zScale = 0.5F + Mth.abs(Mth.sin(t * 0.9F)) * 0.6F;
			this.tongue.xRot += Mth.sin(t * 1.8F) * 0.25F;
		}
	}
}

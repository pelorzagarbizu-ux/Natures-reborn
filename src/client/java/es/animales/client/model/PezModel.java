package es.animales.client.model;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.util.Mth;

/** Peces: la cola ondea al nadar (más deprisa fuera del agua, al coletear). */
public class PezModel extends EntityModel<LivingEntityRenderState> {
	private final ModelPart body, cola;

	public PezModel(final ModelPart root) {
		super(root);
		this.body = root.getChild("body");
		this.cola = this.body.getChild("tail_fin");
	}

	@Override
	public void setupAnim(final LivingEntityRenderState s) {
		super.setupAnim(s);
		// más rápido y más amplio cuanto más deprisa nada; parado, un coleteo suave; fuera del agua, coletea
		float vel = Math.min(1F, s.walkAnimationSpeed * 4F);
		float amp = s.isInWater ? 0.6F + 0.7F * vel : 1.6F;
		float frec = s.isInWater ? 0.35F + 0.4F * vel : 1.4F;
		float t = frec * s.ageInTicks + (Math.round(s.ageInTicks * 0 + s.bodyRot) % 17) * 0.9F;
		this.cola.yRot = -amp * 0.45F * Mth.sin(t);
		this.body.yRot = amp * 0.12F * Mth.sin(t - 0.9F);
		this.body.zRot = amp * 0.03F * Mth.sin(t * 0.5F);
		if (this.body.hasChild("pleo0r")) {
			this.gamba(s.ageInTicks, vel);
		}
	}

	/** La gamba nada con las aletitas de la barriga, en ola, y tantea con las antenas. */
	private void gamba(final float t, final float vel) {
		for (int k = 0; k < 3; k++) {
			float rema = Mth.sin(t * (0.5F + 0.4F * vel) - k * 0.9F) * (0.3F + 0.3F * vel);
			this.body.getChild("pleo" + k + "r").xRot += rema;
			this.body.getChild("pleo" + k + "l").xRot += rema;
			this.body.getChild("leg" + k + "r").xRot += Mth.sin(t * 0.25F + k * 2F) * 0.2F;
			this.body.getChild("leg" + k + "l").xRot += Mth.sin(t * 0.25F + k * 2F + 3F) * 0.2F;
		}
		this.cola.xRot += Mth.sin(t * 0.12F) * 0.15F;
		for (int l = 0; l < 2; l++) {
			String lado = l == 0 ? "r" : "l";
			ModelPart antena = this.body.getChild("ant_" + lado);
			antena.xRot += Mth.sin(t * 0.09F + l * 1.7F) * 0.2F;
			antena.yRot += Mth.sin(t * 0.07F + l * 2.3F) * 0.2F;
			antena.getChild("ant_" + lado + "_tip").xRot += Mth.sin(t * 0.09F + l * 1.7F - 0.8F) * 0.25F;
			this.body.getChild("claw_" + lado).xRot += Mth.sin(t * 0.11F + l * 2F) * 0.15F;
		}
	}
}

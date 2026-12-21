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
	}
}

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
		float amp = s.isInWater ? 1.0F : 1.6F;
		float frec = s.isInWater ? 0.6F : 1.4F;
		this.cola.yRot = -amp * 0.45F * Mth.sin(frec * s.ageInTicks);
		this.body.yRot = amp * 0.06F * Mth.sin(frec * s.ageInTicks + 1.0F);
	}
}

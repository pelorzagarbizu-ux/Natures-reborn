package es.animales.client.render;

import es.animales.AnimalesMod;
import es.animales.client.AnimalesClient;
import es.animales.client.model.ErizoModel;
import es.animales.entity.Erizo;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;

public class ErizoRenderer extends MobRenderer<Erizo, ErizoRenderState, ErizoModel> {
	private static final Identifier TEXTURA = AnimalesMod.id("textures/entity/erizo/erizo.png");

	public ErizoRenderer(final EntityRendererProvider.Context context) {
		super(context, new ErizoModel(context.bakeLayer(AnimalesClient.CAPA_ERIZO)), 0.32F);
	}

	@Override
	public ErizoRenderState createRenderState() {
		return new ErizoRenderState();
	}

	@Override
	public void extractRenderState(final Erizo entity, final ErizoRenderState state, final float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
		state.bola = entity.estaHechoBola();
		state.sentado = entity.isInSittingPose();
		state.enrollarAnimationState.copyFrom(entity.enrollarAnimationState);
		state.olisquearAnimationState.copyFrom(entity.olisquearAnimationState);
	}

	@Override
	protected void scale(final ErizoRenderState s, final com.mojang.blaze3d.vertex.PoseStack pose) {
		if (s.ageScale != 1.0F) {
			pose.scale(s.ageScale, s.ageScale, s.ageScale);
		}
	}

	@Override
	public Identifier getTextureLocation(final ErizoRenderState state) {
		return TEXTURA;
	}
}

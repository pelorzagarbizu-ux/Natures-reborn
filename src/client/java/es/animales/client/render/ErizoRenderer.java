package es.animales.client.render;

import es.animales.AnimalesMod;
import es.animales.client.AnimalesClient;
import es.animales.client.model.ErizoModel;
import es.animales.entity.Erizo;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;

public class ErizoRenderer extends MobRenderer<Erizo, AnimalRenderState, ErizoModel> {
	private static final Identifier[] TEXTURAS = {
		AnimalesMod.id("textures/entity/erizo/erizo.png"),
		AnimalesMod.id("textures/entity/erizo/erizo_1.png"),
		AnimalesMod.id("textures/entity/erizo/erizo_2.png")
	};

	public ErizoRenderer(final EntityRendererProvider.Context context) {
		super(context, new ErizoModel(context.bakeLayer(AnimalesClient.CAPA_ERIZO)), 0.32F);
	}

	@Override
	public AnimalRenderState createRenderState() {
		return new AnimalRenderState();
	}

	@Override
	public void extractRenderState(final Erizo e, final AnimalRenderState s, final float pt) {
		super.extractRenderState(e, s, pt);
		s.valor[1] = e.bolaAnim(pt);
		s.valor[2] = e.suenoAnim(pt);
		float peso = e.pesoAccion(pt);
		s.pesoAccion = peso * peso * (3F - 2F * peso);
		s.accion = s.pesoAccion > 0.02F ? e.ultimaAccion() : 0;
		s.accionViva = e.accionViva();
		s.edadAccion = e.edadAccion(pt);
		s.variante = e.variante();
		s.sentado = e.isInSittingPose();
		s.semilla = e.getId();
		s.velH = (float) e.getDeltaMovement().horizontalDistance();
		s.enSuelo = e.onGround() || e.isInWater();
		s.nadando = e.isInWater() && !e.onGround() && !e.isPassenger();
		s.golpe = e.hurtTime > 0 ? Math.max(0F, (e.hurtTime - pt) / 10F) : 0F;
	}

	@Override
	protected void scale(final AnimalRenderState s, final com.mojang.blaze3d.vertex.PoseStack pose) {
		if (s.ageScale != 1.0F) {
			pose.scale(s.ageScale, s.ageScale, s.ageScale);
		}
	}

	@Override
	public Identifier getTextureLocation(final AnimalRenderState s) {
		return TEXTURAS[s.variante];
	}
}

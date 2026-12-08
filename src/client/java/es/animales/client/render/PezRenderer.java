package es.animales.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import es.animales.AnimalesMod;
import es.animales.client.model.PezModel;
import es.animales.entity.Pez;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;

/** Renderizador de los 40 peces: cada uno con su textura; fuera del agua se tumba de lado y coletea. */
public class PezRenderer extends MobRenderer<Pez, LivingEntityRenderState, PezModel> {
	private final Identifier textura;
	private final boolean plano;

	public PezRenderer(final EntityRendererProvider.Context ctx, final String id, final ModelLayerLocation capa, final float sombra, final boolean plano) {
		super(ctx, new PezModel(ctx.bakeLayer(capa)), sombra);
		this.textura = AnimalesMod.id("textures/entity/" + id + "/" + id + ".png");
		this.plano = plano;
	}

	@Override
	public Identifier getTextureLocation(final LivingEntityRenderState s) {
		return this.textura;
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	protected void setupRotations(final LivingEntityRenderState s, final PoseStack pose, final float bodyRot, final float escala) {
		super.setupRotations(s, pose, bodyRot, escala);
		pose.rotateDegrees(Axis.YP, 4.3F * Mth.sin(0.6F * s.ageInTicks));
		if (!s.isInWater && !this.plano) {
			pose.translate(0.1F, 0.1F, -0.1F);
			pose.rotateDegrees(Axis.ZP, 90.0F);
		}
	}
}

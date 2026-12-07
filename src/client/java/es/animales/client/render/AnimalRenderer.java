package es.animales.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import es.animales.AnimalesMod;
import es.animales.client.model.AnimalModel;
import es.animales.entity.AnimalBase;
import java.util.function.Function;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;

/** Renderizador común: el modelo y la textura cambian según el animal. */
public class AnimalRenderer<T extends AnimalBase> extends MobRenderer<T, AnimalRenderState, AnimalModel> {
	private final Identifier textura;
	private final Identifier texturaCria;
	private final float escala;

	public AnimalRenderer(final EntityRendererProvider.Context ctx, final String id, final ModelLayerLocation capa,
			final Function<ModelPart, AnimalModel> modelo, final float sombra, final float escala, final boolean conCria) {
		super(ctx, modelo.apply(ctx.bakeLayer(capa)), sombra);
		this.textura = AnimalesMod.id("textures/entity/" + id + "/" + id + ".png");
		this.texturaCria = conCria ? AnimalesMod.id("textures/entity/" + id + "/" + id + "_cria.png") : this.textura;
		this.escala = escala;
	}

	@Override
	public AnimalRenderState createRenderState() {
		return new AnimalRenderState();
	}

	@Override
	public void extractRenderState(final T e, final AnimalRenderState s, final float pt) {
		super.extractRenderState(e, s, pt);
		s.ataque.copyFrom(e.ataque);
		for (int i = 0; i < s.especial.length; i++) {
			s.especial[i].copyFrom(e.especial[i]);
		}
		for (int i = 0; i < s.valor.length; i++) {
			s.valor[i] = e.valorRender(i, pt);
		}
		s.agresivo = e.isAggressive();
	}

	@Override
	protected void scale(final AnimalRenderState s, final PoseStack pose) {
		if (this.escala != 1.0F) {
			pose.scale(this.escala, this.escala, this.escala);
		}
	}

	@Override
	public Identifier getTextureLocation(final AnimalRenderState s) {
		return s.isBaby ? this.texturaCria : this.textura;
	}
}

package es.animales.client.render;

import es.animales.AnimalesMod;
import es.animales.entity.FlechaAguila;
import net.minecraft.client.renderer.entity.ArrowRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.ArrowRenderState;
import net.minecraft.resources.Identifier;

public class FlechaAguilaRenderer extends ArrowRenderer<FlechaAguila, ArrowRenderState> {
	private static final Identifier TEXTURA = AnimalesMod.id("textures/entity/projectiles/flecha_aguila.png");

	public FlechaAguilaRenderer(final EntityRendererProvider.Context ctx) {
		super(ctx);
	}

	@Override
	protected Identifier getTextureLocation(final ArrowRenderState s) {
		return TEXTURA;
	}

	@Override
	public ArrowRenderState createRenderState() {
		return new ArrowRenderState();
	}
}

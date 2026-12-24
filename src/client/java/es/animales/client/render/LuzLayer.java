package es.animales.client.render;

import java.util.function.IntFunction;
import es.animales.client.model.AnimalModel;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;

/** La parte que brilla en la oscuridad, como los ojos de la araña. Cada color de animal tiene su luz. */
public class LuzLayer extends EyesLayer<AnimalRenderState, AnimalModel> {
	private final RenderType[] tipos = new RenderType[4];
	/** La pone el renderizador justo antes de dibujar cada animal. */
	private int variante;

	public LuzLayer(final RenderLayerParent<AnimalRenderState, AnimalModel> padre, final IntFunction<Identifier> textura) {
		super(padre);
		for (int k = 0; k < this.tipos.length; k++) {
			this.tipos[k] = RenderTypes.eyes(textura.apply(k));
		}
	}

	void variante(final int v) { this.variante = Math.floorMod(v, this.tipos.length); }

	@Override
	public RenderType renderType() { return this.tipos[this.variante]; }
}

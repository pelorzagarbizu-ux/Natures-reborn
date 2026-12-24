package es.animales.client.render;

import es.animales.client.model.AnimalModel;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;

/** La parte que brilla en la oscuridad, como los ojos de la araña. */
public class LuzLayer extends EyesLayer<AnimalRenderState, AnimalModel> {
	private final RenderType tipo;

	public LuzLayer(final RenderLayerParent<AnimalRenderState, AnimalModel> padre, final Identifier textura) {
		super(padre);
		this.tipo = RenderTypes.eyes(textura);
	}

	@Override
	public RenderType renderType() { return this.tipo; }
}

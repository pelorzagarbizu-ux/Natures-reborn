package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;

/** Jabalí: hoza, se baña en barro y embiste con la crin erizada. Sus movimientos están en tools/gen/movimientos.py. */
@SuppressWarnings("unused")
public class JabaliModel extends AnimadoModel {
	private final ModelPart mane;

	public JabaliModel(final ModelPart root) {
		super(root, "jabali");
		mane = p("body", "mane");
		cria = 1.4F; miraLado = 35F;
	}

	@Override
	protected void extra(final AnimalRenderState s) {
		float e = s.agresivo ? 1.45F : 1F;
		mane.yScale = e;
	}
}

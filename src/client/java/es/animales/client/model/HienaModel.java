package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;

/** Hiena: se ríe con todo el cuerpo y eriza la crin al enfadarse. Sus movimientos están en tools/gen/movimientos.py. */
@SuppressWarnings("unused")
public class HienaModel extends AnimadoModel {
	private final ModelPart mane;

	public HienaModel(final ModelPart root) {
		super(root, "hiena");
		mane = p("body", "mane");
		miraArriba = 20F;
	}

	@Override
	protected void extra(final AnimalRenderState s) {
		mane.yScale = s.agresivo ? 1.5F : 1F;
	}
}

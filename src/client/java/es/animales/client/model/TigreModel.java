package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Tigre: cazador al acecho. Sus movimientos están en tools/gen/movimientos.py. */
@SuppressWarnings("unused")
public class TigreModel extends AnimadoModel {
	public TigreModel(final ModelPart root) {
		super(root, "tigre");
		miraArriba = 30F;
	}
}

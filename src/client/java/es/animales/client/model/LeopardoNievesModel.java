package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Leopardo de las nieves: saltarín, con una cola que le sirve de manta. Sus movimientos están en tools/gen/movimientos.py. */
@SuppressWarnings("unused")
public class LeopardoNievesModel extends AnimadoModel {
	public LeopardoNievesModel(final ModelPart root) {
		super(root, "leopardo_nieves");
		miraArriba = 30F;
	}
}

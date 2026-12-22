package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Cebra: galope suelto, coz y baños de polvo. Sus movimientos están en tools/gen/movimientos.py. */
@SuppressWarnings("unused")
public class CebraModel extends AnimadoModel {
	public CebraModel(final ModelPart root) {
		super(root, "cebra");
		miraArriba = 20F; miraLado = 35F;
	}
}

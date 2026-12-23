package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Tapir: ramonea y olfatea con la trompita. Sus movimientos están en tools/gen/movimientos.py. */
@SuppressWarnings("unused")
public class TapirModel extends AnimadoModel {
	public TapirModel(final ModelPart root) {
		super(root, "tapir");
		cria = 1.35F; miraArriba = 30F; miraLado = 40F;
	}
}

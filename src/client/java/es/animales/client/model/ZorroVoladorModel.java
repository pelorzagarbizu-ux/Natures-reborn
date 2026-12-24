package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Zorro volador: alas de metro y medio, aletea despacio. Sus movimientos están en tools/gen/movimientos.py. */
public class ZorroVoladorModel extends MurcielagoModel {
	public ZorroVoladorModel(final ModelPart root) {
		super(root, "zorro_volador");
		cria = 1.3F; miraArriba = 25F; miraLado = 50F;
		aletazo = 11F; planea = 0.35F;
	}
}

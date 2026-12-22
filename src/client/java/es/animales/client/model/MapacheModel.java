package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Mapache: se yergue, se mira las manos y lava la comida. Sus movimientos están en tools/gen/movimientos.py. */
@SuppressWarnings("unused")
public class MapacheModel extends AnimadoModel {
	public MapacheModel(final ModelPart root) {
		super(root, "mapache");
		miraLado = 50F; estadoAndando = false;
	}
}

package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Dragón de Komodo: anda en S y prueba el aire con la lengua. Sus movimientos están en tools/gen/movimientos.py. */
public class KomodoModel extends ReptilModel {
	public KomodoModel(final ModelPart root) {
		super(root, "komodo");
		cria = 1.3F; miraArriba = 20F; miraLado = 35F;
	}
}

package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Cangrejo herradura: casco y cola de palanca. Sus movimientos están en tools/gen/movimientos.py. */
public class CangrejoHerraduraModel extends ArtropodoModel {
	public CangrejoHerraduraModel(final ModelPart root) {
		super(root, "cangrejo_herradura");
		cria = 1.2F; miraArriba = 0F; miraLado = 0F;
		zancada = 2.5F;
	}
}

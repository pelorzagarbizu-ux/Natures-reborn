package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Libélula: aletea tan deprisa que casi no se le ven las alas. Sus movimientos están en tools/gen/movimientos.py. */
public class LibelulaModel extends ArtropodoModel {
	public LibelulaModel(final ModelPart root) {
		super(root, "libelula");
		cria = 1.2F; miraArriba = 10F; miraLado = 14F;
		aletazo = 2.4F; planea = 0F; zancada = 3F;
	}
}

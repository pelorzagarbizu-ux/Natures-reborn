package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Mariposa: dos vidrieras con patas. Sus movimientos están en tools/gen/movimientos.py. */
public class MariposaModel extends ArtropodoModel {
	public MariposaModel(final ModelPart root) {
		super(root, "mariposa");
		cria = 1.2F; miraArriba = 8F; miraLado = 8F;
		aletazo = 7F; planea = 0.35F; zancada = 2.5F;
	}
}

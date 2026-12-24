package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Polilla luna: dos colas de cometa. Sus movimientos están en tools/gen/movimientos.py. */
public class PolillaLunaModel extends ArtropodoModel {
	public PolillaLunaModel(final ModelPart root) {
		super(root, "polilla_luna");
		cria = 1.2F; miraArriba = 8F; miraLado = 8F;
		aletazo = 12F; planea = 0.45F; zancada = 2.5F;
	}
}

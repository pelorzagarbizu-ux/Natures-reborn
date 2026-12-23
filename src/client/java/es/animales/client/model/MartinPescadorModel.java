package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Martín pescador: se zambulle como una flecha. Sus movimientos están en tools/gen/movimientos.py. */
public class MartinPescadorModel extends AnimadoModel {
	public MartinPescadorModel(final ModelPart root) {
		super(root, "martin_pescador");
		cria = 1.3F; miraArriba = 25F; miraLado = 60F;
		aletazo = 5F; planea = 0.15F;
	}
}

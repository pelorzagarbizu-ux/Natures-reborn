package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Frailecillo: anda como un marinero y flota como un corcho. Sus movimientos están en tools/gen/movimientos.py. */
public class FrailecilloModel extends AnimadoModel {
	public FrailecilloModel(final ModelPart root) {
		super(root, "frailecillo");
		cria = 1.3F; miraArriba = 25F; miraLado = 50F;
		aletazo = 4.5F; planea = 0F;
	}
}

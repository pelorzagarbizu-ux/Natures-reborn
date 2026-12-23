package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Cóndor: planea casi sin mover las alas y se seca al sol. Sus movimientos están en tools/gen/movimientos.py. */
public class CondorModel extends AnimadoModel {
	public CondorModel(final ModelPart root) {
		super(root, "condor");
		cria = 1.3F; miraArriba = 25F; miraLado = 50F;
		aletazo = 22F; planea = 0.85F;
	}
}

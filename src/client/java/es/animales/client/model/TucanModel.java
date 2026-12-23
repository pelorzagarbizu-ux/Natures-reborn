package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Tucán: duerme con el pico en la espalda. Sus movimientos están en tools/gen/movimientos.py. */
public class TucanModel extends AnimadoModel {
	public TucanModel(final ModelPart root) {
		super(root, "tucan");
		cria = 1.3F; miraArriba = 25F; miraLado = 60F;
		aletazo = 8F; planea = 0.35F;
	}
}

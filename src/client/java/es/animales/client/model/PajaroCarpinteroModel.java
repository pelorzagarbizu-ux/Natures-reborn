package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Pájaro carpintero: martillo con cresta. Sus movimientos están en tools/gen/movimientos.py. */
public class PajaroCarpinteroModel extends AnimadoModel {
	public PajaroCarpinteroModel(final ModelPart root) {
		super(root, "pajaro_carpintero");
		cria = 1.3F; miraArriba = 25F; miraLado = 60F;
		aletazo = 7F; planea = 0.2F;
	}
}

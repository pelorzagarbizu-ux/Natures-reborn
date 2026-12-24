package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Rana dardo: ojos de canica y colores de aviso. Sus movimientos están en tools/gen/movimientos.py. */
public class RanaDardoModel extends AnimadoModel {
	public RanaDardoModel(final ModelPart root) {
		super(root, "rana_dardo");
		cria = 1.3F; miraArriba = 20F; miraLado = 35F;
	}
}

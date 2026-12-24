package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Águila arpía: penacho doble y garras de oso. Sus movimientos están en tools/gen/movimientos.py. */
public class AguilaArpiaModel extends AnimadoModel {
	public AguilaArpiaModel(final ModelPart root) {
		super(root, "aguila_arpia");
		cria = 1.3F; miraArriba = 25F; miraLado = 60F;
		aletazo = 16F; planea = 0.55F;
	}
}

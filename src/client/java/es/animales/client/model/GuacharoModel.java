package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Guácharo: chasquea en la oscuridad para orientarse. Sus movimientos están en tools/gen/movimientos.py. */
public class GuacharoModel extends AnimadoModel {
	public GuacharoModel(final ModelPart root) {
		super(root, "guacharo");
		cria = 1.3F; miraArriba = 25F; miraLado = 50F;
		aletazo = 10F; planea = 0.35F;
	}
}

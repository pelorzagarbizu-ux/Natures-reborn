package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Pingüino: contoneo en tierra, tobogán en la nieve y torpedo en el agua. Sus movimientos están en tools/gen/movimientos.py. */
public class PinguinoModel extends AnimadoModel {
	public PinguinoModel(final ModelPart root) {
		super(root, "pinguino");
		cria = 1.35F; miraArriba = 25F; miraLado = 45F;
	}
}

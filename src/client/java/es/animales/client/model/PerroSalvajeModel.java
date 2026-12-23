package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Perro salvaje africano: rastrea, otea y llama a la manada. Sus movimientos están en tools/gen/movimientos.py. */
public class PerroSalvajeModel extends AnimadoModel {
	public PerroSalvajeModel(final ModelPart root) {
		super(root, "perro_salvaje");
		cria = 1.35F; miraArriba = 30F; miraLado = 45F;
	}
}

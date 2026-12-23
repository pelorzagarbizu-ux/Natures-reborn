package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Escorpión: clava el aguijón por encima de la cabeza. Sus movimientos están en tools/gen/movimientos.py. */
public class EscorpionModel extends ArtropodoModel {
	public EscorpionModel(final ModelPart root) {
		super(root, "escorpion");
		zancada = 4.5F;
	}
}

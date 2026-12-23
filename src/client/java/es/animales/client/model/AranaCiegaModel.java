package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Araña ciega: lo hace todo al tacto. Sus movimientos están en tools/gen/movimientos.py. */
public class AranaCiegaModel extends ArtropodoModel {
	public AranaCiegaModel(final ModelPart root) {
		super(root, "arana_ciega");
		zancada = 6F;
	}
}

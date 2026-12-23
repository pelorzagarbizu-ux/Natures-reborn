package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Demonio de Tasmania: chilla con la boca de par en par. Sus movimientos están en tools/gen/movimientos.py. */
public class DemonioTasmaniaModel extends AnimadoModel {
	public DemonioTasmaniaModel(final ModelPart root) {
		super(root, "demonio_tasmania");
		cria = 1.3F; miraArriba = 30F; miraLado = 40F;
	}
}

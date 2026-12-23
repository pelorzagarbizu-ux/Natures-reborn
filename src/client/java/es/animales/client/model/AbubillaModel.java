package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Abubilla: aletea a tirones, como una mariposa grande. Sus movimientos están en tools/gen/movimientos.py. */
public class AbubillaModel extends AnimadoModel {
	public AbubillaModel(final ModelPart root) {
		super(root, "abubilla");
		cria = 1.3F; miraArriba = 25F; miraLado = 60F;
		aletazo = 9F; planea = 0.35F;
	}
}

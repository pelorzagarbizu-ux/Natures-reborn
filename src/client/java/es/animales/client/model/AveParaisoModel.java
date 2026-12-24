package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Ave del paraíso: las plumas de fuego ondean siempre. Sus movimientos están en tools/gen/movimientos.py. */
public class AveParaisoModel extends AnimadoModel {
	public AveParaisoModel(final ModelPart root) {
		super(root, "ave_paraiso");
		cria = 1.3F; miraArriba = 25F; miraLado = 60F;
		aletazo = 10F; planea = 0.35F;
	}
}

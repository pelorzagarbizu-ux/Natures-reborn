package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Tejón de la miel: gruñe, cava y asalta colmenas de pie. Sus movimientos están en tools/gen/movimientos.py. */
public class TejonMielModel extends AnimadoModel {
	public TejonMielModel(final ModelPart root) {
		super(root, "tejon_miel");
		cria = 1.35F; miraArriba = 30F; miraLado = 40F;
	}
}

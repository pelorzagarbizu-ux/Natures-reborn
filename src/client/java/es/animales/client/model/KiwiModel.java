package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Kiwi: hurga en la tierra con el pico y duerme hecho una bola. Sus movimientos están en tools/gen/movimientos.py. */
public class KiwiModel extends AnimadoModel {
	public KiwiModel(final ModelPart root) {
		super(root, "kiwi");
		cria = 1.3F; miraArriba = 20F; miraLado = 40F;
	}
}

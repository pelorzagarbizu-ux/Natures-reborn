package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Emú: cuello azul y mucha curiosidad. Sus movimientos están en tools/gen/movimientos.py. */
public class EmuModel extends AnimadoModel {
	public EmuModel(final ModelPart root) {
		super(root, "emu");
		cria = 1.3F; miraArriba = 25F; miraLado = 50F;
	}
}
